/*
 * Copyright 2015 Gacela Environment, Inc. All rights reserved.
 * Gacela Environment PROPRIETARY/CONFIDENTIAL. Use is subject to license terms.
 */


package com.gacelaenvironment.organizationchart.graphics.ui.geom;

import com.gacelaenvironment.graphics.geom.Rectangle;
import com.gacelaenvironment.graphics.geom.Text;
import com.gacelaenvironment.graphics.geom.base.GeoElementUtil;
import com.gacelaenvironment.graphics.geom.common.NoteElement;
import com.gacelaenvironment.graphics.geom.common.NoteLinkElement;
import com.gacelaenvironment.graphics.geom.custom.RelacionableBase; 
import com.gacelaenvironment.graphics.geom.ifaces.CustomShape;
import com.gacelaenvironment.graphics.geom.ifaces.ModelInfoUpdate;
import com.gacelaenvironment.graphics.geom.ifaces.Relacionable;
import com.gacelaenvironment.graphics.geom.ifaces.Relation;  
import com.gacelaenvironment.graphics.geom.custom.AcceptedRelationInfo;
import com.gacelaenvironment.graphics.geom.ifaces.Container;
import com.gacelaenvironment.model.DiagramBackGroundColor;
import com.gacelaenvironment.model.DiagramFont;
import com.gacelaenvironment.model.DiagramFontColor;
import com.gacelaenvironment.model.DiagramLineColor;
import com.gacelaenvironment.model.ModelSynChronizationBar;
import com.gacelaenvironment.model.SynChronizationBarDiagram;
import com.gacelaenvironment.model.handler.ModelInfoHandlerI;
import com.gacelaenvironment.utils.reflection.ReflectionUtil;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Eduardo IT
 */
public class OrgChartSynChronizationBarElement extends Rectangle.McRectangle implements Relacionable, ModelInfoUpdate<ModelSynChronizationBar,SynChronizationBarDiagram>{
    
    
    private ModelSynChronizationBar modelSynChronizationBar;
    
    private SynChronizationBarDiagram synChronizationBarDiagram;
    
    private String diagramPanelId;
    
    private ModelInfoHandlerI modelInfoHelper;
    
    private Text name;
     

    private RelacionableBase relacionableBase = new RelacionableBase(this) {

        @Override
        public void _fillInformation() {
            
           //listado de con quien se acepta la relacion
           //y si es con una clase de su mismo tipo, si acepta recursividad
           ArrayList<AcceptedRelationInfo> list = new ArrayList<>();
           
           //relacion de enlace con otro objeto con una clase, permitiendo recursividad
           list.add(new AcceptedRelationInfo(OrgChartSynChronizationBarElement.class, true));
           list.add(new AcceptedRelationInfo(DepartmentElement.class));
           list.add(new AcceptedRelationInfo(RolElement.class));
           relationAceptCombination.put(OrgChartDependencyElement.class, list);
           
           //relacion de enlace de nota con una nota
           //list = new ArrayList<AcceptedRelationInfo>();
           list.add(new AcceptedRelationInfo(NoteElement.class)); 
           relationAceptCombination.put(NoteLinkElement.class, list);         
            
        } 

    };     
    
    
   /**
    * 
    * @param graphics2D
    * @param font
    * @param pDiagramPanelId
    * @param drawingPanelInfoHelper
    * @param modelSynChronizationBar
    * @param synChronizationBarDiagram 
    */
    public OrgChartSynChronizationBarElement(Graphics2D graphics2D, Font font, String pDiagramPanelId,
                ModelInfoHandlerI drawingPanelInfoHelper, ModelSynChronizationBar modelSynChronizationBar, 
                SynChronizationBarDiagram synChronizationBarDiagram) {
        
        super(synChronizationBarDiagram.getRectangle().getX(),synChronizationBarDiagram.getRectangle().getY(),
                    synChronizationBarDiagram.getRectangle().getWitdh(),synChronizationBarDiagram.getRectangle().getHeight(),
                    new Color(synChronizationBarDiagram.getRectangle().getDiagramLineColor().getRed(), 
                        synChronizationBarDiagram.getRectangle().getDiagramLineColor().getGreen(),
                        synChronizationBarDiagram.getRectangle().getDiagramLineColor().getBlue(),
                        synChronizationBarDiagram.getRectangle().getDiagramLineColor().getAlpha()),
                    new Color(synChronizationBarDiagram.getRectangle().getDiagramBackGroundColor().getRed(), 
                        synChronizationBarDiagram.getRectangle().getDiagramBackGroundColor().getGreen(),
                        synChronizationBarDiagram.getRectangle().getDiagramBackGroundColor().getBlue(),
                        synChronizationBarDiagram.getRectangle().getDiagramBackGroundColor().getAlpha()), 
                   new Font(synChronizationBarDiagram.getRectangle().getDiagramFont().getName(), 
                            synChronizationBarDiagram.getRectangle().getDiagramFont().getStyle(), 
                            synChronizationBarDiagram.getRectangle().getDiagramFont().getSize()),
                   new Color(synChronizationBarDiagram.getRectangle().getDiagramFont().getDiagramFontColor().getRed(), 
                        synChronizationBarDiagram.getRectangle().getDiagramFont().getDiagramFontColor().getGreen(),
                        synChronizationBarDiagram.getRectangle().getDiagramFont().getDiagramFontColor().getBlue(),
                        synChronizationBarDiagram.getRectangle().getDiagramFont().getDiagramFontColor().getAlpha()));
        
        this.diagramPanelId = pDiagramPanelId;
        this.modelInfoHelper = drawingPanelInfoHelper; 
        this.modelSynChronizationBar = modelSynChronizationBar;
        this.synChronizationBarDiagram = synChronizationBarDiagram;
           
        
        setMinWidth(200);
        setMinHeight(2);
    }

    
 /**
     * se usa cdo se arrastra del arbol
     * @param x
     * @param y
     * @param pWidth
     * @param pHeight
     * @param graphics2D
     * @param font
     * @param pDiagramPanelId
     * @param drawingPanelInfoHelper 
     * @param ModelSynChronizationBar 
     */
    public OrgChartSynChronizationBarElement(double x, double y, double pWidth, double pHeight,
                Graphics2D graphics2D, Font font,String pDiagramPanelId,
                ModelInfoHandlerI drawingPanelInfoHelper, ModelSynChronizationBar ModelSynChronizationBar) {
        
        super(x, y, pWidth, pHeight);
        
        this.diagramPanelId = pDiagramPanelId;
        this.modelInfoHelper = drawingPanelInfoHelper; 
        this.modelSynChronizationBar = ModelSynChronizationBar;
          
        
        createNewEndStateDiagram(ModelSynChronizationBar.getId(), graphics2D);
        
        setMinWidth(200);
        setMinHeight(2);
    }    
    
    /**
     * Cuando se crea desde el panel de dibujo
     * @param x
     * @param y
     * @param pWidth
     * @param pHeight
     * @param graphics2D
     * @param font
     * @param modelPackageId
     * @param pDiagramPanelId
     * @param drawingPanelInfoHelper 
     */
    public OrgChartSynChronizationBarElement(double x, double y, double pWidth, double pHeight,
                Graphics2D graphics2D, Font font,String modelPackageId, String pDiagramPanelId,
                ModelInfoHandlerI drawingPanelInfoHelper) {
        
 
        super(x, y, pWidth, pHeight);
        
        this.diagramPanelId = pDiagramPanelId;
        this.modelInfoHelper = drawingPanelInfoHelper;
        setBackGroundColor(new Color(0, 0, 0));
         
        
        createNewDiagramAndModelEndState(modelPackageId,graphics2D); 
        
        setMinWidth(200);
        setMinHeight(2);

    }
    
    
   /**
     * Crea el bean q serializa la informacion del dibujo
     * Crea el ben q representa la informacion de la clase en el modelo
     * @param modelPackageParentId 
     */
    private void createNewDiagramAndModelEndState(String modelPackageId, Graphics2D graphics2D) {
        
        modelSynChronizationBar = (ModelSynChronizationBar)modelInfoHelper.newInstance(ModelSynChronizationBar.class);
        modelSynChronizationBar.setParentId(modelPackageId);
        modelSynChronizationBar.setName(""); 
        
        //adicionandolo al modelo
        modelInfoHelper.insert(modelPackageId,modelSynChronizationBar);

        createNewEndStateDiagram(modelSynChronizationBar.getId(), graphics2D);
    }   
 
    private void createNewEndStateDiagram(String useCaseId, Graphics2D graphics2D) {
        
        
        synChronizationBarDiagram = (SynChronizationBarDiagram)modelInfoHelper.newInstance(SynChronizationBarDiagram.class);
        synChronizationBarDiagram.setModelId(useCaseId);
        
        //rectangulo pero del modelo para poner en diagramClass
        com.gacelaenvironment.model.Rectangle modelRectangle = new 
                com.gacelaenvironment.model.Rectangle();
        
        //modelRectangle.setBackGroundColor(modelClassParentId);
        //modelRectangle.setFont(null);
        modelRectangle.setHeight(getHeight());
        modelRectangle.setWitdh(getWidth());
        modelRectangle.setX(getX());
        modelRectangle.setY(getY());
        
        
        DiagramBackGroundColor diagramBackGroundColor = new DiagramBackGroundColor(); 
        diagramBackGroundColor.setRed(getBackGroundColor().getRed());
        diagramBackGroundColor.setGreen(getBackGroundColor().getGreen());
        diagramBackGroundColor.setBlue(getBackGroundColor().getBlue());
        diagramBackGroundColor.setAlpha(getBackGroundColor().getAlpha());                                                         
        modelRectangle.setDiagramBackGroundColor(diagramBackGroundColor);
        
        
        DiagramLineColor diagramLineColor = new DiagramLineColor();  
        diagramLineColor.setRed(getLineColor().getRed());
        diagramLineColor.setGreen(getLineColor().getGreen());
        diagramLineColor.setBlue(getLineColor().getBlue());
        diagramLineColor.setAlpha(getLineColor().getAlpha()); 
        modelRectangle.setDiagramLineColor(diagramLineColor);
        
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
        
        modelRectangle.setDiagramFont(diagramFont);
        
        synChronizationBarDiagram.setRectangle(modelRectangle);
        
        modelInfoHelper.insert(this.diagramPanelId,synChronizationBarDiagram);
        
       update(graphics2D);
        
    }    
    
    
    @Override
    public Object removeNotify() {
        
      Object object =  modelInfoHelper.removeModelObject(getDiagramParentId() ,getDiagramId() );
            
        super.removeNotify();
        
        return object;
    }
    
    /**
     * 
     * @param graphics2D 
     */
    @Override
    public void update(Graphics2D graphics2D) {
        
       actualizarDibujo();
       
       if(name==null){ 
            name =   new Text(x, y,   graphics2D, font,Text.DEFAULT_TEXT_MARGIN,Text.DEFAULT_TEXT_MARGIN,Text.DEFAULT_TEXT_MARGIN,Text.DEFAULT_TEXT_MARGIN);
            name.setFont(font);
            name.setFontColor(fontColor);       
       } 
          
       name.setText(modelSynChronizationBar.getName());
         
    }
    
    @Override
    public void setFont(Font font) {
        super.setFont(font);
        if(name!=null){
           name.setFont(font);
       } 
    }

    @Override
    public void setFontColor(Color fontColor) {
        super.setFontColor(fontColor);
        if(name!=null){
           name.setFontColor(fontColor);
       } 
    }    
    
    protected void actualizarDibujo(){
      
      GeoElementUtil.updateRectangle(x, y, height, width, this, synChronizationBarDiagram.getRectangle());
 
    }
    
    @Override
    public void move(double dx, double dy) {
        super.move(dx, dy);
        actualizarDibujo();
    }   
    
    @Override
    public void moveTo(double mx, double my) {
        super.moveTo(mx, my);
        actualizarDibujo();
    }
    
    
 
    

    @Override
    public void draw(Graphics2D g) {
        if(getStroke()!=null){
           g.setStroke(getStroke());
        }

        if(getBackGroundColor()!=null){
            g.setColor(getBackGroundColor()); 
            ((Graphics2D)g).fill(this);
        }      

        if(getLineColor()!=null){
            g.setColor(getLineColor());
        } 
        
        g.draw(this);
        
        if(name!=null){
            name.x = (int)getX();
            name.y = (int)getY()+ (int)getHeight();
            name.draw(g);
        }
        
        if(isSelected){
            for (int i = 0; i < moveControls.size(); i++) {

                Rectangle rectangle = moveControls.get(i);
                if(rectangle.getStroke()!=null){
                   g.setStroke(rectangle.getStroke());
                }

                if(rectangle.getBackGroundColor()!=null){
                    g.setColor(rectangle.getBackGroundColor());
                    ((Graphics2D)g).fill(rectangle);
                }      

                if(rectangle.getLineColor()!=null){
                    g.setColor(rectangle.getLineColor());
                }

                g.draw(rectangle);
            }
        }
        
        
    }
 
     
    @Override
    public void dragg(double mouseX, double mouseY,double dx, double dy) { 
        super.dragg(mouseX, mouseY, dx, dy);
         
        
        actualizarDibujo();         
        
    }
     

    @Override
    public String getModelId() {
        return modelSynChronizationBar.getId();
    }

    @Override
    public String getDiagramId() {
        return synChronizationBarDiagram.getId();
    }

    @Override
    public String getDiagramParentId() {
        return diagramPanelId;
    }

    @Override
    public String getModelParentId() {
        return modelSynChronizationBar.getParentId();
    }
 
      
    @Override
    public boolean acceptRelation(Class relation) {
        return relacionableBase.acceptRelation(relation);
    }

    @Override
    public void addRelationReferences(Relation relation) {
        relacionableBase.addRelationReferences(relation);
    }

    @Override
    public void removeRelationReferences(Relation relation) {
        relacionableBase.removeRelationReferences(relation);
    }

    @Override
    public List<Relation> listRelationReferences() {
        return relacionableBase.listRelationReferences();
    }

    @Override
    public void actualizarRelacion(Relacionable relacionable) {
        relacionableBase.actualizarRelacion(relacionable);
    }
    
    @Override
    public boolean acceptRelationEndSide(Class rc, CustomShape otherSide) {
        return relacionableBase.acceptRelationEndSide(rc, otherSide);
    }    

    @Override
    public boolean acceptRelation(Class relationClass, boolean checkHasFirst) {
       return relacionableBase.acceptRelation(relationClass, checkHasFirst);
    }
    
    @Override
    public void addRelationAceptCombination(Class c, AcceptedRelationInfo aceptCombination) {
        relacionableBase.addRelationAceptCombination(c, aceptCombination);
    }    
    
    @Override
    public String getType() {
        return "orgChartChronizationBarElement";
    }

    @Override
    public ModelSynChronizationBar getModelObject() {
        return modelSynChronizationBar;
    }

    @Override
    public SynChronizationBarDiagram getDiagramObject() {
        return synChronizationBarDiagram;
    }


    @Override
    public boolean checkInUse() {
        return false;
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
        return getDiagramObject().getRealDiagramParentId();
    }

    @Override
    public void setRealDiagramParentId(String diagramId) {
        getDiagramObject().setRealDiagramParentId(diagramId);
    }  
    
    @Override
    public void setParent(Container parent) {
        super.setParent(parent); 
        if(parent instanceof ModelInfoUpdate){
            setRealDiagramParentId( ((ModelInfoUpdate)parent).getDiagramId() );
        }else if(parent==null){
             setRealDiagramParentId(null);
        }
    }     
    
    
    
    
}
