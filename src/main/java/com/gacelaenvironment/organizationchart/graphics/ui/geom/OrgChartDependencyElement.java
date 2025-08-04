/*
 * Copyright 2015 Gacela Environment, Inc. All rights reserved.
 * Gacela Environment PROPRIETARY/CONFIDENTIAL. Use is subject to license terms.
 */


package com.gacelaenvironment.organizationchart.graphics.ui.geom;
 
import com.gacelaenvironment.graphics.geom.Line;
import com.gacelaenvironment.graphics.geom.Line.CustomMcLine;
import com.gacelaenvironment.graphics.geom.Text;
import com.gacelaenvironment.graphics.geom.base.GeoElementUtil;
import com.gacelaenvironment.graphics.geom.common.CommonMultiLineRelation1; 
import com.gacelaenvironment.graphics.geom.ifaces.ModelInfoUpdate;
import com.gacelaenvironment.graphics.geom.ifaces.Relacionable; 
import com.gacelaenvironment.model.OrgChartDependencyDiagram;
import com.gacelaenvironment.model.ModelBoundLine;
import com.gacelaenvironment.model.ModelOrgChartDependency;
import com.gacelaenvironment.graphics.util.GraphicUtil;
import com.gacelaenvironment.model.DiagramBackGroundColor;
import com.gacelaenvironment.model.DiagramFont;
import com.gacelaenvironment.model.DiagramFontColor;
import com.gacelaenvironment.model.DiagramLineColor;
import com.gacelaenvironment.model.TextDiagram;
import com.gacelaenvironment.model.handler.ModelInfoHandlerI;
import com.gacelaenvironment.utils.reflection.ReflectionUtil;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D; 
import java.awt.geom.Rectangle2D;
import java.util.List;
import org.apache.commons.lang3.StringUtils;

/**
 *
 * @author Eduardo IT
 */
public class OrgChartDependencyElement extends CommonMultiLineRelation1 implements  ModelInfoUpdate<ModelOrgChartDependency,OrgChartDependencyDiagram>{

    private OrgChartDependencyDiagram dependencyDiagram;
    private ModelOrgChartDependency modelDependency;

    private String parentDiagramPanelId;
    
    //nombre de la asociacion
    Text nombre = null; 
    
    private final ModelInfoHandlerI modelInfoHelper;
    
    
    /**
     * mostrar relaciones oocultas
     * @param startRelacionable
     * @param endRelacionable
     * @param lineForm
     * @param lineList 
     * @param modelInfoHelper
     * @param parentDiagramPanelId
     * @param pfont
     * @param modelAssociation 
     */
public OrgChartDependencyElement(Relacionable startRelacionable, Relacionable endRelacionable, 
                            int lineForm, List<CustomMcLine> lineList, 
                            ModelInfoHandlerI modelInfoHelper, String parentDiagramPanelId, Font pfont,
                            ModelOrgChartDependency modelAssociation) {
        
        super(startRelacionable, endRelacionable, lineForm, lineList);
        
        this.setFont(pfont); 
        this.modelInfoHelper = modelInfoHelper;
        this.parentDiagramPanelId = parentDiagramPanelId;
        this.modelDependency = modelAssociation;
        
        createDiagramRelationElement(modelAssociation.getId());
         
        
    }    
    
    /**
     * 
     * @param startRelacionable
     * @param endRelacionable
     * @param lineForm
     * @param modelInfoHelper
     * @param parentDiagramPanelId
     * @param dependencyDiagram
     * @param modelDependency 
     */
    public OrgChartDependencyElement(Relacionable startRelacionable, Relacionable endRelacionable, 
                             ModelInfoHandlerI modelInfoHelper, 
                            String parentDiagramPanelId,OrgChartDependencyDiagram dependencyDiagram,
                            ModelOrgChartDependency modelDependency ) {
        
       super(startRelacionable, endRelacionable, Integer.valueOf(dependencyDiagram.getLineType()),
                GraphicUtil.convertirACusCustomMcLine(dependencyDiagram.getModelBoundLine()), 
                new Color(dependencyDiagram.getDiagramLineColor().getRed(), 
                        dependencyDiagram.getDiagramLineColor().getGreen(),
                        dependencyDiagram.getDiagramLineColor().getBlue(),
                        dependencyDiagram.getDiagramLineColor().getAlpha()), 
                new Color(dependencyDiagram.getDiagramBackGroundColor().getRed(), 
                        dependencyDiagram.getDiagramBackGroundColor().getGreen(),
                        dependencyDiagram.getDiagramBackGroundColor().getBlue(),
                        dependencyDiagram.getDiagramBackGroundColor().getAlpha())
                
                , new Font(dependencyDiagram.getDiagramFont().getName(), 
                            dependencyDiagram.getDiagramFont().getStyle(), 
                            dependencyDiagram.getDiagramFont().getSize()),
                new Color(dependencyDiagram.getDiagramFont().getDiagramFontColor().getRed(), 
                        dependencyDiagram.getDiagramFont().getDiagramFontColor().getGreen(),
                        dependencyDiagram.getDiagramFont().getDiagramFontColor().getBlue(),
                        dependencyDiagram.getDiagramFont().getDiagramFontColor().getAlpha()));
         
        this.modelInfoHelper = modelInfoHelper;
        this.parentDiagramPanelId = parentDiagramPanelId;
        this.modelDependency = modelDependency;
        this.dependencyDiagram = dependencyDiagram;
 
       // setStroke(LINEA_DISCONTINUA_STROKE);
    }   
    
    
    /**
     * 
     * @param startRelacionable
     * @param endRelacionable
     * @param lineForm
     * @param lineList
     * @param modelInfoHelper
     * @param parentDiagramPanelId 
     * @param pfont 
     */
    public OrgChartDependencyElement(Relacionable startRelacionable, Relacionable endRelacionable, int lineForm, 
            List<CustomMcLine> lineList, ModelInfoHandlerI modelInfoHelper, String parentDiagramPanelId, Font pfont) {
        super(startRelacionable, endRelacionable, lineForm, lineList);
         
        this.modelInfoHelper = modelInfoHelper;
        this.parentDiagramPanelId = parentDiagramPanelId;
        this.setFont(pfont);
        //setStroke(LINEA_DISCONTINUA_STROKE);
        createNewDependency();
        
    }
 
  
/**
     * 
     * @param modelId 
     */
    public void createDiagramRelationElement(String modelId){
    
        //info del diagrama
        dependencyDiagram = (OrgChartDependencyDiagram)modelInfoHelper.newInstance(OrgChartDependencyDiagram.class); 
        dependencyDiagram.setModelId(modelId);
        dependencyDiagram.setInitDiagramId(((ModelInfoUpdate)getStartRelacionable()).getDiagramId());
        dependencyDiagram.setFinalDiagramId(((ModelInfoUpdate)getEndRelacionable()).getDiagramId());
        dependencyDiagram.setLineType(String.valueOf(getLineForm()));
        
        DiagramBackGroundColor diagramBackGroundColor = new DiagramBackGroundColor(); 
        diagramBackGroundColor.setRed(getBackGroundColor().getRed());
        diagramBackGroundColor.setGreen(getBackGroundColor().getGreen());
        diagramBackGroundColor.setBlue(getBackGroundColor().getBlue());
        diagramBackGroundColor.setAlpha(getBackGroundColor().getAlpha());                                                         
        dependencyDiagram.setDiagramBackGroundColor(diagramBackGroundColor);
        
        
        DiagramLineColor diagramLineColor = new DiagramLineColor();  
        diagramLineColor.setRed(getLineColor().getRed());
        diagramLineColor.setGreen(getLineColor().getGreen());
        diagramLineColor.setBlue(getLineColor().getBlue());
        diagramLineColor.setAlpha(getLineColor().getAlpha()); 
        dependencyDiagram.setDiagramLineColor(diagramLineColor);
        
        DiagramFont diagramFont = new DiagramFont();
        diagramFont.setName(getFont().getName());
        diagramFont.setStyle(getFont().getStyle());
        diagramFont.setSize(getFont().getSize());
        
        DiagramFontColor diagramFontColor = new DiagramFontColor();  
        diagramFontColor.setRed(getFontColor().getRed());
        diagramFontColor.setGreen(getFontColor().getGreen());
        diagramFontColor.setBlue(getFontColor().getBlue());
        diagramFontColor.setAlpha(getFontColor().getAlpha());   
        diagramFont.setDiagramFontColor(diagramFontColor);
        
        diagramFont.setDiagramFontColor(diagramFontColor);
        
        dependencyDiagram.setDiagramFont(diagramFont);        
        
        updateModelLines();
        
        modelInfoHelper.insert(this.parentDiagramPanelId, dependencyDiagram); 
    
    }    
    
    /**
     * 
     */
    private void createNewDependency() {
        
        //info de la relacion
        modelDependency =  (ModelOrgChartDependency)modelInfoHelper.newInstance(ModelOrgChartDependency.class);
        modelDependency.setClientId(((ModelInfoUpdate)getStartRelacionable()).getModelId());
        modelDependency.setSupplierId(((ModelInfoUpdate)getEndRelacionable()).getModelId());        
         
        modelInfoHelper.insert(null,modelDependency);
        
        //info del diagrama
        dependencyDiagram = (OrgChartDependencyDiagram)modelInfoHelper.newInstance(OrgChartDependencyDiagram.class); 
        dependencyDiagram.setModelId(modelDependency.getId());
        dependencyDiagram.setInitDiagramId(((ModelInfoUpdate)getStartRelacionable()).getDiagramId());
        dependencyDiagram.setFinalDiagramId(((ModelInfoUpdate)getEndRelacionable()).getDiagramId());
        dependencyDiagram.setLineType(String.valueOf(getLineForm()));
        
        DiagramBackGroundColor diagramBackGroundColor = new DiagramBackGroundColor(); 
        diagramBackGroundColor.setRed(getBackGroundColor().getRed());
        diagramBackGroundColor.setGreen(getBackGroundColor().getGreen());
        diagramBackGroundColor.setBlue(getBackGroundColor().getBlue());
        diagramBackGroundColor.setAlpha(getBackGroundColor().getAlpha());                                                         
        dependencyDiagram.setDiagramBackGroundColor(diagramBackGroundColor);
        
        
        DiagramLineColor diagramLineColor = new DiagramLineColor();  
        diagramLineColor.setRed(getLineColor().getRed());
        diagramLineColor.setGreen(getLineColor().getGreen());
        diagramLineColor.setBlue(getLineColor().getBlue());
        diagramLineColor.setAlpha(getLineColor().getAlpha()); 
        dependencyDiagram.setDiagramLineColor(diagramLineColor);
        
        DiagramFont diagramFont = new DiagramFont();
        diagramFont.setName(getFont().getName());
        diagramFont.setStyle(getFont().getStyle());
        diagramFont.setSize(getFont().getSize());
        
        DiagramFontColor diagramFontColor = new DiagramFontColor();  
        diagramFontColor.setRed(getFontColor().getRed());
        diagramFontColor.setGreen(getFontColor().getGreen());
        diagramFontColor.setBlue(getFontColor().getBlue());
        diagramFontColor.setAlpha(getFontColor().getAlpha());   
        diagramFont.setDiagramFontColor(diagramFontColor);
        
        diagramFont.setDiagramFontColor(diagramFontColor);
        
        dependencyDiagram.setDiagramFont(diagramFont);        
        
        updateModelLines();
        
        modelInfoHelper.insert(this.parentDiagramPanelId, dependencyDiagram);
        //TODO a lo mejor no hace falta porque en la carga se ponen los valores por defecto a cada linea
        //dependencyDiagram.setLineColor(ShapeManager.DEFAULT_LINE_COLOR);
        //((ClassDiagramDrawingContainer)drawginPanel).getDiagramPanel().getdependencyDiagram().add(dependencyDiagram);
        
         
    }
 
    
    
    
    @Override
    public void update(Graphics2D graphics2D) { 
 
        actualizarDibujo();
        
       //NOMBRE DE LA RELACION
        double valueX = 0;
        double valueY = 0;        
        String strModelName = modelDependency.getName();
        if(!StringUtils.isEmpty(strModelName)){ 

            int lineIndex = getLineList().size()/2;
            Line.CustomMcLine customMCLine = getLineAt(lineIndex);
            Rectangle2D rectangle2D = customMCLine.getBounds2D();
            valueX = rectangle2D.getCenterX(); 
            valueY =  rectangle2D.getCenterY();           
            
            if(nombre==null){
                nombre = loadAssociatedChild(getDiagramId() + "_nombre",valueX, valueY,strModelName,C_CENTERED,graphics2D);
                nombre.setFont(font);
                nombre.setFontColor(fontColor);
            }else{          
                nombre.setText(strModelName); 
            }   
        }else{
            if(nombre!=null){
                nombre.setVisible(false);
            }
        }       
 
 
    }
    
    protected void actualizarDibujo(){
      
      GeoElementUtil.updateGraphic(dependencyDiagram.getDiagramBackGroundColor(), this);
      GeoElementUtil.updateGraphic(dependencyDiagram.getDiagramFont(), this);
      GeoElementUtil.updateGraphic(dependencyDiagram.getDiagramLineColor(), this);
 
    }

    @Override
    public void setFont(Font font) {
        super.setFont(font);
        if(nombre!=null){
           nombre.setFont(font);
       } 
    }

    @Override
    public void setFontColor(Color fontColor) {
        super.setFontColor(fontColor);
        if(nombre!=null){
           nombre.setFontColor(fontColor);
       } 
    }
 
    

    @Override
    public void draw(Graphics2D g) {
        
        super.draw(g);
         //update(g);
        if(nombre!=null && nombre.isVisible()){
            nombre.draw(g);
        }
        
//        CustomMcLine line = getLastLine(); 
//        java.awt.geom.Rectangle2D rect =  ((java.awt.Shape)getEndRelacionable()).getBounds2D();
//        BorderLineInfo point = GeometricUtil.interceptionPoint(rect, line);
//        if(point!=null){
//            GeometricUtil.drawArrow(g,line.x1 ,line.y1, point.x, point.y,getLineColor());    
//        }else{
//            GeometricUtil.drawArrow(g,line.x1 ,line.y1, line.x2,line.y2,getLineColor()); 
//        }    
    }
    
    @Override
    public Object removeNotify() {
        
        Object obj = modelInfoHelper.removeModelObject(getDiagramParentId(), dependencyDiagram.getId());
            
        super.removeNotify();
        
        return obj;
    }        

 
    public ModelOrgChartDependency getModelOrgChartDependency() {
        return modelDependency;
    }
    

    @Override
    public String getModelId() {
        return dependencyDiagram.getModelId();
    }

    @Override
    public String getDiagramId() {
        return dependencyDiagram.getId();
    }

    @Override
    public String getDiagramParentId() {
        return parentDiagramPanelId;
    }

    @Override
    public String getModelParentId() {
        return null;
    }

    public void setModelOrgChartDependency(ModelOrgChartDependency modelDependency) {
        this.modelDependency = modelDependency;
    }
    
    
    @Override
    public String getType() {
        return "orgChartDependencyElement";
    }

    @Override
    public ModelOrgChartDependency getModelObject() {
        return this.modelDependency;
    }

    @Override
    public OrgChartDependencyDiagram getDiagramObject() {
         return this.dependencyDiagram;
    }

    @Override
    public List<TextDiagram> getTextDiagrams() {
        return dependencyDiagram.getTextDiagram();
    }

    @Override
    public List<ModelBoundLine> getModelBoundLines() {
        return dependencyDiagram.getModelBoundLine();
    }

    @Override
    public boolean checkInUse() {
        return true;
    }
    
    @Override
    public String getName() {
        return getModelName();
    } 
    
    @Override
    public String getModelName() {
        return (String)ReflectionUtil.invoqueMethdod(getModelObject(), "getName");
    }     
    
    
    @Override
    public String getRealDiagramParentId() {
        return null;
    }

    @Override
    public void setRealDiagramParentId(String diagramId) {}      
    
    
    
    
}
