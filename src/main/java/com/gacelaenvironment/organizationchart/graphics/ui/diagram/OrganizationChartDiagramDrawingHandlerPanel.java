/*
 * Copyright 2015 Gacela Environment, Inc. All rights reserved.
 * Gacela Environment PROPRIETARY/CONFIDENTIAL. Use is subject to license terms.
 */


package com.gacelaenvironment.organizationchart.graphics.ui.diagram;
   
import com.gacelaenvironment.graphics.geom.Line;
import com.gacelaenvironment.graphics.geom.Line.CustomMcLine; 
import com.gacelaenvironment.graphics.geom.ifaces.Relacionable;  
import com.gacelaenvironment.graphics.geom.Rectangle; 
import com.gacelaenvironment.graphics.geom.common.NoteElement;
import com.gacelaenvironment.graphics.geom.common.NoteLinkElement;
import com.gacelaenvironment.graphics.geom.ifaces.CustomShape;
import com.gacelaenvironment.graphics.geom.ifaces.Seleccionable; 
import com.gacelaenvironment.utils.ExternalAction; 
import com.gacelaenvironment.graphics.geom.common.CommonPackageElement;
import com.gacelaenvironment.graphics.geom.custom.AcceptedRelationInfo;
import com.gacelaenvironment.graphics.geom.ifaces.Container;
import com.gacelaenvironment.graphics.geom.ifaces.Relation; 
import com.gacelaenvironment.graphics.geom.common.ActorElement;
import com.gacelaenvironment.graphics.ui.diagram.DefaultDiagramDrawingHandlerPanel;   
import com.gacelaenvironment.graphics.util.GraphicUtil;
import com.gacelaenvironment.model.ActorDiagram;
import com.gacelaenvironment.model.ApplicationDiagram;
import com.gacelaenvironment.model.DepartmentDiagram;
import com.gacelaenvironment.model.ModelActor;
import com.gacelaenvironment.model.ModelApplication;
import com.gacelaenvironment.model.ModelDepartment;
import com.gacelaenvironment.model.ModelOrgChartDependency;
import com.gacelaenvironment.model.ModelRol;
import com.gacelaenvironment.model.ModelSynChronizationBar;
import com.gacelaenvironment.model.OrgChartDependencyDiagram;
import com.gacelaenvironment.model.OrganizationChartDiagramPanel;
import com.gacelaenvironment.model.RolDiagram;
import com.gacelaenvironment.model.SynChronizationBarDiagram;
import com.gacelaenvironment.model.handler.ModelInfoHandlerI;
import com.gacelaenvironment.model.handler.bean.ObjectConfigInfo;
import com.gacelaenvironment.model.vo.ModelActorVO;
import com.gacelaenvironment.model.vo.ModelApplicationVO;
import com.gacelaenvironment.model.vo.ModelDepartmentVO;
import com.gacelaenvironment.model.vo.ModelOrgChartDependencyVO;
import com.gacelaenvironment.model.vo.ModelRolVO;
import com.gacelaenvironment.model.vo.ModelSynChronizationBarVO;
 
import com.gacelaenvironment.organizationchart.graphics.ui.geom.ApplicationElement;
import com.gacelaenvironment.organizationchart.graphics.ui.geom.DepartmentElement;
import com.gacelaenvironment.organizationchart.graphics.ui.geom.OrgChartDependencyElement;
import com.gacelaenvironment.organizationchart.graphics.ui.geom.OrgChartSynChronizationBarElement;
import com.gacelaenvironment.organizationchart.graphics.ui.geom.RolElement;
import com.gacelaenvironment.utils.exceptions.LimitedEditionException; 
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.event.MouseEvent;
import java.awt.geom.Point2D; 
import java.util.ArrayList;
import java.util.EventObject;
import java.util.HashMap;
import java.util.List;
import java.util.Map; 


/**
 * 
 * @author Eduardo IT
 */
public class OrganizationChartDiagramDrawingHandlerPanel extends DefaultDiagramDrawingHandlerPanel<OrganizationChartDiagramPanel> implements OrganizationChartDiagramDrawingHandlerPanelI{

     
    
    public OrganizationChartDiagramDrawingHandlerPanel(ExternalAction initToolBarAction, OrganizationChartDiagramDrawingPanel parent,
                                            OrganizationChartDiagramPanel classDiagramPanel,
                                            ModelInfoHandlerI modelInfoHelper) {
        
        super(initToolBarAction,parent,modelInfoHelper, classDiagramPanel);
        
        
        mapRelatioMap.put(CREATE_DEPARTMENT,  DepartmentElement.class); 
        mapRelatioMap.put(CREATE_ENTERPRISE,  DepartmentElement.class); 
        mapRelatioMap.put(CREATE_GROUP,  RolElement.class); 
        mapRelatioMap.put(CREATE_ROL,  RolElement.class); 
        mapRelatioMap.put(CREATE_PROFILE, RolElement.class); 
        mapRelatioMap.put(CREATE_USER, RolElement.class); 
        
        mapRelatioMap.put(CREATE_ORGANIZATION_CHART_SynChronizationBar, OrgChartSynChronizationBarElement.class);   
        mapRelatioMap.put(CREATE_APPLICATION, ApplicationElement.class);   

        mapRelatioMap.put(CREATE_ORGANIZATION_CHART_DEPENDENCY, OrgChartDependencyElement.class);   
        
        //setContextMenu(new ClassDiagramContextMenu());
    }

     
    @Override
    protected void _customMouseDragged(MouseEvent e, Point2D point,double dx, double dy){
        if(currentOption == CREATE_DEPARTMENT || currentOption == CREATE_ENTERPRISE
                || currentOption == CREATE_GROUP || currentOption == CREATE_ROL
                    || currentOption == CREATE_PROFILE || currentOption == CREATE_USER
                || currentOption == CREATE_ORGANIZATION_CHART_SynChronizationBar
                || currentOption == CREATE_APPLICATION){
            
            if(cRectangle != null){ 
                if (cRectangle!=null){ 
                    cRectangle.setSize((int)dx,(int)dy);  
                    update( cRectangle); 
                }     
            }        
        }    
    }
       


    @Override
    protected void _customMousePressed(MouseEvent e, double pressedX, double pressedY) { 
        
        if(currentOption == CREATE_DEPARTMENT || currentOption == CREATE_ENTERPRISE
                || currentOption == CREATE_GROUP || currentOption == CREATE_ROL
                    || currentOption == CREATE_PROFILE || currentOption == CREATE_USER
                 || currentOption == CREATE_ORGANIZATION_CHART_SynChronizationBar
                 || currentOption == CREATE_APPLICATION
                ){
            
           if(cRectangle == null){
                //se crea un rectangulo
                cRectangle = new Rectangle((int) pressedX,(int) pressedY,0, 0);
            }else{
                cRectangle.setRect((int) pressedX,(int) pressedY,0,0);
            }
            //addShape(cRectangle,cRectangle.getX(),cRectangle.getY());
           addShape(cRectangle);
       
       }        
    }

    /**
     * 
     * @param pressedX
     * @param pressedY
     * @param creation
     * @param selectedShape
     * @param parentOnCreation
     * @return
     * @throws LimitedEditionException 
     */
    @Override
    protected Map<String,Object> _customMouseReleased(double pressedX, double pressedY, 
                                        Boolean creation, Boolean selectedShape, Container parentOnCreation) throws LimitedEditionException {
      
        
        Map<String,Object> ret = null;
      
//        Rectangle rec = getAcceptRectangle();
//        CustomShape csh;
//        String modelParentId = null;
//        if(rec!=null && StringUtils.isNotEmpty(rec.getId())){
//            String parentId = rec.getId();
//            String[] aux = parentId.split("---");
//            String shapeElementId = aux[1];
//            csh =  getShapeByIdentifier(shapeElementId);
//            if(csh instanceof ModelInfoUpdate){ 
//                modelParentId = ((ModelInfoUpdate)csh).getModelId();
//            }
//        }
        
        if(currentOption == CREATE_DEPARTMENT || 
                currentOption == CREATE_ENTERPRISE
                
                ){
            
            String type = "Department";
            if(currentOption == CREATE_ENTERPRISE){
                type = "Enterprise";
            }
             
            if(cRectangle != null){
                 
                    
                    int height =  (int)cRectangle.getHeight() <(int)Rectangle.DEFUALT_MIN_HEIGHT?(int)Rectangle.DEFUALT_MIN_HEIGHT:(int)cRectangle.getHeight();
                    int width  =  (int)cRectangle.getWidth() <(int)Rectangle.DEFUALT_MIN_WIDTH?(int)Rectangle.DEFUALT_MIN_WIDTH:(int)cRectangle.getWidth();
                 
                    DepartmentElement buttonComponentElement = createDepartmentElement(modelDiagramPanel.getParentId(),cRectangle.getX(),
                           cRectangle.getY(),width,height, type);
                    buttonComponentElement.update(getGraphic2D());
                    
                    ret = new HashMap<>();
                    ret.put("creacion", Boolean.TRUE);
                    ret.put("seleccionado", selectedShape);
                    ret.put("figura", buttonComponentElement);
        
                 
            }
            
           }else if(currentOption == CREATE_ROL || currentOption == CREATE_PROFILE || currentOption == CREATE_GROUP){

                if(cRectangle != null ){ 
                    
                    String type = "Rol";
                    if(currentOption == CREATE_GROUP){
                        type = "Group";
                    }else if(currentOption == CREATE_PROFILE){
                        type = "Profile";
                    }
                    
                    int height =  (int)cRectangle.getHeight() <(int)Rectangle.DEFUALT_MIN_HEIGHT?(int)Rectangle.DEFUALT_MIN_HEIGHT:(int)cRectangle.getHeight();
                    int width  =  (int)cRectangle.getWidth() <(int)Rectangle.DEFUALT_MIN_WIDTH?(int)Rectangle.DEFUALT_MIN_WIDTH:(int)cRectangle.getWidth();
 
                    RolElement containerComponentElement = createRolElement(modelDiagramPanel.getParentId(), cRectangle.getX(),
                           cRectangle.getY(),width,height, type );

                    ret = new HashMap<>();
                    ret.put("creacion", Boolean.TRUE);
                    ret.put("seleccionado", selectedShape);
                    ret.put("figura", containerComponentElement);
 
                }           
           }else if(currentOption == CREATE_ORGANIZATION_CHART_SynChronizationBar){

                if(cRectangle != null ){ 
                    
                    int height =  2;//(int)cRectangle.getHeight() <(int)Rectangle.DEFUALT_MIN_HEIGHT?(int)Rectangle.DEFUALT_MIN_HEIGHT:(int)cRectangle.getHeight();
                    int width  =  (int)cRectangle.getWidth() <(int)200?(int)200:(int)cRectangle.getWidth();
 
                    OrgChartSynChronizationBarElement synChronizationBarElement = createSynChronizationBarElement(cRectangle.getX(),
                       cRectangle.getY(),width,height);
                
                    synChronizationBarElement.update(getGraphic2D());

                    ret = new HashMap<>();
                    ret.put("creacion", Boolean.TRUE);
                    ret.put("seleccionado", selectedShape);
                    ret.put("figura", synChronizationBarElement);
 
                }           
           }else if(currentOption == CREATE_USER){

                if(cRectangle != null ){ 
                    
                    int height =  (int)cRectangle.getHeight() <(int)Rectangle.DEFUALT_MIN_HEIGHT?(int)Rectangle.DEFUALT_MIN_HEIGHT:(int)cRectangle.getHeight();
                    int width  = (int)cRectangle.getWidth() <(int)Rectangle.DEFUALT_MIN_WIDTH?(int)Rectangle.DEFUALT_MIN_WIDTH:(int)cRectangle.getWidth();
 
                    ActorElement actorElement = createActorDiagram(cRectangle.getX(),  cRectangle.getY(),width,height);
                    actorElement.update(getGraphic2D());
                  
                    ret = new HashMap<>();
                    ret.put("creacion", Boolean.TRUE);
                    ret.put("seleccionado", selectedShape);
                    ret.put("figura", actorElement);
 
                }  
                
           } else if(currentOption == CREATE_APPLICATION){

                if(cRectangle != null ){ 
                    
                    int height =  2;//(int)cRectangle.getHeight() <(int)Rectangle.DEFUALT_MIN_HEIGHT?(int)Rectangle.DEFUALT_MIN_HEIGHT:(int)cRectangle.getHeight();
                    int width  =  (int)cRectangle.getWidth() <(int)200?(int)200:(int)cRectangle.getWidth();
 
                    ApplicationElement applicationElement = createApplicationElement(modelDiagramPanel.getParentId(), cRectangle.getX(),
                           cRectangle.getY(),width,height );

                    ret = new HashMap<>();
                    ret.put("creacion", Boolean.TRUE);
                    ret.put("seleccionado", selectedShape);
                    ret.put("figura", applicationElement);
 
                }   
                
           } 

            
        
       return ret;
    } 
    
    
    private OrgChartSynChronizationBarElement createSynChronizationBarElement(double x, double y, int width, int height) {
        
        OrgChartSynChronizationBarElement orgChartSynChronizationBarElement = new OrgChartSynChronizationBarElement(x, y, width, height, (Graphics2D)panel.getGraphics(), 
                currentFont,modelDiagramPanel.getParentId(), modelDiagramPanel.getId(),modelInfoHelper);
        
        orgChartSynChronizationBarElement.addRelationAceptCombination(OrgChartDependencyElement.class, new AcceptedRelationInfo(DepartmentElement.class)); 
        orgChartSynChronizationBarElement.addRelationAceptCombination(OrgChartDependencyElement.class, new AcceptedRelationInfo(RolElement.class));
        orgChartSynChronizationBarElement.addRelationAceptCombination(OrgChartDependencyElement.class, new AcceptedRelationInfo(ApplicationElement.class));
         
        return orgChartSynChronizationBarElement;
        
    }    
    
    /**
     * Crea un ClassElement, pasando como parametro
     * el identificador del paquete padre del modelo que tiene el classDiagramPanel
     * y el identificador del diagrama al cual pertenecera el dibujo
     * @param modelParentId
     * @param x
     * @param y
     * @param width
     * @param height
     * @return 
     */
    private DepartmentElement createDepartmentElement(String modelParentId, double x, double y, int width, int height, String type) {
        return new DepartmentElement(x, y, width, height, (Graphics2D)panel.getGraphics(), 
                currentFont,modelParentId, modelDiagramPanel.getId(),modelInfoHelper,type);
                
    } 
    
    private RolElement createRolElement(String modelParentId, double x, double y, int width, int height, String type) {
        return new RolElement(x, y, width, height, (Graphics2D)panel.getGraphics(), 
                currentFont,modelParentId, modelDiagramPanel.getId(),modelInfoHelper,type);
                
    }
    
    private ApplicationElement createApplicationElement(String modelParentId, double x, double y, int width, int height ) {
        return new ApplicationElement(x, y, width, height, (Graphics2D)panel.getGraphics(), 
                currentFont,modelParentId, modelDiagramPanel.getId(),modelInfoHelper);
                
    }
      
    private ActorElement createActorDiagram(double x, double y, int width, int height) {
        ActorElement actorElement =  new ActorElement(x, y, width, height, (Graphics2D)panel.getGraphics(), 
                                            currentFont,modelDiagramPanel.getParentId(), modelDiagramPanel.getId(),modelInfoHelper);
        
        actorElement.addRelationAceptCombination(OrgChartDependencyElement.class, new AcceptedRelationInfo(DepartmentElement.class));
        actorElement.addRelationAceptCombination(OrgChartDependencyElement.class, new AcceptedRelationInfo(OrgChartSynChronizationBarElement.class));
        actorElement.addRelationAceptCombination(OrgChartDependencyElement.class, new AcceptedRelationInfo(RolElement.class));
        actorElement.addRelationAceptCombination(OrgChartDependencyElement.class, new AcceptedRelationInfo(ApplicationElement.class));
        
        return actorElement;
    }    
    /**
     * 
     * @param primerRelacionable
     * @param segundoRelacionable
     * @param relationLines
     * @return 
     */
    @Override
    protected Relation createRelation(Relacionable primerRelacionable, Relacionable segundoRelacionable, List<CustomMcLine> relationLines) {
        
        Relation relation = super.createRelation(primerRelacionable, segundoRelacionable, relationLines);
        
        if(relation == null){
            
            if(CREATE_RELACION == getCurrentOption()){

                if (CREATE_ORGANIZATION_CHART_DEPENDENCY == getSubRelationAction() ){

                    relation = new OrgChartDependencyElement(primerRelacionable, segundoRelacionable, lineType, GraphicUtil.initRectLine(primerRelacionable,segundoRelacionable, relationLines), 
                                             modelInfoHelper, modelDiagramPanel.getId(), currentFont);
                     
                } 
            } 

        }
        
        return relation;
    }


    /**
     * 
     * @param modelRelation
     * @param firstSideRelacionable
     * @param secondSideRelacionable
     * @param lineas
     * @return 
     */
    @Override
    protected CustomShape createDiagramRelationFromHidden(Object modelRelation , Relacionable firstSideRelacionable, 
                                                        Relacionable secondSideRelacionable, List<CustomMcLine> lineas) {
       
        CustomShape customShape = null;

        
        if(modelRelation instanceof ModelOrgChartDependency){

            customShape = new OrgChartDependencyElement(firstSideRelacionable, secondSideRelacionable, Line.OBLICUE_MULTI_LINE,lineas, 
                                      modelInfoHelper, modelDiagramPanel.getId(),currentFont,
                                    (ModelOrgChartDependency)modelRelation);
        
        }  
         
        
        
        return customShape;
              
            
    }    
    
    /**
     * Se cargan de ultimo las relaciones, para que ya esten
     * todas las figuras posibles que se quieran relacionar
     * @return 
     */
    @Override
    protected List<CommonPackageElement> _loadShapes() {
        
        List<CommonPackageElement> list = new ArrayList<>();
        
        //insertar todos las figuras
        for (DepartmentDiagram departmentDiagram : modelDiagramPanel.getDepartmentDiagram()) {
            
            ModelDepartment modelDepartment = (ModelDepartment) modelInfoHelper.getModelObjectById(departmentDiagram.getModelId());
            
            DepartmentElement departmentElement = new DepartmentElement((Graphics2D)panel.getGraphics(), 
                                               modelDiagramPanel.getId(),modelInfoHelper,modelDepartment,departmentDiagram);
            
            departmentElement.update(getGraphic2D()); 
            addShape(departmentElement);
      
        }
        
        for (RolDiagram rolDiagram : modelDiagramPanel.getRolDiagram()) {
            
            ModelRol inputComponent = (ModelRol) modelInfoHelper.getModelObjectById(rolDiagram.getModelId());
            
            RolElement inputComponentElement = new RolElement((Graphics2D)panel.getGraphics(), 
                                               modelDiagramPanel.getId(),modelInfoHelper,inputComponent,rolDiagram);
            
            inputComponentElement.update(getGraphic2D()); 
            addShape(inputComponentElement);
      
        } 
        
        for (ApplicationDiagram applicationDiagram : modelDiagramPanel.getApplicationDiagram()) {
            
            ModelApplication modelApplication = (ModelApplication) modelInfoHelper.getModelObjectById(applicationDiagram.getModelId());
            
            ApplicationElement applicationElement = new ApplicationElement((Graphics2D)panel.getGraphics(), 
                                               modelDiagramPanel.getId(),modelInfoHelper,modelApplication,applicationDiagram);
            
            applicationElement.update(getGraphic2D()); 
            addShape(applicationElement);
      
        }         
   
        for (SynChronizationBarDiagram synChronizationBarDiagram : modelDiagramPanel.getSynChronizationBarDiagram()) {
            
            ModelSynChronizationBar modelSynChronizationBar = (ModelSynChronizationBar) modelInfoHelper.getModelObjectById(synChronizationBarDiagram.getModelId());
            
            OrgChartSynChronizationBarElement orgChartSynChronizationBarElement = new OrgChartSynChronizationBarElement((Graphics2D)panel.getGraphics(), getFont(),
                                               modelDiagramPanel.getId(),modelInfoHelper,modelSynChronizationBar,synChronizationBarDiagram);
            
            orgChartSynChronizationBarElement.addRelationAceptCombination(OrgChartDependencyElement.class, new AcceptedRelationInfo(DepartmentElement.class)); 
            orgChartSynChronizationBarElement.addRelationAceptCombination(OrgChartDependencyElement.class, new AcceptedRelationInfo(RolElement.class));
            orgChartSynChronizationBarElement.addRelationAceptCombination(OrgChartDependencyElement.class, new AcceptedRelationInfo(ApplicationElement.class));

            
            orgChartSynChronizationBarElement.update(getGraphic2D()); 
            addShape(orgChartSynChronizationBarElement);
      
        } 
        
        for (ActorDiagram actorDiagram : modelDiagramPanel.getActorDiagram()) {
            
            ModelActor modelActor = (ModelActor) modelInfoHelper.getModelObjectById(actorDiagram.getModelId());
            
            ActorElement actorElement = new ActorElement((Graphics2D)panel.getGraphics(), getFont(),
                                               modelDiagramPanel.getId(),modelInfoHelper,modelActor,actorDiagram);
            
            actorElement.addRelationAceptCombination(OrgChartDependencyElement.class, new AcceptedRelationInfo(DepartmentElement.class));
            actorElement.addRelationAceptCombination(OrgChartDependencyElement.class, new AcceptedRelationInfo(OrgChartSynChronizationBarElement.class));
            actorElement.addRelationAceptCombination(OrgChartDependencyElement.class, new AcceptedRelationInfo(RolElement.class));
            actorElement.addRelationAceptCombination(OrgChartDependencyElement.class, new AcceptedRelationInfo(ApplicationElement.class));

            actorElement.update(getGraphic2D()); 
            addShape(actorElement);
      
        }        
        
        
        for (OrgChartDependencyDiagram dependencyDiagram : modelDiagramPanel.getOrgChartDependencyDiagram()) {
            
            //se le adiciona las clases objeto del diagrama al association
            
             //se le adiciona las clases objeto del diagrama al association
            ModelOrgChartDependency modelDependency = (ModelOrgChartDependency)modelInfoHelper.getModelObjectById(dependencyDiagram.getModelId());
            //buscar los rectangulos
            Relacionable startAssociationRelacionable = (Relacionable) findShapeByDiagramId(dependencyDiagram.getInitDiagramId());
            Relacionable endAssociationRelacionable   = (Relacionable) findShapeByDiagramId(dependencyDiagram.getFinalDiagramId());
            
            
            OrgChartDependencyElement dependencyElement = new OrgChartDependencyElement(startAssociationRelacionable, endAssociationRelacionable,  
                                         modelInfoHelper, modelDiagramPanel.getId(),dependencyDiagram,modelDependency);
            
            dependencyElement.update(getGraphic2D());
            //Rectangle2D rectangle2D = dependencyElement.getBounds2D();
            //addShape(dependencyElement, rectangle2D.getX(), rectangle2D.getY());
            addShape(dependencyElement);
        }    
         
        
         
        return list;
        
    }


    @Override
    public void processContainInfo() {
       // throw new UnsupportedOperationException("Not supported yet.");
    }    
    
    

    /**
     * figura diagrama del modelo
     * @param diagramObject
     * @return 
     */
    List<CustomShape> removeDrawObject(Object diagramObject) {
        List<CustomShape> eliminados = new ArrayList<>();
//        if(diagramObject instanceof ModelInfoUpdate){
//            removeShape(diagramObject);
//            eliminados.add(diagramObject);
//        }
        return eliminados;
    }

    void refreshDiagramRectangleDataTypes(String m) {
        actualizarTodasFiguras();
    }


    @Override
    protected ObjectConfigInfo _updateElement(EventObject eventObject, Seleccionable seleccionable) {
                
        ObjectConfigInfo objectConfigInfo = null;
          
        if(seleccionable instanceof DepartmentElement){

            objectConfigInfo = updateDepartmentElement((DepartmentElement)seleccionable); 

        }else if(seleccionable instanceof RolElement){

           objectConfigInfo =  updateRolElement((RolElement)seleccionable); 

        }else if(seleccionable instanceof OrgChartDependencyElement){

            objectConfigInfo = updateOrgChartDependencyElement((OrgChartDependencyElement)seleccionable);

        }else if(seleccionable instanceof OrgChartSynChronizationBarElement){

            objectConfigInfo = updateSynChronizationBarElement((OrgChartSynChronizationBarElement)seleccionable);

        }else if(seleccionable instanceof ApplicationElement){

            objectConfigInfo = updatApplicationElement((ApplicationElement)seleccionable);

        }else if(seleccionable instanceof ActorElement){

            objectConfigInfo = updateActorElement((ActorElement)seleccionable);

        } 
        
        
        return objectConfigInfo;
    }

    /**
     *  Actualizar la informacion de una clase del diagrama de clases
     * @param classElement 
     */
    private ObjectConfigInfo updateDepartmentElement(DepartmentElement classElement  ){
    
        ObjectConfigInfo objectConfigInfo = null;
        
       
        
        return objectConfigInfo;
 
   }
    
    private ObjectConfigInfo updateActorElement(ActorElement actorElement  ){
        
        ObjectConfigInfo objectConfigInfo = null;
        
        
        return objectConfigInfo;        
    }
        
    private ObjectConfigInfo updatApplicationElement(ApplicationElement classElement  ){
    
        ObjectConfigInfo objectConfigInfo = null;
        
       
        
        return objectConfigInfo;
 
   }    
    
    
   private ObjectConfigInfo updateRolElement(RolElement attributeElement) {
        
        ObjectConfigInfo objectConfigInfo = null;
       
       return objectConfigInfo;
   }
 
   
    private ObjectConfigInfo  updateOrgChartDependencyElement(OrgChartDependencyElement dependencyElement) {
         
        ObjectConfigInfo objectConfigInfo = null;
        
      
        
        return objectConfigInfo;
    }    
    
    
    private ObjectConfigInfo updateSynChronizationBarElement(OrgChartSynChronizationBarElement synChronizationBarElement) {
        
        ObjectConfigInfo objectConfigInfo = null;
        
        
        
        return objectConfigInfo;
    }    
       
    
  //  @Override
  //  protected ModelInfoUpdate _createShapeByTranferAction( Point.Double point, Object modelObject) {
       
  //      ModelInfoUpdate returnModelInfoUpdate =null;
        
//        if(modelObject instanceof ModelClass){
//
//            ModelClass modelClass = (ModelClass)modelObject;
//            ClassElement classElement = new ClassElement(point.x, point.y, Rectangle.DEFUALT_MIN_WIDTH, 
//                    Rectangle.DEFUALT_MIN_HEIGHT, getGraphic2D(), currentFont,  modelDiagramPanel.getId(), modelInfoHelper, modelClass);
//
//            classElement.setParentPanel(this);
//            addShape(classElement);
//            returnModelInfoUpdate = classElement;
//
//        }else if(modelObject instanceof ModelPackage){
//
//            ModelPackage modelPackage = (ModelPackage)modelObject;
//            
//            
//            PackageElement packageElement = new PackageElement(point.x, point.y, (int) Rectangle.DEFUALT_MIN_WIDTH,
//                                                    (int)Rectangle.DEFUALT_MIN_HEIGHT, (Graphics2D)panel.getGraphics(), 
//                currentFont, modelDiagramPanel.getId(),modelInfoHelper, modelPackage);
//            
//             
//            packageElement.setParentPanel(this);
//            addShape(packageElement);
//            returnModelInfoUpdate = packageElement;
//
//        }
        
 //       return returnModelInfoUpdate;
 //   }     
    
    /**
     * 
     * @param modelObjecId
     * @return 
     */
   // @Override
//    public boolean allowsTranferShapeById(String modelObjecId) {
        
 //       boolean canTranfer = false;
        
//        Object modelObject = modelInfoHelper.getModelObjectById(modelObjecId);
//        if(modelObject!=null){
//            if(modelObject instanceof ModelClass || modelObject instanceof ModelPackage){
//                canTranfer=true;
//            }
//        }
        
 //       return canTranfer;
 ////       
  //  }
    
    /**
     * 
     * @param zoomPercentage 
     */
    @Override
    public void setZoomPercentage(int zoomPercentage) {
        super.setZoomPercentage(zoomPercentage);
        modelDiagramPanel.setZoom(String.valueOf(zoomPercentage));
    }

    @Override
    protected void _mousePressed(MouseEvent e) { 
    }

    @Override
    public String getModelDiagramPanelId() {
        return modelDiagramPanel.getId();
    }

    @Override
    public String getDiagramPanelParentId() {
        return modelDiagramPanel.getParentId();
    }


    @Override
    protected NoteElement createNoteElement(double x, double y, Graphics2D graphics2D, Font currentFont, String modelDiagramPanelId, ModelInfoHandlerI modelInfoHelper) {
        
        NoteElement noteElement =  super.createNoteElement(x, y, graphics2D, currentFont, modelDiagramPanelId, modelInfoHelper);
        
        noteElement.addRelationAceptCombination(NoteLinkElement.class, new AcceptedRelationInfo(DepartmentElement.class));
        noteElement.addRelationAceptCombination(NoteLinkElement.class, new AcceptedRelationInfo(OrgChartSynChronizationBarElement.class));
        noteElement.addRelationAceptCombination(NoteLinkElement.class, new AcceptedRelationInfo(RolElement.class));
        
        return noteElement;
        
    } 









    


 
   
    
}
