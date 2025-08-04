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
import com.gacelaenvironment.graphics.geom.ifaces.ModelInfoClonable;
import com.gacelaenvironment.graphics.geom.ifaces.ModelInfoUpdate;
import com.gacelaenvironment.graphics.geom.ifaces.Relacionable;
import com.gacelaenvironment.graphics.geom.ifaces.Relation; 
import com.gacelaenvironment.graphics.geom.custom.AcceptedRelationInfo;
import com.gacelaenvironment.graphics.geom.ifaces.Contained;
import com.gacelaenvironment.graphics.geom.ifaces.Container;
import com.gacelaenvironment.graphics.geom.common.ActorElement;
import com.gacelaenvironment.model.DiagramBackGroundColor;
import com.gacelaenvironment.model.DiagramFont;
import com.gacelaenvironment.model.DiagramFontColor;
import com.gacelaenvironment.model.DiagramLineColor;
import com.gacelaenvironment.model.ModelDepartment;
import com.gacelaenvironment.model.DepartmentDiagram;
import com.gacelaenvironment.model.handler.ModelInfoHandlerI;
import com.gacelaenvironment.utils.Util;
import com.gacelaenvironment.utils.clone.CloneUtil;
import com.gacelaenvironment.utils.reflection.ReflectionUtil;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 *
 * @author Eduardo IT
 */
public class DepartmentElement  extends Rectangle.McRectangle implements Relacionable, Contained, ModelInfoUpdate<ModelDepartment,DepartmentDiagram>, ModelInfoClonable<DepartmentDiagram>{
    
    private ModelDepartment inputComponent;
    
    private DepartmentDiagram inputComponentDiagram;
    
    private String diagramPanelId;
    
    private ModelInfoHandlerI modelInfoHelper;
    
    private Text name;
    
    private RelacionableBase relacionableBase = new RelacionableBase(this) {

        @Override
        public void _fillInformation() {
            
           //listado de con quien se acepta la relacion
           //y si es con una clase de su mismo tipo, si acepta recursividad
           ArrayList<AcceptedRelationInfo> list = new ArrayList<>();
            
           list.add(new AcceptedRelationInfo(DepartmentElement.class, true)); 
           list.add(new AcceptedRelationInfo(RolElement.class));
           list.add(new AcceptedRelationInfo(ActorElement.class));
           list.add(new AcceptedRelationInfo(OrgChartSynChronizationBarElement.class));
           relationAceptCombination.put(OrgChartDependencyElement.class, list);
           
           //relacion de enlace de nota con una nota
           list = new ArrayList<>();
           list.add(new AcceptedRelationInfo(NoteElement.class)); 
           relationAceptCombination.put(NoteLinkElement.class, list);
           
            
        } 

    };     
    
    
   /** 
    *  Se usa cdo se carga el diagrama
    * @param graphics2D
    * @param pDiagramPanelId
    * @param drawingPanelInfoHelper
    * @param ModelDepartment
    * @param inputComponentDiagram 
    */
    public DepartmentElement(Graphics2D graphics2D,   String pDiagramPanelId,
                ModelInfoHandlerI drawingPanelInfoHelper, ModelDepartment ModelDepartment, 
                DepartmentDiagram inputComponentDiagram) {
        
        super(inputComponentDiagram.getRectangle().getX(),inputComponentDiagram.getRectangle().getY(),
                    inputComponentDiagram.getRectangle().getWitdh(),inputComponentDiagram.getRectangle().getHeight(),
                    new Color(inputComponentDiagram.getRectangle().getDiagramLineColor().getRed(), 
                        inputComponentDiagram.getRectangle().getDiagramLineColor().getGreen(),
                        inputComponentDiagram.getRectangle().getDiagramLineColor().getBlue(),
                        inputComponentDiagram.getRectangle().getDiagramLineColor().getAlpha()),
                    new Color(inputComponentDiagram.getRectangle().getDiagramBackGroundColor().getRed(), 
                        inputComponentDiagram.getRectangle().getDiagramBackGroundColor().getGreen(),
                        inputComponentDiagram.getRectangle().getDiagramBackGroundColor().getBlue(),
                        inputComponentDiagram.getRectangle().getDiagramBackGroundColor().getAlpha()), 
                   new Font(inputComponentDiagram.getRectangle().getDiagramFont().getName(), 
                            inputComponentDiagram.getRectangle().getDiagramFont().getStyle(), 
                            inputComponentDiagram.getRectangle().getDiagramFont().getSize()),
                   new Color(inputComponentDiagram.getRectangle().getDiagramFont().getDiagramFontColor().getRed(), 
                        inputComponentDiagram.getRectangle().getDiagramFont().getDiagramFontColor().getGreen(),
                        inputComponentDiagram.getRectangle().getDiagramFont().getDiagramFontColor().getBlue(),
                        inputComponentDiagram.getRectangle().getDiagramFont().getDiagramFontColor().getAlpha()));
        
        this.diagramPanelId = pDiagramPanelId;
        this.modelInfoHelper = drawingPanelInfoHelper; 
        this.inputComponent = ModelDepartment;
        this.inputComponentDiagram = inputComponentDiagram;
          
        
        setMinWidth(20);
        setMinHeight(20);
        
        setDefaultMinHeight(20);        
        setDefaultMinWidth(20);
        
        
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
  * @param ModelDepartment 
  */
    public DepartmentElement(double x, double y, double pWidth, double pHeight,
                Graphics2D graphics2D, Font font,String pDiagramPanelId,
                ModelInfoHandlerI drawingPanelInfoHelper, ModelDepartment ModelDepartment) {
        
        super(x, y, pWidth, pHeight);
        
        this.diagramPanelId = pDiagramPanelId;
        this.modelInfoHelper = drawingPanelInfoHelper; 
        this.inputComponent = ModelDepartment;
         setBackGroundColor(new Color(255, 255, 255)); 
        
        createNewEndStateDiagram(ModelDepartment.getId(), graphics2D);
        
        setMinWidth(20);
        setMinHeight(20);
        
        setDefaultMinHeight(20);        
        setDefaultMinWidth(20);        
        
        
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
     * @param type 
     */
    public DepartmentElement(double x, double y, double pWidth, double pHeight,
                Graphics2D graphics2D, Font font,String modelPackageId, String pDiagramPanelId,
                ModelInfoHandlerI drawingPanelInfoHelper, String type) {
        
 
        super(x, y, pWidth, pHeight);
        
        this.diagramPanelId = pDiagramPanelId;
        this.modelInfoHelper = drawingPanelInfoHelper; 
        setBackGroundColor(new Color(255, 255, 255));
        
        createNewDiagramAndModelEndState(modelPackageId,graphics2D,type); 
        
        
        
        setMinWidth(20);
        setMinHeight(20);
         
        setDefaultMinHeight(20);        
        setDefaultMinWidth(20);        
         
        
    }
    
    
   /**
     * Crea el bean q serializa la informacion del dibujo
     * Crea el ben q representa la informacion de la clase en el modelo
     * @param modelPackageParentId 
     */
    private void createNewDiagramAndModelEndState(String modelPackageId, Graphics2D graphics2D,String type) {
        
        inputComponent = (ModelDepartment)modelInfoHelper.newInstance(ModelDepartment.class);
        inputComponent.setParentId(modelPackageId);
        inputComponent.setName( type + " " + Util.nextNumber(inputComponent.getClass()));  
        inputComponent.setType(type);
        
        //adicionandolo al modelo
        modelInfoHelper.insert(modelPackageId,inputComponent);

        createNewEndStateDiagram(inputComponent.getId(), graphics2D);
        
    }   
    
    
    
    private void createNewEndStateDiagram(String useCaseId, Graphics2D graphics2D) {
        
        
        inputComponentDiagram = (DepartmentDiagram)modelInfoHelper.newInstance(DepartmentDiagram.class);
        inputComponentDiagram.setModelId(useCaseId);
        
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
        
        inputComponentDiagram.setRectangle(modelRectangle);
        
        modelInfoHelper.insert(this.diagramPanelId,inputComponentDiagram);
        
       update(graphics2D);
        
    }    
    
    @Override
    public DepartmentDiagram cloneDiagramElement(Graphics2D graphics2D, Map<String,String> mapNewModelIds) {
        
        DepartmentDiagram initStateDiagramCloned = (DepartmentDiagram)modelInfoHelper.newInstance(DepartmentDiagram.class);
        initStateDiagramCloned.setModelId(mapNewModelIds!=null && mapNewModelIds.containsKey(getModelId())?mapNewModelIds.get(getModelId()):getModelId());
        
        initStateDiagramCloned.setRectangle((com.gacelaenvironment.model.Rectangle)CloneUtil.clone(inputComponentDiagram.getRectangle()));
        
        modelInfoHelper.insert(this.diagramPanelId,initStateDiagramCloned);
                
        return initStateDiagramCloned;
    }    
    
    @Override
    public Object removeNotify() {
        
      Object ob = modelInfoHelper.removeModelObject(getModelParentId(),getModelId());
            
        super.removeNotify();
        
        return ob;
    }
    
    
    /**
     * 
     * @param graphics2D 
     */
    @Override
    public void update(Graphics2D graphics2D) {
        
        actualizarDibujo();
        
        if(name==null){
            
            name =   new Text(x, y, graphics2D, font,Text.DEFAULT_TEXT_MARGIN,Text.DEFAULT_TEXT_MARGIN,Text.DEFAULT_TEXT_MARGIN,Text.DEFAULT_TEXT_MARGIN);
            name.setFont(font);
            name.setFontColor(fontColor);       

        } 
          
        name.setText(inputComponent.getName());
        fixWidthToPackageName(); 
        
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
      
        
        GeoElementUtil.updateRectangle(x, y, height, width, this, inputComponentDiagram.getRectangle()); 
     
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
    public void _drawingShape(Graphics2D g) { 
    }

    @Override
    protected void _drawingAttributes(Graphics2D g) {
        
        if(getStroke()!=null){
           g.setStroke(getStroke());
        }
        
        if(getBackGroundColor()!=null){
            g.setColor(getBackGroundColor());  
        }    
        g.fillRoundRect(x,y,width,height,10,10);
        
        if(name != null){  
            name.x =  (int)getCenterX() - (int)(name.getWidth()/2);
            name.y =  (int)getCenterY() - (int)(name.getHeight()/2);  
            name.draw(g); 
        }        
        
        if(getLineColor()!=null){
            g.setColor(getLineColor());
        }  
        g.drawRoundRect(x,y,width,height,10,10);
       
    }
 
     
    @Override
    public void dragg(double mouseX, double mouseY,double dx, double dy) { 
        super.dragg(mouseX, mouseY, dx, dy);
        fixWidthToPackageName(); 
        
        actualizarDibujo();         
        
    }
     

    @Override
    public String getModelId() {
        return inputComponent.getId();
    }

    @Override
    public String getDiagramId() {
        return inputComponentDiagram.getId();
    }

    @Override
    public String getDiagramParentId() {
        return diagramPanelId;
    }

    @Override
    public String getModelParentId() {
        return inputComponent.getParentId();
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
        return getModelObject().getType();
    }

    @Override
    public ModelDepartment getModelObject() {
        return inputComponent;
    }

    @Override
    public DepartmentDiagram getDiagramObject() {
        return inputComponentDiagram;
    }
        @Override
    public boolean checkInUse() {
        return false;
    }
    
     
  @Override
    public void moveNotify(Container newParent) {
           
        if(getParent()!=null ){ 
            getParent().childRemoveNotify(getId());   
        } 
         
        if(newParent!=null){
            newParent.add(this);
        } 
        
        setParent(newParent);
          
    }   
    
    

    @Override
    public String getName() {
        return getModelName();
    } 
    
    @Override
    public String getModelName() {
        return (String)ReflectionUtil.invoqueMethdod(getModelObject(), "getName");
    }   
     
    
    protected void fixWidthToPackageName() {
        if(name!=null){
            if(width< name.getWidth()){
                width = (int)name.getWidth();
                moveMovingControls();
            } 
            
            if(height< name.getHeight()){
                height = (int)name.getHeight();
                moveMovingControls();
            } 
            
        }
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

