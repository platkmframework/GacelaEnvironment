
/*
 * Copyright 2015 Gacela Environment, Inc. All rights reserved.
 * Gacela Environment PROPRIETARY/CONFIDENTIAL. Use is subject to license terms.
 */

package com.gacelaenvironment.model.handler;

import com.gacelaenvironment.architecturepackage.model.handler.CycleInheritancesException; 
import com.gacelaenvironment.io.JacobXMLoaderFactory;
import com.gacelaenvironment.model.DataBaseDiagramPanel;
import com.gacelaenvironment.model.DbField;
import com.gacelaenvironment.model.DbRelation;
import com.gacelaenvironment.model.DbTable;
import com.gacelaenvironment.model.DiagramElement;
import com.gacelaenvironment.model.ExtensionSructure;
import com.gacelaenvironment.model.GacelaModel;  
import com.gacelaenvironment.model.ModelAssociation;
import com.gacelaenvironment.model.ModelGeneralization;
import com.gacelaenvironment.model.NoteLinkDiagram;
import com.gacelaenvironment.model.PackageDiagram;  
import com.gacelaenvironment.model.Stereotype;
import com.gacelaenvironment.model.TaggedValue; 
import com.gacelaenvironment.model.handler.bean.CopyPasteResultBean;
import com.gacelaenvironment.utils.clone.BadConfigurationException;
import com.gacelaenvironment.utils.desktop.treenode.GacelaMutableTreeNode;
import com.gacelaenvironment.model.handler.bean.ObjectConfigInfo;
import com.gacelaenvironment.model.reader.ObjectReference;
import com.gacelaenvironment.model.reader.RelationInfoBean; 
import com.gacelaenvironment.model.tree.TreeElement;
import com.gacelaenvironment.model.tree.TreeElementBelong;
import com.gacelaenvironment.model.tree.xml.TreeEvenManagerMappingHandler;
import com.gacelaenvironment.model.vo.AttributesVO;
import com.gacelaenvironment.model.vo.DbFieldVO;
import com.gacelaenvironment.model.vo.DbRelationVO;
import com.gacelaenvironment.model.vo.DbTableVO;
import com.gacelaenvironment.model.vo.ExtensionSructureVO;
import com.gacelaenvironment.model.vo.ModelAssociationVO;
import com.gacelaenvironment.model.vo.ModelGeneralizationVO;
import com.gacelaenvironment.model.vo.StereotypeVO;
import com.gacelaenvironment.model.vo.TaggedValueDataVO;
import com.gacelaenvironment.model.vo.TaggedValueVO;
import com.gacelaenvironment.repository.database.vo.DbMappingVO;
import com.gacelaenvironment.repository.language.vo.MappingVO;
import com.gacelaenvironment.utils.list.LogicRemoveList;   
import com.gacelaenvironment.utils.Util;
import com.gacelaenvironment.utils.clone.CloneUtil;
import com.gacelaenvironment.utils.contained.ContainedElement;
import com.gacelaenvironment.utils.contained.DataModelContainedElement;
import com.gacelaenvironment.utils.contained.DataModelContainedInformation;
import com.gacelaenvironment.utils.contained.DataModelContainedRelations;
import com.gacelaenvironment.utils.contained.DiagramContainedRelation;
import com.gacelaenvironment.utils.contained.ReferencedInformation;
import com.gacelaenvironment.utils.exceptions.SaveXMLException;
import com.gacelaenvironment.utils.list.NameVO;
import com.gacelaenvironment.utils.list.ObjectMethodToProcess;
import com.gacelaenvironment.utils.list.PartRelationReferences;
import com.gacelaenvironment.utils.reflection.ReflectionUtil;
import com.sun.tools.xjc.runtime.JAXBContextFactory;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JTree;
import javax.swing.tree.DefaultTreeModel;
import javax.swing.tree.TreeNode;
 

import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXBException;
import jakarta.xml.bind.Unmarshaller;

import org.apache.commons.lang3.StringUtils;

/**
 * Interface que contiene los metodos para actualizar la informacion
 * del objeto del modelo
 * @author Eduardo IT
 * CHANGED 2016-04-30
 */
public class ModelInfoHandler implements ModelInfoHandlerI{
    
    
    //public static final String C_DATABASE_MODEL_PANEL = "DATABASE_MODEL_PANEL";
    //public static final String C_DATABASE  = "DATABASE";
     
     
    private GacelaModel gacelaModel = null;    
    
    
    //contiene todas las referencias de todos los objetos del modelo
    //incluyendo las relaciones, diagramas y elementos del diagrama
    //nunca se borran de este mapa porque sirve como referencia
    //para cuando se quiera volver procesar un elemento desde su identificador
    private Map<String, Object> mapModelObject = null;
    
    //para un objeto del modelo, guarda por cada tipo de relacion, el identificador
    //de la relacion
    //Util: en el borrado del elemento, en la duplicacion del elemento
    private Map<String,Map<String, List<String>>> mapModelObjectRelationReferences = null;
     
  
            
    
    /**
     * Mantiene actualizada la informacion de referencias a objetos
     * en las propiedades de otro
     * Idobjetoreferenciado->IdObjectoContenedorReferencia->Informacion de referencia
     * Util:
     *  1-Cuando se borra un objeto, se busca en este mapa si tiene
     *    otros objetos con referencias a el en una o varias propiedades.
     *  2-Cuando se borra una referencia en una propiedad de un objeto
     *    se debe eliminar de este mapa.
     */
    private Map<String,Map<String,List<ReferencedInformation>>> mapModelObjectPropertyReferences = null;
     
    
    
    /**
     * Contiene para un objeto del modelo o relacion, la representacion en
     * cada diagrama, en un objeto del diagrama
     * Id objeto del modelo(objeto o relacion)->id del diagrama->id elemento del diagrama
     * Util:Cuando se borra en el arbol un objeto o una relacion
     */
    private Map<String,Map<String,List<String>>> mapModelObjectReferencesDiagram = null;
    
 
    private List<String> listRemovedElements;
    
    private Map<String,DataModelContainedElement> mapDataModelContaindElement;
    

    //para refrescar desde aqui los nodos del arbol
    //no es un valor obligatorio
//    JTree tree = null;
//    JTree dbTree = null;
    
    DataModelContainedInformation dataModelContaindInformation;
    
    public ModelInfoHandler() 
    {  
        
        this.mapModelObject = new HashMap<>();
        this.mapModelObjectRelationReferences = new HashMap<>();
        this.mapModelObjectPropertyReferences = new HashMap<>(); 
        this.mapModelObjectReferencesDiagram = new HashMap<>();
        this.listRemovedElements = new ArrayList<>(); 
        
    }
  
//    
//    public static ModelInfoHelper getInstance(){
//        
//        if (modelInfoHelper == null) {
//            modelInfoHelper = new ModelInfoHelper();
//        }
//
//        return modelInfoHelper;
//    }
    
    @Override
    public List setProjectInformation(GacelaModel pgacelaModel ){
          
        try {
            List auxOpenededDiagrams = new ArrayList();
            
            this.gacelaModel = pgacelaModel;
            
            //limpiar todos los contenedores de referencias
            //voler a cargarlos y tambien el arbol
            this.mapModelObject.clear();
            this.mapModelObjectRelationReferences.clear();
            this.mapModelObjectPropertyReferences.clear();
            this.mapModelObjectReferencesDiagram.clear();
            
            this.listRemovedElements.clear();
            
            JAXBContext context = JAXBContext.newInstance(DataModelContainedInformation.class);
            Unmarshaller unmarshaller = context.createUnmarshaller();
            
            // Leer desde resources
            InputStream is = ModelInfoHandler.class.getClassLoader().getResourceAsStream("model/DataModelContaindInformation.xml");
            dataModelContaindInformation = (DataModelContainedInformation) unmarshaller.unmarshal(is);
            
            mapDataModelContaindElement = new HashMap<>();
            
            if(dataModelContaindInformation!=null){
                DataModelContainedElement dataModelContaindElement;
                String packageName;
                String className;
                String classId;
                for (int i = 0; i < dataModelContaindInformation.getDataModelContainedElement().size(); i++) {
                    dataModelContaindElement = dataModelContaindInformation.getDataModelContainedElement().get(i);
                    packageName = dataModelContaindElement.getModelpackagename();
                    className =   dataModelContaindElement.getClassName();
                    
                    classId =  StringUtils.isNotEmpty(packageName)? packageName + "." + className: className;
                    mapDataModelContaindElement.put(classId, dataModelContaindElement);
                    
                    //guardar tambien en VO
                    packageName = dataModelContaindElement.getTransformPackageName();
                    className =   dataModelContaindElement.getTransformClassName();
                    
                    classId =  StringUtils.isNotEmpty(packageName)? packageName + "." + className: className;
                    mapDataModelContaindElement.put(classId, dataModelContaindElement);
                    
                } 
            }
             
                      
            if(gacelaModel!=null){
                loadRelationConfiguration(gacelaModel);
            }
            
            
        } catch (JAXBException ex) {
            Logger.getLogger(ModelInfoHandler.class.getName()).log(Level.SEVERE, null, ex);
        }
        return null;
    }
    
    /**
     * Guardando relaciones en la configuracion
     * desde el objeto de GacelaModel
     * @param gacelaModel 
     */
    public void loadRelationConfiguration(GacelaModel gacelaModel){
    
        List<DataModelContainedRelations> listDataModelContainedRelations = dataModelContaindInformation.getDataModelContainedRelations();
        if(listDataModelContainedRelations!=null){
            List list;
            for (DataModelContainedRelations DataModelContainedRelations : listDataModelContainedRelations) {
                list = (List)ReflectionUtil.invoqueMethdod(gacelaModel, "get" +DataModelContainedRelations.getClassName());
                if(list!=null){
                    
                    for (Object objectRelation : list) {
                        _loadRelationConfiguration(objectRelation,DataModelContainedRelations);
                    } 
                }
            }
        }
    }
    
    /**
     * 
     * @param objectRelation
     * @param DataModelContainedRelations 
     */
    public void _loadRelationConfiguration(Object objectRelation, DataModelContainedRelations DataModelContainedRelations){
    
        
        String idRelation = (String)ReflectionUtil.invoqueMethdod(objectRelation, "getId"); 

        //guardado en objeto relacion
        mapModelObject.put(idRelation, objectRelation);

        //guardando para el objeto del modelo la referencia
        //con la relacion
        //en el caso de relaciones recursivas se guarda una sola vez la referencia
        RelationInfoBean relationInfoBean = _getRelationIdentifiers(objectRelation, DataModelContainedRelations);

        if(relationInfoBean.clientId.equals(relationInfoBean.supplierId)){
            _processRelationReferences(relationInfoBean.clientId, idRelation, DataModelContainedRelations);
        }else{
            _processRelationReferences(relationInfoBean.clientId, idRelation, DataModelContainedRelations);
            _processRelationReferences(relationInfoBean.supplierId, idRelation, DataModelContainedRelations);
        }    
    
    }
    
    
/**
     * Guardando relaciones en la configuracion
     * desde un listado de objetos de relacion
     * Util: cuando se copia y pega en el arbol 
     * @param listRelations
     */
    public void _loadRelationConfiguration(List<Object> listRelations){
    
        if(listRelations!=null && !listRelations.isEmpty()){
             
            for (Object objectRelation : listRelations) { 
                DataModelContainedRelations DataModelContainedRelations = getDataModelContainedRelations(objectRelation.getClass().getSimpleName());
                
                String idRelation = (String)ReflectionUtil.invoqueMethdod(objectRelation, "getId");
                
                //guardado en objeto relacion
                mapModelObject.put(idRelation, objectRelation);

                //guardando para el objeto del modelo la referencia
                //con la relacion
                //en el caso de relaciones recursivas se guarda una sola vez la referencia
                RelationInfoBean relationInfoBean = _getRelationIdentifiers(objectRelation, DataModelContainedRelations);

                if(relationInfoBean.clientId.equals(relationInfoBean.supplierId)){
                    _processRelationReferences(relationInfoBean.clientId, idRelation, DataModelContainedRelations);
                }else{
                    _processRelationReferences(relationInfoBean.clientId, idRelation, DataModelContainedRelations);
                    _processRelationReferences(relationInfoBean.supplierId, idRelation, DataModelContainedRelations);
                }
            }
        
        }
         
    }   
    
   public DataModelContainedRelations  getDataModelContainedRelations(String relationClassName) {
         
         DataModelContainedRelations dataModelContainedRelations = null;
         
         if(StringUtils.isNotEmpty(relationClassName)){
             
             List<DataModelContainedRelations> relation = dataModelContaindInformation.getDataModelContainedRelations();
             
             if(relation!=null && relation.size()>0){
                 for (int i = 0; i < relation.size(); i++) {
                     DataModelContainedRelations dataModelContainedRelations1 = relation.get(i);
                     if(relationClassName.equals(dataModelContainedRelations1.getClassName())){
                         dataModelContainedRelations = dataModelContainedRelations1;
                         break;
                     }
                 }
             }
             
         }
         
         return dataModelContainedRelations;
         
    }  
    
    /**
     * auxiliar para obtener del DataModelContainedRelations
     * la informacion de una estructura de clase de relacion
     * @param relationObject
     * @param DataModelContainedRelations
     * @return 
     */
    protected RelationInfoBean _getRelationIdentifiers(Object relationObject, DataModelContainedRelations DataModelContainedRelations){
    
        RelationInfoBean relationInfoBean = new RelationInfoBean();
        relationInfoBean.clientPropertyName = DataModelContainedRelations.getClientId();//nombre del atriuto id cliente
        relationInfoBean.supplierPropertyName = DataModelContainedRelations.getSupplierId();//nombre del atributo id suministrador
    
        if(!DataModelContainedRelations.isFromObject()){

            relationInfoBean.clientId   = (String)ReflectionUtil.invoqueMethdod(relationObject, "get" +  Util.firstUpperCase(DataModelContainedRelations.getClientId()));
            relationInfoBean.supplierId = (String)ReflectionUtil.invoqueMethdod(relationObject, "get" + Util.firstUpperCase(DataModelContainedRelations.getSupplierId()));
         
        }else{
         
            //como es por objetos se itera para el cliente y para el suministrador
            //hasta llegar al objeto que contiene el atributo con el identificador
            //del cliente o supplier
            Object currentObject = relationObject;
            for (int k = 0; k < DataModelContainedRelations.getClientObject().size(); k++) {
                String clientClassName = DataModelContainedRelations.getClientObject().get(k);
                currentObject = ReflectionUtil.invoqueMethdod(currentObject, "get" + clientClassName); 
            }
            //obteniendo el identificador del cliente
            relationInfoBean.clientId = (String)ReflectionUtil.invoqueMethdod(currentObject, "get" + Util.firstUpperCase(DataModelContainedRelations.getClientId()));

            currentObject = relationObject;
            for (int k = 0; k < DataModelContainedRelations.getSupplierObject().size(); k++) {
                String supplierClassName = DataModelContainedRelations.getSupplierObject().get(k);
                currentObject = ReflectionUtil.invoqueMethdod(currentObject, "get" + supplierClassName); 
            }
            //obteniendo el identificador del cliente
            relationInfoBean.supplierId = (String)ReflectionUtil.invoqueMethdod(currentObject, "get" + Util.firstUpperCase(DataModelContainedRelations.getSupplierId()));
 
         }
                                 
        return relationInfoBean;
    }
    
    
    /**
     * guarda el valor del identificador de una de las partes en 
     * una relacion
     * @param DataModelContainedRelations
     * @param modelObjectRelationCloned
     * @param newId 
     * @param propertyName 
     * @param fromClient 
     */
    public void _setRelationIdentifier(DataModelContainedRelations DataModelContainedRelations, 
                                        Object modelObjectRelationCloned, String newId, String propertyName,
                                        boolean fromClient) {
       
        if(!DataModelContainedRelations.isFromObject()){
            ReflectionUtil.setValue(modelObjectRelationCloned, "set"+ Util.firstUpperCase(propertyName),newId);
        }else{
         
            //como es por objetos se itera para el cliente y para el suministrador
            //hasta llegar al objeto que contiene el atributo con el identificador
            //del cliente o supplier
            Object currentObject = modelObjectRelationCloned;
            List<String> list;
            //if(DataModelContainedRelations.getClientId().equals(propertyName)){
            if(fromClient){
                list = DataModelContainedRelations.getClientObject();
            //}else if(DataModelContainedRelations.getSupplierId().equals(propertyName)){
            }else{
                list = DataModelContainedRelations.getSupplierObject();
            }
            
            if(list!=null){
                for (String clientClassName : list) {
                    currentObject = ReflectionUtil.invoqueMethdod(currentObject, "get" + clientClassName); 
                }
            }
            
            ReflectionUtil.setValue(currentObject, "set"+ Util.firstUpperCase(propertyName),newId);
         }        
    }  
    
    
    
    /**
     * Pone un nuevo identificador de referencia en la propiedad del objeto
     * Si el valor es null en caso de los listados, borra y no pone nada mas
     * Util:Se usa en el copy-paste cuando se debe cambiar un identificador viejo
     * por el nuevo dado que el objeto referenciado tambien se duplico
     * @param oldReferenceId
     * @param newReferenceId 
     * @param modelObject 
     * @param referencedInformation 
     */
    protected void _setReferencesIdentifier(String oldReferenceId, String newReferenceId,  
                        Object modelObject ,ReferencedInformation referencedInformation){
        
        //Si tiene chequeo de referencias no es un listado.
        //Se determina que los listados no llevan
        //chequeo de referencia, porque se asume que el listado es homogeneo.
        //por lo tanto si lleva chequeo de referencia entonces es un atributo
        if(referencedInformation.isReferencesCheckField()){

            ReflectionUtil.setValue(modelObject,"set" + Util.firstUpperCase(referencedInformation.getPropertyName()), newReferenceId); 

        }else{

            //aqui si se chequea que sea si es listado o es un atribut
            //si tienen valores entonces entonces esa referenciado
            //automaticamente
            //el valor en referenceId, es el de los objetos del modelo
            //que estan siendo usados por el objeto con identificador id
            if("list".equals(referencedInformation.getType())){

                List list = (List)ReflectionUtil.invoqueMethdod(modelObject,"get" + Util.firstUpperCase(referencedInformation.getPropertyName()));
                if(list != null){
                    if(StringUtils.isNotEmpty(oldReferenceId)){
                        list.remove(oldReferenceId);
                    }
                    if(StringUtils.isNotEmpty(newReferenceId)){
                        list.add(newReferenceId); 
                    }
                }

            }else if("attribute".equals(referencedInformation.getType())){

                ReflectionUtil.setValue(modelObject,"set" + Util.firstUpperCase(referencedInformation.getPropertyName()), newReferenceId); 

            }
            
        }        
        
    }
    
    /**
     * 
     * @param modelId
     * @param idRelation
     * @param DataModelContainedRelations 
     */
    private void _processRelationReferences(String modelId, String idRelation, 
                    DataModelContainedRelations DataModelContainedRelations){
    
        if(!mapModelObjectRelationReferences.containsKey(modelId)){
            
            //guardar referencias de cada parte de la relacion
            Map<String, List<String>> auxMap = new HashMap<>(); 
            List auxList = new ArrayList();
            auxList.add(idRelation);
            auxMap.put(DataModelContainedRelations.getClassName(), auxList);
            mapModelObjectRelationReferences.put(modelId, auxMap); 
            
        }else{
            
            //existe el contenedor de referencias para el objeto del modelo
            Map<String, List<String>> auxMap = mapModelObjectRelationReferences.get(modelId);
            //puede que no lo contenga por es una nueva relacion
            if(!auxMap.containsKey(DataModelContainedRelations.getClassName())){
                List auxList = new ArrayList();
                auxList.add(idRelation);
                auxMap.put(DataModelContainedRelations.getClassName(), auxList);
            }else{
                auxMap.get(DataModelContainedRelations.getClassName()).add(idRelation); 
            }

        }    
    
    }
    
     
    
    /**
     * 
     * @param referenceId
     * @param modelObjectId
     * @param referencedInformation 
     */
    private void _setMapObjectReferences(String referenceId, String modelObjectId, ReferencedInformation referencedInformation) {

        if(!mapModelObjectPropertyReferences.containsKey(referenceId)){
             mapModelObjectPropertyReferences.put(referenceId, new HashMap<>());
        } 
        if(!mapModelObjectPropertyReferences.get(referenceId).containsKey(modelObjectId)){
            mapModelObjectPropertyReferences.get(referenceId).put(modelObjectId, new ArrayList<>());
        }

        mapModelObjectPropertyReferences.get(referenceId).get(modelObjectId).add(referencedInformation); 
    }    
    
    
    /**
     * elimina un objeto del modelo de su padre
     * Y DE LOS DIAGRAMAS
     * NO ELIMINA RELACIONES DEL MODELO
     * Si es una relacion se procesa en el metodo removeModelObject
     * Util:undo redo del move del arbol
     * @param modelParentId
     * @param modelId 
     */
    @Override
    public void removeFromParent(String modelParentId, String modelId) {
        Object modelParent;
        Object modelChild  = mapModelObject.get(modelId);
        
        if(modelChild!=null){
            
            if(!StringUtils.isEmpty(modelParentId) && !"GacelaModel".equals(modelParentId)){
                modelParent  = mapModelObject.get(modelParentId);
            }else{
                modelParent = gacelaModel;
            }
            
            //buscar la configuracion del padre
            if(modelParent!=null){
                
                ContainedElement containedElement = getContainedElement(modelParent.getClass().getName(),modelChild.getClass().getSimpleName());
                
                if(containedElement != null){
                     
                    if("list".equals(containedElement.getType())){
                         List list = (List)ReflectionUtil.invoqueMethdod(modelParent, "get" + Util.firstUpperCase(containedElement.getPropertyName()));
                         list.remove(modelChild);
                         
                         addDeletedElementId(modelId);
                         
                    }
                     
                }else{
                    
                    //ver si es una relacion dentro de un diagrama panel
                    DiagramContainedRelation diagramContainedRelation = getDiagramContainedRelation(modelParent.getClass().getName(),modelChild.getClass().getSimpleName());
                    
                    if(diagramContainedRelation!=null){
                        
                        //eliminando del panel 
                        //NOTA: TODO: Aqui quizas la conf. deberia decir si es un listado o  un atribute
                        List list = (List)ReflectionUtil.invoqueMethdod(modelParent, "get" + Util.firstUpperCase(diagramContainedRelation.getClassName()));
                        list.remove(modelChild);
                        
                        addDeletedElementId(modelId);
  
                    }
                    
                }
                //si esuna relacion se procesa en otro lugar
//                else{
//                
//                    //si es una relacion
//                     DataModelContainedRelations dataModelContainedRelations = DataModelContainedInformationHandler.
//                                                                        getInstance().getDataModelContainedRelations(modelChild.getClass().getSimpleName());
//                    if(dataModelContainedRelations!=null){
//                        List list = (List)ReflectionUtil.invoqueMethdod(gacelaModel, "get" + dataModelContainedRelations.getClassName());
//                        if(list!=null){
//                            list.add(modelChild);
//                        }
//
//                     }
//                }
            }
        }
    }
    
    
    
    /**
     * para una configuracion de objeto busca la configuracion de uno de sus contenidos
     * o propiedades
     * @param modelClassName
     * @param propertyClassName
     * @return 
     */
    public ContainedElement getContainedElement(String modelClassName, String propertyClassName) {
        
        ContainedElement containedElement = null;
        DataModelContainedElement dataModelContaindElement = mapDataModelContaindElement.get(modelClassName);
        
        if(dataModelContaindElement != null){
            for (int i = 0; i < dataModelContaindElement.getContainedElement().size(); i++) {
                ContainedElement containedElement1 = dataModelContaindElement.getContainedElement().get(i);
                if(containedElement1.getClassName().equals(propertyClassName)){
                    containedElement = containedElement1;
                    break;
                }
            }
        }
        
        
        return containedElement;
    }
    
    

    /**
     * inserta un objeto del modelo de su padre dado los identificadores
     * Ambos objetos ya estan en los mapas
     * Util:undoredo del move del arbol
     * @param modelParentId
     * @param modelId 
     */
    @Override
    public void insertInParent(String modelParentId, String modelId) {
        Object modelChild  = mapModelObject.get(modelId);
        
        if(modelChild!=null){ 
            try {
              
                insertInParent(modelParentId, modelChild);
            
            } catch ( Exception ex) {
                Logger.getLogger(ModelInfoHandler.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
    }
    
    
  /**
     * inserta un objeto del modelo de su padre dado los identificadores.
     * El objeto modelChild NO esta en los mapas, porque se asume
     * que se guarda cuando se llama al loadConfiguration
     * Inserta objetos del modelo,diagrams y dentro de los diagramas sus objetos y relaciones
     * NO INSERTA RELACIONES DEL MODELO
     * Util:en el meotodo de processTreeNodeClone que luego llama a loadConfiguration
     * para processar modelChild en los mapas de configuracion.
     * @param modelParentId
     * @param modelChild 
     * @throws com.gacelaenvironment.model.contained.xml.ConifigurationNotFoundException 
     */
    @Override
    public void insertInParent(String modelParentId, Object modelChild) throws Exception {
        Object modelParent; 
        
        if(modelChild!=null){
             
            
            String id = (String)ReflectionUtil.invoqueMethdod(modelChild, "getId");
             
            if(!StringUtils.isEmpty(modelParentId) && !"GacelaModel".equals(modelParentId)){
                modelParent  = mapModelObject.get(modelParentId);
            }else{
                modelParent = gacelaModel;
            }
            
            //buscar la configuracion del padre
            if(modelParent!=null){
                
                ContainedElement containedElement = getContainedElement(modelParent.getClass().getName(),modelChild.getClass().getSimpleName());
                
                if(containedElement!=null){
                    
                     if("list".equals(containedElement.getType())){
                         List list = (List)ReflectionUtil.invoqueMethdod(modelParent, "get" + Util.firstUpperCase(containedElement.getPropertyName()));
                         list.add(modelChild);
                          
                         removeDeletedElementId(id);
                         
                         //si tiene parentId se le pone 
                         ReflectionUtil.setValue(modelChild, "setParentId", modelParentId);
                     }
                     
                }else{
                    
                    //ver si es una relacion dentro de un diagrama panel
                    DiagramContainedRelation diagramContainedRelation = getDiagramContainedRelation(modelParent.getClass().getName(),modelChild.getClass().getSimpleName());
                    
                    if(diagramContainedRelation != null){
                        
                        //insertando en el panel 
                        //NOTA: TODO: Aqui quizas la conf. deberia decir si es un listado o  un atribute
                        List list = (List)ReflectionUtil.invoqueMethdod(modelParent, "get" + Util.firstUpperCase(diagramContainedRelation.getClassName()));
                        list.add(modelChild);

                        removeDeletedElementId(id);
                        
                        //si tiene parentId se le pone 
                        ReflectionUtil.setValue(modelChild, "setParentId", modelParentId);
                        
                        
                    }else{
                        throw new Exception(modelParent.getClass().getName() + "-> " +  modelChild.getClass().getSimpleName());
                    }
                    
                }
                
            }
            
        }
    }    
    
     public DiagramContainedRelation getDiagramContainedRelation(String parentClassName, String childClassName) {
        
        DiagramContainedRelation diagramContainedRelation = null;
        
        if(StringUtils.isNotEmpty(childClassName) && StringUtils.isNotEmpty(childClassName)){
            DataModelContainedElement dataModelContainedElement = mapDataModelContaindElement.get(parentClassName);
            if(dataModelContainedElement!=null && dataModelContainedElement.getDiagramContainedRelation()!=null){

                for (int i = 0; i < dataModelContainedElement.getDiagramContainedRelation().size(); i++) {
                    DiagramContainedRelation diagramContainedRelation1 = dataModelContainedElement.getDiagramContainedRelation().get(i);
                    if(childClassName.equals(diagramContainedRelation1.getClassName())){
                        diagramContainedRelation = diagramContainedRelation1;
                    }
                }

            }
        }
        
       return diagramContainedRelation;
    }    
    
    /**
     * Proceso de eliminacion total de un elemento
     * NO DEVUELVE INFORMACIN CONFIGURFACION EN EL CASO DE QUE EL PARAMETRO
     * returnConfInfo =FALSE. Este metodo se puede llamar desde removeObjectConfigurationInfo
     * que se usa en el UNDOREDO y es para volver a borrar en el modelo lo que
     * pero ya se tiene la configuracion previamene
     * 1- Se elimina al objeto del modelo y a todas sus dependencias en el modelo
     *    Posibles dependencias
     *      Para un objeto
     *          -Relaciones en el modelo
     *          -Representacion en Diagramas
     *          -Relaciones a las que pertenece en diagramas
     *      Para una relacion
     *          -Su posicion en la lista de relaciones en el modelo
     *          -Su represenacion como relacion en diferentes Diagramas
     * 
     * 2-Se eliminan sus configuraciones, menos en mapModelObject
     * 
     * 
     * @param modelParentId
     * @param modelId 
     * @return  
     */
    @Override
    public ObjectConfigInfo removeModelObject(String modelParentId, String modelId ) {
        return removeModelObject(modelParentId, modelId, true, new ArrayList<>());
    }    
    
    
    /**
     * 
     * @param modelParentId
     * @param modelId
     * @param returnConfInfo
     * @param listRemoved
     * @return 
     */
    protected ObjectConfigInfo removeModelObject(String modelParentId, 
                                                    String modelId, boolean returnConfInfo,
                                                      List<String> listRemoved) {

        ObjectConfigInfo objectConfigInfo = null;
        List<String> listDbRelationsToRemove; //para actualiar los campos de la tabla hija
        
        if(!isAllReadyRemoved(modelId)){
             
            Object modelObject = mapModelObject.get(modelId);
            
            if(modelObject != null){

                //1-borrarlo de su padre en el modelo
                removeFromParent(modelParentId, modelId);

                listRemoved.add(modelId);

                if(returnConfInfo){
                    objectConfigInfo = new ObjectConfigInfo(modelParentId, modelId,ObjectConfigInfo.C_ACTION_REMOVE);
                      
                    if(modelObject instanceof DbTable){
                         
                        List<String> listRelationsAux = getAllRelationIdsByType(modelId, DbRelation.class.getSimpleName());
                        if(listRelationsAux != null){
                            listDbRelationsToRemove = new ArrayList<>();
                            for (int i = 0; i < listRelationsAux.size(); i++) {
                                String dbRelationId = listRelationsAux.get(i);
                                DbRelation modelObjectDbRelation = (DbRelation)mapModelObject.get(dbRelationId);
                                if(modelObjectDbRelation.getParentTableId().equals(modelId)){
                                    listDbRelationsToRemove.add(modelObjectDbRelation.getId());
                                }
                            }
                        }
                        
                        
                    }else if(modelObject instanceof DbRelation){
                        
                        listDbRelationsToRemove = new ArrayList<>();
                        listDbRelationsToRemove.add(modelId);
                        
                    }  
                    
                }
                
                //1.1-borrarlo de su representacion en diagramas
                _removeModelObject_All_DiagramReferences(objectConfigInfo, modelId,listRemoved);
            
                         
                DataModelContainedElement dataModelContaindElement = mapDataModelContaindElement.get(modelObject.getClass().getName());
                if(dataModelContaindElement != null){  

                    if(returnConfInfo && dataModelContaindElement.isIsDiagram()){

                        Boolean isOpened = (Boolean)ReflectionUtil.invoqueMethdod(modelObject, "isOpened");
                        objectConfigInfo.setOpenedDiagram(isOpened);

                    }else if(returnConfInfo && dataModelContaindElement.isIsDiagramElement() ){

                        //se usa cdo desde un panel se borra solamente el elemento del diagrama
                        //y se hace necesario quitar la referencia a este elemento de diagrama
                        String modelPropertyIdName = dataModelContaindElement.getModelId();
                        String modelPropertyIdValue = (String) ReflectionUtil.invoqueMethdod(modelObject, "get" + Util.firstUpperCase(modelPropertyIdName));
                        objectConfigInfo.addObjectReferencesDiagram(modelPropertyIdValue,modelParentId, modelId);


                        //Eliminar la referencia en diagrama y guardarla en el objectconf
                        if(mapModelObjectReferencesDiagram.containsKey(modelPropertyIdValue)){
                            Map<String,List<String>> auxMapDiagramRef = mapModelObjectReferencesDiagram.get(modelPropertyIdValue);
                            if(auxMapDiagramRef!=null && auxMapDiagramRef.containsKey(modelParentId) &&
                                    auxMapDiagramRef.get(modelParentId).contains(modelId)){

                                auxMapDiagramRef.get(modelParentId).remove(modelId);

                                //guardar la inf. de conf de referencia en diagramas
                                //if(objectConfigInfo!=null){
                                //    objectConfigInfo.addObjectReferencesDiagram(modelPropertyIdValue,modelParentId,modelId);
                                //}
                            }

                        }



                    }

                    //GacelaMutableTreeNode parentTreeNode = null;
                   // GacelaMutableTreeNode childTreeNode  = null;

                    //2-ELIMINAR CONFIGURACIONES DE REFERENCIAS PROPIAS Y OTROS HACIA EL OBJETO
                    //objeto de configuracion mapModelObjectPropertyReferences
                    //2.1-Eliminar en otros objetos las referencias al actual.
                    //    Se quita esta configuracion del mapa, y se devuelve
                    //2.2-Eliminar las conf. de referencias que involucran a propiedades del objeto actual con otro
                    //    Se quita esta configuracio del mapa
                    //La informacion a devolver es la de otros objetos al actual
                    //por que las referncias propias se vuelven a insertr en el load

                    //2.1
                    Map<String,List<ReferencedInformation>> mapReferences = mapModelObjectPropertyReferences.get(modelId);
                    if(mapReferences!=null){
                       // se busca por cada objecto la informacion de donde tiene
                       //la refencia a este
                       for (Iterator<String> it = mapReferences.keySet().iterator(); it.hasNext();) {
                           String refObjectId = it.next();
                           List<ReferencedInformation> listRefInfo = mapReferences.get(refObjectId);
                           Object auxModelObject = mapModelObject.get(refObjectId);
                            if(auxModelObject!=null && listRefInfo!=null){ 
                                for (int i = 0; i < listRefInfo.size(); i++) {
                                    ReferencedInformation referencedInformation = listRefInfo.get(i);
                                    //pone a null la informacion de referencia, o la borra de un listado
                                    //en otros objetos al actual
                                    _setReferencesIdentifier(modelId, null, auxModelObject, referencedInformation);
                                }

                            }
                       }

                       //eliminar la iformacion de configuracion
                       mapModelObjectPropertyReferences.remove(modelId);
                       //guarda la inf de referencias de otros objetos al actual
                       if(objectConfigInfo!=null){
                            objectConfigInfo.addObjectPropertyReferences(mapReferences);
                       }
                    }

                    //2.2 Si tiene referencia incluida quitarla de los mapas
                    _remove_All_Own_object_properties_references(modelObject,modelId,dataModelContaindElement);

                    //3-ELIMINACION DEL OBJETO DEL ARBOL
                    //TODOS TIENEN UN PADRE, SI EL PADRE ES NULL ES EL OBJETO 
                    //GacelaModel
                    //SI ES UNA RELACION SE ELIMINA es en otro paso mas abajo
                    //Si existen en mapTreeNode el padre y el hijo 
                    if(!dataModelContaindElement.isIsRelation()){ 
                        
    //                    String parentClassName = null;
    //                    if(StringUtils.isEmpty(modelParentId)){
    //                        parentClassName =  "GacelaModel" ;
    //                    }else{
    //                        Object modelObjectParent = mapModelObject.get(modelParentId);
    //                        if(modelObjectParent!=null){
    //                            parentClassName = modelObjectParent.getClass().getSimpleName();
    //                        }
    //                    }

                        //if(StringUtils.isNotEmpty(parentClassName) ){
                        //    parentTreeNode = getRealTreeNodeParentToChild(modelParentId, 
                        //                 parentClassName, modelObject.getClass().getSimpleName());

                        _remove_All_FromReferencesTreeNode(objectConfigInfo, modelId); 


                        //}

                        //4-ELIMINANDO LAS RELACIONES
                        //tomando la informacion de mapModelObjectRelationReferences
                        //4.1-Elimina todas las relaciones asociadas en el modelo
                        //4.2-Elimina todas las relaciones en los diagramas
                        //4.3-Si es una relacion se elimina del modelo
                        //4.4-Si es una relacion se elimina en todos los diagramas

                        _removeModelObject_All_Relations(modelId, objectConfigInfo,listRemoved);

                    }



                    //4.3-4.4 Procesando si fuese una relacion
                    if(dataModelContaindElement.isIsRelation()){
                        _removeModelObject_Relations(null,modelId,modelObject.getClass().getSimpleName(),objectConfigInfo,listRemoved); 
                        
                        if(modelObject instanceof DbRelation ){
                            _update_Fk_Field_From_Child_Table((DbRelation)modelObject,false);
                        } 
                    }


                    //ITERANDO POR LOD HIJOS 
                    for (int i = 0; i < dataModelContaindElement.getContainedElement().size(); i++) {
                        ContainedElement containedElement = dataModelContaindElement.getContainedElement().get(i);
                        if("list".equals(containedElement.getType())){ 
                            List list  = (List)ReflectionUtil.invoqueMethdod(modelObject, "get" + containedElement.getClassName());
                            //hijos
                            //Se duplica la lista para que en los llamados recursivos
                            //no se pierda el objeto real por una eliminacion
                            if(list!=null && !list.isEmpty()){
                                List listAux = new ArrayList(list);
                                for (int j = 0; j < listAux.size(); j++){ 
                                    Object modelChild = listAux.get(j);
                                    String modelChildId = (String)ReflectionUtil.invoqueMethdod(modelChild,"getId");
                                    if(!listRemoved.contains(modelChildId)){
                                        listRemoved.add(modelChildId);
                                        ObjectConfigInfo objectConfigInfoChild = removeModelObject(modelId, modelChildId,returnConfInfo,listRemoved );
                                        if(objectConfigInfo!=null && objectConfigInfoChild!=null){
                                            objectConfigInfo.addObjectConfigInfoChild(objectConfigInfoChild);
                                        }
                                    }
                                }
                                listAux.clear(); 
                            }
                        } 
                    }

                }else{

                    //buscarlo como elemento RELACION de diagrama, eliminado siendo un shape en un panel
                    Object modelParentObject = mapModelObject.get(modelParentId);
                    if(modelParentObject!=null){
                        DiagramContainedRelation diagramContainedRelation = getDiagramContainedRelation(modelParentObject.getClass().getName(), 
                                    modelObject.getClass().getSimpleName());

                        if(diagramContainedRelation != null){
                            //necesita la informacion del modelo para borrar la configuracion
                            String diagramModelElementId = (String)ReflectionUtil.invoqueMethdod(modelObject, "get" + Util.firstUpperCase(diagramContainedRelation.getModelId()));

                            //Eliminar la referencia en diagrama y guardarla en el objectconf
                            if(mapModelObjectReferencesDiagram.containsKey(diagramModelElementId)){
                                Map<String,List<String>> auxMapDiagramRef = mapModelObjectReferencesDiagram.get(diagramModelElementId);
                                if(auxMapDiagramRef!=null && auxMapDiagramRef.containsKey(modelParentId) &&
                                        auxMapDiagramRef.get(modelParentId).contains(modelId)){

                                    auxMapDiagramRef.get(modelParentId).remove(modelId);

                                    //guardar la inf. de conf de referencia en diagramas
                                    if(objectConfigInfo!=null){
                                        objectConfigInfo.addObjectReferencesDiagram(diagramModelElementId,modelParentId,modelId);
                                    }
                                }

                            }

                        }
                    }

                }

                //DEJARLO AQUI EN EL FINAL SIN CONDICIONES 
                //se procesa si es un objeto de diagrama que contiene otros diagramas
                //por ejemplo, PackageDiagram, ObjectDiagram tienen el metodo getDiagramChildIds()
                //los elementos dentro de este diagrama deben eliminarse
                if(objectConfigInfo!=null){
                    List list  = (List)ReflectionUtil.invoqueMethdod(modelObject, "getDiagramChildIds");
                    if(list!=null){
                        for (int i = 0; i < list.size(); i++) {

                            String diagramId = (String) list.get(i);
                            if(!listRemoved.contains(diagramId)){
                                listRemoved.add(diagramId);
                                ObjectConfigInfo objectConfigInfoChild = removeModelObject(modelParentId, diagramId,returnConfInfo,listRemoved );
                                if(objectConfigInfoChild!=null){
                                    objectConfigInfo.addObjectConfigInfoChild(objectConfigInfoChild);
                                }
                            }

                        }
                    }
                }  
                
                //aqui se procesan las relaciones de base de datos para chequear
                //si tiene que eliminar campos de la tabla hija
//CHANGED:2016-04-28
//                if(objectConfigInfo!=null && listDbRelationsToRemove!=null){
//                    List<ObjectConfigInfo> listobjectConfigInfoDbRelChildFields = removeDbRelationChildField(listDbRelationsToRemove);
//                    if(listobjectConfigInfoDbRelChildFields!=null){
//                        for (int i = 0; i < listobjectConfigInfoDbRelChildFields.size(); i++) {
//                            ObjectConfigInfo objectConfigInfo1 = listobjectConfigInfoDbRelChildFields.get(i);
//                            objectConfigInfo.addObjectConfigInfoChild(objectConfigInfo1);
//                        }
//                    }
//                }

            }
        }
        
        return objectConfigInfo;
    }
    
    /**
     * 
     * @param dbRelation 
     */
    private void _update_Fk_Field_From_Child_Table(DbRelation dbRelation, boolean isFk){
    
        dbRelation.getChildPkFiledIds().stream().map((pkId) -> (DbField)mapModelObject.get(pkId)).forEachOrdered((dbField) -> {
            if(dbField!=null)
                dbField.setFk(isFk);
        });
    
    }
    
    /**
     * Eliminacion de campos en la tabla hijos que fueron creados
     * por la relacion
     * 
     * Los campos que SE puedan eliminar son
     *   -los que NO estaban en la tabla hija antes de la creacion de la relacion
     *   -Son llaves primarias que NO estaban antes y NO forman parte de ninguna relacion como padres
     * 
     * Los campos que NO se puedan eliminar  se les quita la condicion de FK
     * 
     * @param listDbRelation
     * @return 
     */ 
    protected List<ObjectConfigInfo> removeDbRelationChildField(List<String> listDbRelation){
        
        List<ObjectConfigInfo> listObjectConfigInfo = null;
        List<String> listFieldToRemove = new ArrayList<>();
        
        if(listDbRelation != null){
            for (int i = 0; i < listDbRelation.size(); i++) {
                
                listFieldToRemove.clear();
                
                String dbRelationId = listDbRelation.get(i);
                DbRelation dbRelation  = (DbRelation) mapModelObject.get(dbRelationId);
                //DbTable dbTableChild   = (DbTable)    mapModelObject.get(dbRelation.getChildTableId());
                DbTableVO dbTableChildVO    = new DbTableVO();
                
                boolean procesTableUpdate = false;
                for (int j = 0; j < dbTableChildVO.getDbField().size(); j++) {
                    DbFieldVO dbField = dbTableChildVO.getDbField().get(j);
                    if(dbRelation.getChildPkFiledIds().contains(dbField.getId())){
                    
                        //los campos a eliminar deben ser en principio fks
                        if( dbField.isFk()){
                            
                           if( dbField.isCreatedByRelation() && !isParentDbRelation(dbRelation.getChildTableId())){
                               listFieldToRemove.add(dbField.getId()); 
                           }else{
                               //solamente acutalizar el campo a no FK
                               dbField.setFk(false);
                               dbField.setUpdateAction();
                               procesTableUpdate = true;
                           }
                        }
                    
                    }
                }
                
                if(!listFieldToRemove.isEmpty()){
                    for (int j = 0; j < listFieldToRemove.size(); j++) {
                        String fieldId = listFieldToRemove.get(j);
                        ObjectConfigInfo objectConfigInfoChild =  removeModelObject(dbTableChildVO.getId(), fieldId);
                        if(objectConfigInfoChild != null){
                           if(listObjectConfigInfo == null){
                               listObjectConfigInfo = new ArrayList<>();
                           }
                           listObjectConfigInfo.add(objectConfigInfoChild);
                        }  
                    }
                }
                
                
                if(procesTableUpdate){
                    ObjectConfigInfo objectConfigInfoChild =  update(dbTableChildVO);
                    if(objectConfigInfoChild != null){
                        if(listObjectConfigInfo == null){
                            listObjectConfigInfo = new ArrayList<>();
                        }
                        listObjectConfigInfo.add(objectConfigInfoChild);
                }
            }
        }
        }  
        return listObjectConfigInfo;
    }
    
    
    /**
     * 
     * @param tableId
     * @return 
     */
    public boolean isParentDbRelation(String tableId){
        
        boolean parentRelation = false;
        Map<String, List<String>> mapRelations = mapModelObjectRelationReferences.get(tableId);
        if(mapRelations != null){
            List<String> listRelationsAux = mapRelations.get(DbRelation.class.getSimpleName());
            if(listRelationsAux != null){ 
                for (int i = 0; i < listRelationsAux.size(); i++) {
                    String dbRelationId = listRelationsAux.get(i);
                    DbRelation modelObjectDbRelation = (DbRelation)mapModelObject.get(dbRelationId);
                    if(modelObjectDbRelation.getParentTableId().equals(tableId)){
                        parentRelation = true;
                    }
                }
            }
        }
        
        return parentRelation;
    
    }
    
        
    /**
     * metodo auxiliar de removeModelObject
     * 
     * Puede ser que el objeto  a eliminar sea del modelo y su
     * repreetacion en diagramas permita tener hijos con DiagramChildsId.
     * Si sus hijos no estan fisicamente incluidos en el por ejemplo
     * un paquete que tiene lista de todo el mundo, entonces puede ser que
     * cuando se borre el modelObject, en su representacion de diagrama
     * tenga hijos y no se borren, por lo tanto si su representacion en diagrama
     * permite hijos
     * 
     * NUEVO: buscar el objeto del modelo que representa cada elemento de diagrama
     * y mandarlo a borrar, asi borra el objeto del modelo el mismo se encargara
     * de borrar sus referencias y relaciones.
     * 
     * ..... VIEJO:borrar los hijos en diagramas. Luego si ficiscamente
     * tambien los tiene, los hijos ya no tendra que borrar su representacion
     * en diagramas porque el padre ya los borro.
     * 
     * @param objectConfigInfo 
     * @param modelId 
     * @param listRemoved 
     */
    protected void _removeModelObject_All_DiagramReferences(ObjectConfigInfo objectConfigInfo, 
                                                            String modelId, List<String> listRemoved){
    
        if(mapModelObjectReferencesDiagram.containsKey(modelId)){
            Map<String,List<String>> auxMapDiagramRef = mapModelObjectReferencesDiagram.get(modelId);
            if(auxMapDiagramRef!=null){
                for (String diagramId : auxMapDiagramRef.keySet()) {
                    //buscar el diagrama
                    Object modelDiagram = mapModelObject.get(diagramId);
                    if(modelDiagram!=null){
                        //buscar los elementos del diagrama que estan referenciados en el
                        List<String> listDiagramElements = auxMapDiagramRef.get(diagramId);
                        if(listDiagramElements!=null){
                            for (int i = 0; i < listDiagramElements.size(); i++) {
                                String modelDiagramElementId = listDiagramElements.get(i);
                                Object modelDiagramElement = mapModelObject.get(modelDiagramElementId);
                                removeFromParent(diagramId, modelDiagramElementId);
                                
                                //si es de los que tiene hijos quitarlos desde aqui
                                //asegurarse que los hijos no han sido procesados
                                List list  = (List)ReflectionUtil.invoqueMethdod(modelDiagramElement, "getDiagramChildIds");
                                if(list!=null){
                                    for (int j = 0; j < list.size(); j++) {

                                        String diagramChildId = (String) list.get(j);//id del diagram contenido
                                        Object modelChildDiagramElement = mapModelObject.get(diagramChildId);//objeto de diagrma contenido
                                        
                                        //identificador del modelo
                                        String childModelId = (String)ReflectionUtil.invoqueMethdod(modelChildDiagramElement, "getModelId");
                                        if(!listRemoved.contains(childModelId)){
                                        
                                            //objeto del modelo
                                            Object modelElement = mapModelObject.get(childModelId);
                                        
                                            //id del padre del objeto del modelo
                                            String diamChildModelParentId = (String)ReflectionUtil.invoqueMethdod(modelElement, "getParentId");
                                            listRemoved.add(childModelId);
                                            ObjectConfigInfo objectConfigInfoChild = removeModelObject(diamChildModelParentId, childModelId,objectConfigInfo!=null,listRemoved );
                                            if(objectConfigInfo!=null && objectConfigInfoChild!=null){
                                                objectConfigInfo.addObjectConfigInfoChild(objectConfigInfoChild);
                                            }
                                        }
                                        
                                    }
                                }
                                
                                //PRODUCTO DE QUE LOS ENLACES DE NOTAS NO TIENEN REPRESENTACION FUERA DE UN DIAGRAMA
                                //se averigua si el elemento de diagrama forma parte de algun enlace dentro de este diagrama
                                //si es asi, se manda a borrar el enlace automaicamente
                                List listNoteLinkDiagram  = (List)ReflectionUtil.invoqueMethdod(modelDiagram, "getNoteLinkDiagram");
                                if(listNoteLinkDiagram!=null){
                                    for (int j = 0; j < listNoteLinkDiagram.size(); j++) {
                                        NoteLinkDiagram noteLinkDiagram = (NoteLinkDiagram) listNoteLinkDiagram.get(j);
                                        if(modelDiagramElementId!=null &&
                                                modelDiagramElementId.equals(noteLinkDiagram.getFinalDiagramId()) ||
                                                modelDiagramElementId.equals(noteLinkDiagram.getInitDiagramId())){
                                            
                                            ObjectConfigInfo objectConfigInfoChild = removeModelObject(diagramId, noteLinkDiagram.getId(),objectConfigInfo!=null,listRemoved );
                                            if(objectConfigInfo!=null && objectConfigInfoChild!=null){
                                                objectConfigInfo.addObjectConfigInfoChild(objectConfigInfoChild);
                                            }
                                            
                                        }
                                    }
                                }
                                
                            }
                        }
                    }
                }

                //eliminando del mapeo
                mapModelObjectReferencesDiagram.remove(modelId);
                //guardar la inf. de conf de referencia en diagramas
                if(objectConfigInfo!=null){
                    objectConfigInfo.addObjectReferencesDiagram(modelId,auxMapDiagramRef);
                }
            }

        }        
    
    }
    
    /**
     * Eliminando relaciones del modelobject
     * @param modelId
     * @param objectConfigInfo
     * @param listRemoved 
     */
    protected void _removeModelObject_All_Relations(String modelId, ObjectConfigInfo objectConfigInfo,
                            List<String>listRemoved){
     
        Map<String, List<String>> auxMapRelacionesPorTipo = mapModelObjectRelationReferences.get(modelId);
        if(auxMapRelacionesPorTipo!=null){ 
            for (String relationClassName : auxMapRelacionesPorTipo.keySet()) {
                //listado de identificadores de relaciones para un tipo de relacion
                //contenida para el objeto del modelo que se esta procesando
                List<String> listRelationsId = auxMapRelacionesPorTipo.get(relationClassName);
                if(listRelationsId!=null){ 
                    List<String> listRelationsIdCloned = new ArrayList(listRelationsId);
                    
                    //llamada para que la relacion se borre por si misma
                    //y se toma el objetccofig
                    for (int i = 0; i < listRelationsIdCloned.size(); i++) {
                        String relationId = listRelationsIdCloned.get(i);
                        ObjectConfigInfo objectConfigInfo1 = removeModelObject(null, relationId, objectConfigInfo!=null, listRemoved);
                        if(objectConfigInfo1!=null){
                            objectConfigInfo.addObjectConfigInfoChild(objectConfigInfo1);
                        }                        
                    }
                    //_removeModelObject_Relations(listRelationsId,null,relationClassName,objectConfigInfo,listRemoved); 
                }
            } //eliminando el mapa ';.de relaciones
            //mapModelObjectRelationReferences.remove(modelId);
            //adicionandolo al listado de elimiandos 
            //if(objectConfigInfo!=null){
            //    objectConfigInfo.addRelationReferences(auxMapRelacionesPorTipo);
            //}
        }    
     
    
    
    }
    
    /**
     * para el caso que sea una relacion elimina
     * la relacion DEL MODELO incluyendo diagramas y del arbol tantas
     * veces como aparezca. De momento son dos lugares
     * que tiene que ver con los involucrados en la relacion
     *  metodo auxiliar de removeModelObject
     * @param listRelationsId
     * @param oneRelationId
     * @param relationClassName
     * @param objectConfigInfo
     * @param listRemoved 
     */
    protected void _removeModelObject_Relations(List<String> listRelationsId, String oneRelationId, 
                                                    String relationClassName, ObjectConfigInfo objectConfigInfo,
                                                    List<String> listRemoved){
    
        List listAuxEliminar = new ArrayList();
        //buscando el listado de relaciones en GacelaModel
        List list = (List)ReflectionUtil.invoqueMethdod(gacelaModel,"get" + Util.firstUpperCase(relationClassName));
       
        if(list!=null){

            for (int i = 0; i < list.size(); i++) {
                
                Object relationModelObject = list.get(i);
                String relationId = (String)ReflectionUtil.invoqueMethdod(relationModelObject,"getId");
                if( (listRelationsId!=null && listRelationsId.contains(relationId)) ||
                        relationId.equals(oneRelationId)){

                    listAuxEliminar.add(relationModelObject);

                    //borrando relaciones del arbol
                    _remove_All_FromReferencesTreeNode(objectConfigInfo, relationId);
                     
                    //borrando las relaciones de los diagramas
                    //if(objectConfigInfo!=null){
                    _removeModelObject_All_DiagramReferences(objectConfigInfo, relationId,listRemoved);
                    //}
                    
                   //para una relacion elimina del mapeo las dos partes de la relacion
                   _removeModelObject_Map_Relation_Part(objectConfigInfo, relationId);    
                    
                    //es por un solo id y ya lo encontro
                    if(listRelationsId==null || listRelationsId.isEmpty()){break;}
  
                }
                
            }
            
            //borrando de GacelaModel las relaciones
            list.removeAll(listAuxEliminar);
            
        }        
        
    
    }
    
    /**
     * Elimina las configuraciones de referncia hacia una relacion
     * de las dos partes de objetos del modelo que la componen
     * @param objectConfigInfo
     * @param relationId 
     */
    protected void _removeModelObject_Map_Relation_Part(ObjectConfigInfo objectConfigInfo,
                                                                String relationId){
        Object modelRelation = mapModelObject.get(relationId);
        String simpleClassName = modelRelation.getClass().getSimpleName();
         
        DataModelContainedRelations DataModelContainedRelations = getDataModelContainedRelation(simpleClassName);
        
        RelationInfoBean relationInfoBean = _getRelationIdentifiers(modelRelation,DataModelContainedRelations);
         
        _removeModelObject_Map_Relation_Part_Aux(relationId, relationInfoBean.clientId, simpleClassName );
        _removeModelObject_Map_Relation_Part_Aux(relationId, relationInfoBean.supplierId, simpleClassName );
        
        if(objectConfigInfo!=null){
            PartRelationReferences partRelationReferences = new PartRelationReferences(relationId, simpleClassName, relationInfoBean.clientId, relationInfoBean.supplierId); 
            objectConfigInfo.setPartRelationReferences(partRelationReferences);
        }
    }  
    
     public DataModelContainedRelations getDataModelContainedRelation(String relationClassName) {
        DataModelContainedRelations dataModelContainedRelations = null;
        
        if(dataModelContaindInformation!=null && dataModelContaindInformation.getDataModelContainedRelations()!=null){
        
            for (int i = 0; i < dataModelContaindInformation.getDataModelContainedRelations().size(); i++) {
                DataModelContainedRelations dataModelContaindRelations1 = dataModelContaindInformation.getDataModelContainedRelations().get(i);
                if(dataModelContaindRelations1.getClassName().equals(relationClassName)){
                    dataModelContainedRelations = dataModelContaindRelations1;
                    break;
                }
            }
        }
        
        return dataModelContainedRelations;
    }  
    
    /**
     * auxiliar de _removeModelObject_Map_Relation_Part_
     * @param relationId
     * @param modelObjectPartId
     * @param simpleClassName 
     */
    protected void _removeModelObject_Map_Relation_Part_Aux(String relationId, String modelObjectPartId, 
                                                            String simpleClassName ){
     
        Map<String, List<String>> mapRelationType = mapModelObjectRelationReferences.get(modelObjectPartId);
        if(mapRelationType != null){
            
            List<String> listRelations = mapRelationType.get(simpleClassName);
            
            if(listRelations!=null){
                for (int i = 0; i < listRelations.size(); i++) {
                    String auxRelationId = listRelations.get(i);
                    if(relationId.equals(auxRelationId)){

                        listRelations.remove(auxRelationId);
                        break;
                        
                    }
                }
            }            
            
        }    
    
    
    }
    
//    @Override
//    public List<ObjectConfigInfo> loadObjectConfigurationInfo(String modelParentId, String modelId) {
//    
//        List<ObjectConfigInfo> listRemoveInfo = new ArrayList<ObjectConfigInfo>();
//        loadObjectConfigurationInfo(modelParentId, modelId, listRemoveInfo, true);
//        return listRemoveInfo;
//    
//    }
//    
    
    
    /**
     * -carga la informacion de configuracion de un objeto.
     * -carga la informacion de relaciones, referencias y diagramas de sus hijos
     * Util: Cuando se copia y se pega un elemento en el nodo
     * @param modelParentId
     * @param modelId
     * @param listRemoveInfo
     * @param includeTreeNode la primeva vez es true, luego es falso porque
     * si se llama recursivo son elmentos dentro del nodo principal y no necesita
     * procesamiento de arbol
     */
//    protected void loadObjectConfigurationInfo(String modelParentId, String modelId, 
//                                        List<ObjectConfigInfo> listRemoveInfo,boolean includeTreeNode) {     
//    
//        ObjectConfigInfo objectConfigInfo = null;
//        
//        Object modelObject = mapModelObject.get(modelId);
//        if(modelObject!=null){
//            
//            DataModelContainedElement dataModelContaindElement = dataModelContainedInformationHandler.getDataModelContainedElement(modelObject.getClass().getSimpleName());
//            if(dataModelContaindElement!=null){
//                objectConfigInfo = new ObjectConfigInfo();
//                if(includeTreeNode){
//                    //1-Eliminando del padre en el arbol
//                    GacelaMutableTreeNode modelTreeNode = mapTreeNode.get(modelId);
//                    GacelaMutableTreeNode modelParentTreeNode = (GacelaMutableTreeNode)modelTreeNode.getParent();
//
//                    //Informacion de salida sobre el nodo eliminado
//                    TreeNodeReferences treeNodeReferences = new TreeNodeReferences();
//                    treeNodeReferences.childTreeNode = modelTreeNode;
//                    treeNodeReferences.parentTreeNode = modelParentTreeNode;
//                    objectConfigInfo.addTreeNodeReferences(treeNodeReferences);
//                }
//                  
//                //relaciones referencia
//                TreeNodeRelationReferences treeNodeRelationReferences = null;
//                //si fuese una relacion no tiene otras relaciones asociadas
//                if(!dataModelContaindElement.isIsRelation()){
//                    //2-Eliminando sus relaciones del modelo y del arbol
//                    if(mapModelObjectRelationReferences.containsKey(modelId)){
//
//                        Map<String, List<String>> auxMapRelacionesPorTipo = mapModelObjectRelationReferences.get(modelId); 
//                        for (Iterator<String> it = auxMapRelacionesPorTipo.keySet().iterator(); it.hasNext();) {
//                            String relationClassName = it.next();
//                            //listado de identificadores de relaciones para un tipo de relacion
//                            List<String> listRelationsId = auxMapRelacionesPorTipo.get(relationClassName);
//                            if(listRelationsId!=null){
//                                //buscando el listado de relaciones en GacelaModel
//                                List list = (List)ReflectionUtil.invoqueMethdod(getGacelaModel(),"get" + Util.firstUpperCase(relationClassName));
//                                if(list!=null){
// 
//                                    for (int i = 0; i < list.size(); i++) {
//                                        Object relationModelObject = list.get(i);
//                                        String relationId = (String)ReflectionUtil.invoqueMethdod(relationModelObject,"getId");
//                                        if(listRelationsId.contains(relationId)){
// 
//                                            treeNodeRelationReferences = mapRelationReferencesTreeNode.get(relationId);
//                                            if(treeNodeRelationReferences!=null){
//                                                //adicionandolo al listado de eliminados
//                                                objectConfigInfo.addRelationReferncesTreeNode(relationId, treeNodeRelationReferences);
//                                            }
//
//                                        }
//                                    } 
//                                } 
//                            }
//                        }
// 
//
//                        //adicionandolo al listado de elimiandos
//                        objectConfigInfo.addRelationReferences(modelId, auxMapRelacionesPorTipo);
//                    }
//                     
//                    //referencias
//                    Map<String,List<ReferencedInformation>> auxMapReferencias = mapModelObjectPropertyReferences.get(modelId);
//                    if(auxMapReferencias!=null){ 
//
//                        //adicionandolo a la lista de eliminados
//                        objectConfigInfo.addObjectPropertyReferences(modelId, auxMapReferencias);  
//                    } 
//                    
//                }else{
//                    
//                    //es una relacion, elimina las relaciones en el arbol y
//                    // en el modelo 
//                    //buscando el listado de relaciones en GacelaModel
//                    List list = (List)ReflectionUtil.invoqueMethdod(getGacelaModel(),"get" + Util.firstUpperCase(modelObject.getClass().getSimpleName()));
//                    if(list!=null){
//
//                        for (int i = 0; i < list.size(); i++) {
//                            Object relationModelObject = list.get(i);
//                            String relationId = (String)ReflectionUtil.invoqueMethdod(relationModelObject,"getId");
//                            if(StringUtils.isNotEmpty(relationId) && modelId.equals(relationId)){
//
//                                //borrando relaciones del arbol
//                                treeNodeRelationReferences = mapRelationReferencesTreeNode.get(relationId);
//                                if(treeNodeRelationReferences!=null){
//                                    
//                                    //adicionandolo al listado de eliminados
//                                    objectConfigInfo.addRelationReferncesTreeNode(relationId, treeNodeRelationReferences);
//                                    break; 
//                                }
//                                  
//                            }
//                        } 
//                    }                    
//                       
//                }
//                
//                //obteniendo info de los diagramas
//                //AQUI NO se da tratamiento a los diagramas abiertos
//                if(mapModelObjectReferencesDiagram.containsKey(modelId)){
//                    Map<String,List<String>> auxMapDiagramRef = mapModelObjectReferencesDiagram.get(modelId);
//                    if(auxMapDiagramRef!=null){
//                        //guardandolo en 
//                        objectConfigInfo.addObjectReferencesDiagram(modelId, auxMapDiagramRef);
//                    }
//                }
//                
//                //iterando por los hijos, sin que tome en cuenta el nodo del arbol
//                //porque el padre ya fue eliminado
//                listRemoveInfo.add(objectConfigInfo);
//                 
//                for (int i = 0; i < dataModelContaindElement.getContainedElement().size(); i++) {
//                    ContainedElement containedElement = dataModelContaindElement.getContainedElement().get(i);
//                    if("list".equals(containedElement.getType())){ 
//                        List list  = (List)ReflectionUtil.invoqueMethdod(modelObject, "get" + containedElement.getClassName());
//                        //hijos
//                        if(list!=null && !list.isEmpty()){
//                            for (int j = 0; j < list.size(); j++){ 
//                                Object modelChild = list.get(j);
//                                String modelChildId = (String)ReflectionUtil.invoqueMethdod(modelChild,"getId");
//                                loadObjectConfigurationInfo(modelId, modelChildId, listRemoveInfo, false);
//                            }
//                        }
//                    }
//                }
//            }
//        }
//                 
//    
//    }    
    
    
    /**
     * Vuelve  a poner la informacion de configuracion de un objeto en
     * el modelo y actualiza el arbol
     * SE USA EN EL UNDOREDO DE ELIMINACION
     * NOTA:Aqui no se trabaja directamente con los diagramas abiertos
     * @param objectConfigInfo 
     */
    @Override
    public void saveObjectConfigurationInfo(ObjectConfigInfo objectConfigInfo ){
        
        if(objectConfigInfo!=null){ 
            
            Object modelObject = mapModelObject.get(objectConfigInfo.getModelId());
            
            DataModelContainedRelations dataModelContainedRelations = getDataModelContainedRelations(modelObject.getClass().getSimpleName());
            //si NO es una relacion
            if(dataModelContainedRelations==null){            
            
                //1-insertando en su padre
                insertInParent(objectConfigInfo.getParentId(), objectConfigInfo.getModelId());
            
            }else{
                
                List list = (List)ReflectionUtil.invoqueMethdod(gacelaModel, "get" + dataModelContainedRelations.getClassName());
                if(list!=null){
                    list.add(modelObject);
                }
                
                
                //insertando en las configuraciones sus otras partes
                PartRelationReferences partRelationReferences = objectConfigInfo.getPartRelationReferences();
                if(partRelationReferences != null){
                    
                    _insertModelObject_Map_Relation_Part_Aux(partRelationReferences.getRelationId(),
                                    partRelationReferences.getModelPartClientId(), partRelationReferences.getRelationClassName());
                    
                    
                    _insertModelObject_Map_Relation_Part_Aux(partRelationReferences.getRelationId(),
                                    partRelationReferences.getModelPartSupplier(), partRelationReferences.getRelationClassName());

                } 
                
                if(modelObject instanceof DbRelation ){
                     _update_Fk_Field_From_Child_Table((DbRelation)modelObject,true);
                }
                
            }
            
            //si es una relacion de diagrama el tratamiento es diferente,
            //ya fue insertado dentro del diagrama, ahora solo hace falta poner la referencia
            //de un objeto de modelo de tipo relacion a esta relacion dentro del diagrama
            boolean isDiagramRelationOrElement = false;
            Object modelParentObject = mapModelObject.get(objectConfigInfo.getParentId());
            if(modelParentObject!=null){
                DiagramContainedRelation diagramContainedRelation = getDiagramContainedRelation(modelParentObject.getClass().getName(), 
                            modelObject.getClass().getSimpleName());

                if(diagramContainedRelation != null){
                    
                    isDiagramRelationOrElement = true;
                    _save_diagram_configuration_references(objectConfigInfo);
                      
                }
            }
            
            if(!isDiagramRelationOrElement){
                
                //verificar que sea un elemento de diagrama 
                //salvar la informacion de referencia solamente
                DataModelContainedElement dataModelContaindElement = mapDataModelContaindElement.get(modelObject.getClass().getName());
                if(dataModelContaindElement != null){ 
                    if(dataModelContaindElement.isIsDiagramElement()){
                        isDiagramRelationOrElement = true;
                        _save_diagram_configuration_references(objectConfigInfo);
                        
                    
                    }
                }
            }       
            
            if(!isDiagramRelationOrElement){   
                //2-re insertando su representacion en diagrmas
                //como no es un relacion a todas sus referencias en diagramas debe
                //volverlas a inserta en el diagrama, y luego guardar el map completo
                //en las configuraciones
                _saveObjectConfigurationInfo_DiagramReferences(objectConfigInfo, objectConfigInfo.getModelId());
            
            
                //3-INSERTANDO CONFIGURACIONES DE REFERENCIAS PROPIAS Y OTRAS HACIA EL OBJETO
                //3.1- SE INSERTA en otros objetos las referencias al actual.
                //3.2-RE INSERTAR las conf. de referencias que involucran a propiedades del objeto actual con otro
                //    como si fuera a cargar en el load
            
                //3.1 
                Map<String,List<ReferencedInformation>> mapReferences = objectConfigInfo.getMapReferences().get(objectConfigInfo.getModelId());
                if(mapReferences!=null){
                   // se busca por cada objecto la informacion de donde tiene
                   //la refencia a este
                   for (Iterator<String> it = mapReferences.keySet().iterator(); it.hasNext();) {
                       String refObjectId = it.next();
                       List<ReferencedInformation> listRefInfo = mapReferences.get(refObjectId);
                       Object auxModelObject = mapModelObject.get(refObjectId);
                        if(auxModelObject!=null && listRefInfo!=null){ 
                             if(listRefInfo!=null){
                                 for (int i = 0; i < listRefInfo.size(); i++) {
                                     ReferencedInformation referencedInformation = listRefInfo.get(i);
                                     //vuelve a poner la informacion de referencia, o la borra de un listado
                                     _setReferencesIdentifier(null, objectConfigInfo.getModelId(), auxModelObject, referencedInformation);
                                 }
                             }
                         }
                   }

                   //eliminar la iformacion de configuracion
                   mapModelObjectPropertyReferences.put(objectConfigInfo.getModelId(),mapReferences); 
                }
            
                //3.2
            
                _add_Own_Properties_References(objectConfigInfo.getModelId(),modelObject,mapModelObjectPropertyReferences);
                        
                //3-RE INSERTARLO EN EL OBJETO DEL ARBOL
                //Si existen en mapTreeNode el padre y el hijo 
                _saveObjectConfigurationTreeNode(objectConfigInfo, objectConfigInfo.getModelId());
                
                     
                //4-RE INSERTANDO LAS RELACIONES
                //tomando la informacion de mapModelObjectRelationReferences
                //4.1-INSERTA todas las relaciones asociadas en el modelo
                //4.2-INSERTA todas las relaciones en los diagramas
                //4.3-Si es una relacion la inserta del modelo
                //4.4-Si es una relacion la inserta en todos los diagramas
            
                //4.1, 4.2
                Map<String, List<String>> auxMapRelacionesPorTipo = objectConfigInfo.getMapRelationReferences();
                if(auxMapRelacionesPorTipo!=null){ 
                    for (Iterator<String> it = auxMapRelacionesPorTipo.keySet().iterator(); it.hasNext();) {
                        String relationClassName = it.next();
                        //listado de identificadores de relaciones para un tipo de relacion
                        //contenida para el objeto del modelo que se esa procesando
                        List<String> listRelationsId = auxMapRelacionesPorTipo.get(relationClassName);
                        if(listRelationsId!=null){ 
                            _saveObjectConfigurationInfo_Relations(listRelationsId,null,relationClassName,objectConfigInfo); 
                        }
                    } 
                    //insertando al mapa de relaciones
                    mapModelObjectRelationReferences.put(objectConfigInfo.getModelId(),auxMapRelacionesPorTipo);  

                }

                
            }
            
            if(objectConfigInfo.getListObjectConfigInfoChild()!=null){

                for (int i = 0; i < objectConfigInfo.getListObjectConfigInfoChild().size(); i++) {
                    ObjectConfigInfo objectConfigInfo1 = objectConfigInfo.getListObjectConfigInfoChild().get(i);
                    saveObjectConfigurationInfo(objectConfigInfo1);
                }

            }            
             
         } 
    
    }
    
    /**
     * Se usa en el undoredo. Para voler a poner
     * en las configuraciones las partes de la realcion
     * @param relationId
     * @param modelObjectPartId
     * @param simpleClassName 
     */
    protected void _insertModelObject_Map_Relation_Part_Aux(String relationId, String modelObjectPartId, 
                                                            String simpleClassName ){
     
        Map<String, List<String>> mapRelationType = mapModelObjectRelationReferences.get(modelObjectPartId);
        if(mapRelationType == null){
            mapRelationType = new HashMap<>();
            mapModelObjectRelationReferences.put(modelObjectPartId,mapRelationType);
        }    
            
        List<String> listRelations = mapRelationType.get(simpleClassName);
            
        if(listRelations==null){
            listRelations = new ArrayList<>();
            mapRelationType.put(simpleClassName, listRelations);
        }    
        
        if(!listRelations.contains(relationId)){
            listRelations.add(relationId);
        }
 
    
    }
    
    
    /**
     * Se asume que es para un objeto de modelo no relacion ni, diagrama ni
     * relacion de diagrama ni elemento de diagrama.
     * busca todos los elementos de diagrama y se re-insertan, luego
     * se pone la configuracion que esta en un mapa
     * metodo auxiliar de saveObjectConfigurationInfo
     * @param objectConfigInfo 
     * @param modelId 
     */
    protected void _saveObjectConfigurationInfo_DiagramReferences(ObjectConfigInfo objectConfigInfo, String modelId){
    
        if(objectConfigInfo.getMapObjectReferencesDiagram()!=null){
            
            Map<String,List<String>> auxMapDiagramRef = objectConfigInfo.getMapObjectReferencesDiagram().get(modelId);
            if(auxMapDiagramRef!=null){
                for (Iterator<String> it = auxMapDiagramRef.keySet().iterator(); it.hasNext();){
                    String diagramId = it.next();
                    //buscar el diagrama
                    Object modelDiagram = mapModelObject.get(diagramId);
                    if(modelDiagram!=null){
                        //buscar los elementos del diagrama que estan referenciados en el
                        List<String> listDiagramElements = auxMapDiagramRef.get(diagramId);
                        if(listDiagramElements!=null){
                            for (int i = 0; i < listDiagramElements.size(); i++) {
                                String modelDiagramId = listDiagramElements.get(i);
                                insertInParent(diagramId, modelDiagramId);
                            }
                        }
                    }
                }

                //adicionando del mapeo
                mapModelObjectReferencesDiagram.put(modelId,auxMapDiagramRef); 
            }

        }        
    
    }
    
    
    /**
     * volviendo a poner las relaciones en el arbol
     *  metodo auxiliar de saveObjectConfigurationInfo
     * @param listRelationsId
     * @param oneRelationId
     * @param relationClassName
     * @param objectConfigInfo 
     */
    protected void _saveObjectConfigurationInfo_Relations(List<String> listRelationsId, String oneRelationId, 
                                    String relationClassName, ObjectConfigInfo objectConfigInfo){
     
        //buscando el listado de relaciones en GacelaModel
        List list = (List)ReflectionUtil.invoqueMethdod(gacelaModel,"get" + Util.firstUpperCase(relationClassName));
       
        GacelaMutableTreeNode parentTreeNode = null;
        GacelaMutableTreeNode childTreeNode = null;
        if(list!=null){
            
            if(listRelationsId!=null && !listRelationsId.isEmpty()){
                for (int i = 0; i < listRelationsId.size(); i++) {
                    String relationId = listRelationsId.get(i);
                    Object modelRelation = mapModelObject.get(relationId);
                    if(modelRelation!=null){
                        
                        list.add(modelRelation);
                        
                        if(modelRelation instanceof DbRelation ){
                            _update_Fk_Field_From_Child_Table((DbRelation)modelRelation,true);
                        }
                        _saveObjectConfigurationTreeNode(objectConfigInfo, relationId);
                                              
//                        List<String> listTreeNodeModelObjectReferences =  mapTreeNodeModelObjectReferences.get(relationId);
//                     
//                        if(listTreeNodeModelObjectReferences!=null && listTreeNodeModelObjectReferences.size()>0){
//
//                            GacelaMutableTreeNode treeNodeChildRelation = null;
//                            GacelaMutableTreeNode treeNodeParentRelation = null;
//
//                            for (int j = 0; j < listTreeNodeModelObjectReferences.size(); j++) {
//                                String treeNodeId = listTreeNodeModelObjectReferences.get(j);
//                                treeNodeChildRelation  = mapTreeNode.get(treeNodeId);
//                                if(treeNodeChildRelation!=null){
//                                    treeNodeParentRelation = (GacelaMutableTreeNode)mapTreeNode.get( treeNodeChildRelation.getTreeNodeParentId());
//                                }
//
//                                if(treeNodeChildRelation!=null && treeNodeParentRelation!= null){ 
//                                    treeNodeChildRelation.removeFromParent();
//                                    refreshTreeNodeStructure(treeNodeParentRelation);
//                                }  
//                            } 
//
//                        }                        
                        

                        //guarando las relaciones de los diagramas
                        _saveObjectConfigurationInfo_DiagramReferences(objectConfigInfo, relationId);                        
                        
                        
                    }
                } 
            }else if (StringUtils.isNotEmpty(oneRelationId)){
                Object modelRelation = mapModelObject.get(oneRelationId);
                if(modelRelation!=null){
                    list.add(modelRelation); 
                        
                        list.add(modelRelation); 

                        //guardando las relaciones de los diagramas
                        _saveObjectConfigurationInfo_DiagramReferences(objectConfigInfo, oneRelationId);                        
                          
                                     
                     
                }
            }
 
        }        
        
    
    }    
    
    /**
     * Se vuelve a elminiar un objeto que inmediatamente habia sido
     * re inertado.
     * Llama a removeModelObject pidiendole que no devuelve nueva
     * informacion de configuracion de eliminacion
     * SE UTILIZA EN EL UNDO REDO DE ELIMINACION
     * @param objectConfigInfo 
     */
    @Override
    public void removeObjectConfigurationInfo(ObjectConfigInfo objectConfigInfo){
        
        List<String> listRemoved = new ArrayList<>();
        
        if(objectConfigInfo!=null){ 
            
            //1-re eliminando en su padre, elimina de un panel la los diagramelement de relacion
            removeFromParent(objectConfigInfo.getParentId(), objectConfigInfo.getModelId());
            
            
            //2-re eliminar su representacion en diagramas, si fuese una diagram element de relacion
            //al fnal vuelve a llamar a removeFronParent dentro de este metodo
            _removeObjectConfigurationInfo_DiagramReferences(objectConfigInfo);
            
            
            //3-ELIMINANDO CONFIGURACIONES DE REFERENCIAS PROPIAS Y OTRAS HACIA EL OBJETO
            //3.1- SE RE ELIMINA en otros objetos las referencias al actual.
            //3.2-SE RE ELIMINA las conf. de referencias que involucran a propiedades del objeto actual con otro
            //    como si fuera a cargar en el load
          
            //3.1 
            Map<String,List<ReferencedInformation>> mapReferences = objectConfigInfo.getMapReferences().get(objectConfigInfo.getModelId());
            if(mapReferences!=null){
               // se busca por cada objecto la informacion de donde tiene
               //la refencia a este
               for (Iterator<String> it = mapReferences.keySet().iterator(); it.hasNext();) {
                   String refObjectId = it.next();
                   List<ReferencedInformation> listRefInfo = mapReferences.get(refObjectId);
                   Object auxModelObject = mapModelObject.get(refObjectId);
                    if(auxModelObject!=null && listRefInfo!=null){ 
                         
                             for (int i = 0; i < listRefInfo.size(); i++) {
                                 ReferencedInformation referencedInformation = listRefInfo.get(i);
                                 //SE ELIMINA la informacion de referencia, o la borra de un listado
                                 _setReferencesIdentifier(objectConfigInfo.getModelId(),null,  auxModelObject, referencedInformation);
                             }
                         
                     }
               }

               //eliminar la iformacion de configuracion
               mapModelObjectPropertyReferences.remove(objectConfigInfo.getModelId()); 
            }
            
            //3.2
            Object modelObject = mapModelObject.get(objectConfigInfo.getModelId());
            DataModelContainedElement dataModelContaindElement = mapDataModelContaindElement.get(modelObject.getClass().getName());
            if(dataModelContaindElement!=null){ 
                
                _remove_All_Own_object_properties_references(modelObject,objectConfigInfo.getModelId(),dataModelContaindElement);
            
            
                //3-RE ELIMINADO EN EL OBJETO DEL ARBOL
                _remove_All_FromReferencesTreeNode(null, objectConfigInfo.getModelId());


                //4-ELIMINANDO LAS RELACIONES
                //tomando la informacion de mapModelObjectRelationReferences
                //4.1-Elimina todas las relaciones asociadas en el modelo
                //4.2-Elimina todas las relaciones en los diagramas
                //4.3-Si es una relacion se elimina del modelo
                //4.4-Si es una relacion se elimina en todos los diagramas

                //_removeModelObject_All_Relations(objectConfigInfo.getModelId(), null,listRemoved);

                //4.3-4.4 Procesando si fuese una relacion
                if(dataModelContaindElement.isIsRelation()){
                    
                    _removeModelObject_Relations(null,objectConfigInfo.getModelId(),
                            modelObject.getClass().getSimpleName(),objectConfigInfo,listRemoved); 
                    
                    //elimina de la  configuracion  del mapa las partes de la relacion
                    _removeModelObject_Map_Relation_Part(null,objectConfigInfo.getModelId());
                    
                    if(modelObject instanceof DbRelation ){
                        _update_Fk_Field_From_Child_Table((DbRelation)modelObject,false);
                    }

                }

                if(objectConfigInfo.getListObjectConfigInfoChild()!=null){

                    for (int i = 0; i < objectConfigInfo.getListObjectConfigInfoChild().size(); i++) {
                        ObjectConfigInfo objectConfigInfo1 = objectConfigInfo.getListObjectConfigInfoChild().get(i);
                        removeObjectConfigurationInfo(objectConfigInfo1);
                    }

                } 
                
            }else{
                
                //todo puede que sea una relacion en un diagrama, se trata diferente
                Object modelParentObject = mapModelObject.get(objectConfigInfo.getParentId());
                if(modelParentObject!=null){
                    
                    DiagramContainedRelation diagramContainedRelation = getDiagramContainedRelation(modelParentObject.getClass().getName(), 
                            modelObject.getClass().getSimpleName());

                    if(diagramContainedRelation != null){

                        if(objectConfigInfo.getMapObjectReferencesDiagram()!=null){

                            for (Iterator<String> it = objectConfigInfo.getMapObjectReferencesDiagram().keySet().iterator(); it.hasNext();) {

                                String externalModelId = it.next();

                                if(mapModelObjectReferencesDiagram.containsKey(externalModelId)){
                                
                                    Map<String, List<String>> mapDiagram = objectConfigInfo.
                                                                                getMapObjectReferencesDiagram().get(externalModelId);
                                    
                                    if(mapDiagram != null){
                                        for (Iterator<String> it1 = mapDiagram.keySet().iterator(); it1.hasNext();) {
                                            String diagramId = it1.next();
                                            if(mapModelObjectReferencesDiagram.get(externalModelId).containsKey(diagramId)){

                                                List listDiagramElements = mapDiagram.get(diagramId);
                                                if(listDiagramElements!=null && listDiagramElements.size()>0){
                                                    for (int i = 0; i < listDiagramElements.size(); i++) {
                                                        String diagramElementId = (String)listDiagramElements.get(i);
                                                         mapModelObjectReferencesDiagram.get(externalModelId).get(diagramId).remove(diagramElementId);

                                                    }
                                                }
                                                
                                            } 
                                        } 
                                    } 
                                } 
                            }
                        } 
                    } 
                }
            }
        }
    }
    
    
    /**
     * Inserta un nuevo objeto en el modelo
     * Lo carga en las configuraciones porque si tiene referencias a otro 
     * objeto se actualiza la referencia
     * 
     * Con el parentId busca su padre en el arbol en el mapa de configuracion
     * del arbol, para insertar un nuevo nodo
     * 
     * Util:Cuando se crea un objeto desde el arbol
     * @param modelParentId
     * @param objectVO
     */
   @Override
   public void insert(String modelParentId, NameVO objectVO) {
       
        
   }  
   
   
    
   /**
    * 
    * @param modelParentId
    * @param modelObject 
    */
    @Override
    public void insert(String modelParentId, Object modelObject) {
        
        try {
            
            //si es una relacion
            DataModelContainedRelations dataModelContainedRelations = getDataModelContainedRelations(modelObject.getClass().getSimpleName());
            if(dataModelContainedRelations==null){
            
               
                insertInParent(modelParentId, modelObject);
                 
                Object modelObjectParent = null;
                String parentClassName = null;
                String parentFullClassName= null;
                if(StringUtils.isEmpty(modelParentId)){

                    //la configuracion a buscar es la de gacelaModel
                    parentClassName = "GacelaModel";
                    parentFullClassName = parentClassName;

                }else{

                    modelObjectParent = mapModelObject.get(modelParentId);
                    if(modelObjectParent!=null){
                        parentClassName =  modelObjectParent.getClass().getSimpleName();
                        parentFullClassName  =  modelObjectParent.getClass().getName();
                    }

                }
                
                //puede ser una relacion de diagrama
                DiagramContainedRelation diagramContainedRelation =  getDiagramContainedRelation(parentFullClassName,modelObject.getClass().getSimpleName());
                    
                if(diagramContainedRelation==null){                
                    //TreeContainerBean treeContainerBean = null;
                    GacelaMutableTreeNode parentTreeNode  = null;
                    

                    String treeBelongId = null;
                    if(parentTreeNode!=null){
                        treeBelongId = parentTreeNode.getTreeBelongId();
                    }
                    //poniendo en la configuracion
                    //loadConfiguration(parentTreeNode, modelObject,modelParentId,treeBelongId);
                
                }else if(modelObjectParent!=null){
                    
                    //es una relacion de diagrama
                    
                    String modelChildId = (String)ReflectionUtil.invoqueMethdod(modelObject, "getId");
                    String parentDiagramId = (String)ReflectionUtil.invoqueMethdod(modelObjectParent, "getId");
                    
                    if(!mapModelObject.containsKey(modelChildId)){
                        mapModelObject.put(modelChildId, modelObject);
                    }
                    //si es una relacion de diagrama se configura aqui la informacion 
                    //guardar la referencia con el objeto del modelo
                    String modelPropertyIdName = diagramContainedRelation.getModelId();
                    String modelPropertyIdValue = (String) ReflectionUtil.invoqueMethdod(modelObject, "get" + Util.firstUpperCase(modelPropertyIdName));

                    //pude que sea un elemento de diagrama sin model object, es decir sin el campo modelId incluido
                    if(StringUtils.isNotEmpty(modelPropertyIdName) && 
                            StringUtils.isNotEmpty(modelPropertyIdValue)){
                    
                        if(!mapModelObjectReferencesDiagram.containsKey(modelPropertyIdValue)){
                        
                            HashMap<String,List<String>> auxMap = new HashMap<>();
                            //id=identificador del diagrama
                            //modelPropertyIdValue=identificador del objeto del modelo
                            auxMap.put(parentDiagramId, new ArrayList<>());
                            mapModelObjectReferencesDiagram.put(modelPropertyIdValue, auxMap);
                        
                        }else if (mapModelObjectReferencesDiagram.get(modelPropertyIdValue).get(parentDiagramId)==null){
                            mapModelObjectReferencesDiagram.get(modelPropertyIdValue).put(parentDiagramId, new ArrayList<String>());
                        }
                        
                        mapModelObjectReferencesDiagram.get(modelPropertyIdValue).get(parentDiagramId).add(modelChildId);                    
                    
                    }   
                    
                }
            
            }else{
                
                //es una relacion
                //1-insertarla en el modelo
                //2-insertarla en el mapa de objetos
                //3-insertarla en el mapa de referencias de relaciones
                //4-actualizar las partes de la relacion en el arbol
                //5-insertando en el mapa de referencias de relaciones con el nodo del arbol
                
                //1-
                List list = (List)ReflectionUtil.invoqueMethdod(gacelaModel, "get" + dataModelContainedRelations.getClassName());
                if(list!=null){
                    list.add(modelObject);
                }
                
                //2-
                String idRelation = (String)ReflectionUtil.invoqueMethdod(modelObject, "getId");
                
                if(!mapModelObject.containsKey(idRelation)){
                    mapModelObject.put(idRelation, modelObject);
                }
                 
                //3-guardando para el objeto del modelo la referencia
                //con la relacion
                //en el caso de relaciones recursivas se guarda una sola vez la referencia
                RelationInfoBean relationInfoBean = _getRelationIdentifiers(modelObject, dataModelContainedRelations);

                if(relationInfoBean.clientId.equals(relationInfoBean.supplierId)){
                    
                    _processRelationReferences(relationInfoBean.clientId, idRelation, dataModelContainedRelations);
                    
                }else{
                    
                    _processRelationReferences(relationInfoBean.clientId, idRelation, dataModelContainedRelations);
                    _processRelationReferences(relationInfoBean.supplierId, idRelation, dataModelContainedRelations);
                    
                } 
                                 
                
                //4-arbol 

                
                String treeNodeSeparatorNodeId = null;
                
                //cliente
                Object modelObjectParent = mapModelObject.get(relationInfoBean.clientId);
           
                String parentId;
                 
                 
                
                
                //suministrador
                modelObjectParent = mapModelObject.get(relationInfoBean.supplierId);
              
                 
                
           }
            
        } catch (Exception ex) {
            Logger.getLogger(ModelInfoHandler.class.getName()).log(Level.SEVERE, null, ex);
        }
        
    }   
   
   
   /**
    * actualiza la inforamcion de un objeto del modelo.
    * En el caso de las relaciones:
    *   Si hubo un cambio de relaciones entonces
    *   procesar el cambio
     *  -si era one to one
     *   .para one to many o one to many optional
     *    procesar para nuevo campo o tomar uno existente
     *   .para one to one con unicidad
     *     procesar para nuevo campo u otro existente
     * -si era one to one con unicidad
     *    .para one to one
     *     eliminar campo si no es de la tabla
     *     poner llaves primarias como fks
     *    .para one to many or con optional
     *     quitar la unicidad y poner not null or null
     * -si era many to many o optional
     *    .para one to one
     *      eliminar campo si no es de tabla y poner a las pk  tambien fks
     *    .para one to one con unicidad
     *    . convertir campo en unico y not null
     *    .para many to many opcional (o no en caso de ser el optional)
     *      ponerlo opcional
     
    * @param objectVO 
    */
   @Override
   public ObjectConfigInfo update(NameVO objectVO){
       
       Object modelObject = mapModelObject.get(objectVO.getId());
       ObjectConfigInfo objectConfigInfo = null; 
       try {
            
            objectConfigInfo =  _update(objectVO, modelObject,true);
              
        }catch (BadConfigurationException ex) {
            Logger.getLogger(ModelInfoHandler.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        return objectConfigInfo;
        
   }   
   
    
   
   
   /**
    * metodo auxiliar de update
    * @param objectVO
    * @param modelObject
    * @param isModelObject
    * @return 
     * @throws com.gacelaenvironment.utils.clone.BadConfigurationException 
    */
    protected ObjectConfigInfo _update(NameVO objectVO,
                                            Object modelObject, boolean isModelObject) throws BadConfigurationException{
        
        String parentId = (String)ReflectionUtil.invoqueMethdod(objectVO, "getParentId");
        
        ObjectConfigInfo objectConfigInfo = new ObjectConfigInfo(parentId, objectVO.getId(),ObjectConfigInfo.C_ACTION_UPDATE);
        
        if(isModelObject){
   
            if(objectVO instanceof DbRelationVO){

                //se procesa la relacion si fue cambiado el tipo de relacion
                //para entonces procesar la tabla hija
                ObjectConfigInfo objectConfigInfoRel = procesUpdateDbRelations((DbRelationVO)objectVO);
                if(objectConfigInfoRel != null) 
                    objectConfigInfo.addObjectConfigInfoChild(objectConfigInfoRel);
                
           }
                 
            

        }       
        
        //2- Pasando los valores de los atriutos simples
        //SI LOS listTarget DAN NULL ES PORQUE EL OBJETO NO CONTIENE ESE TIPO DE ELEMNTO
        //SE SUPONE QUE SIEMPRE LOS LISTADOS AL MENOS DEVUELVAN UN ARREGLO VACIO
 
        List<String> listNuevasPks = null;
        if(objectVO instanceof DbTableVO){ 
             
           //ver si antes no tiene pks y ahora si 
           //busca si el vo tiene nuevo campo como pk
           //o si tiene un campo actualizado con pk y que en
           //en el modelo no este como pk
           listNuevasPks = tieneNuevasPks((DbTableVO)objectVO,(DbTable)modelObject);
            
           
       }
        
        updateSimpleAttribute(objectVO ,objectConfigInfo, modelObject,false);
      
        updateSimpleAttribute(objectVO , objectConfigInfo,modelObject,true);
        
  
        
        //3-Verificacion en todos los objetos del modelo configurados para ser procesados
        if(objectVO.getListObjectMethodToProcess()!=null){
            for (int i = 0; i < objectVO.getListObjectMethodToProcess().size(); i++) {
                ObjectMethodToProcess objectMethodToProcess = objectVO.getListObjectMethodToProcess().get(i);
                if(ObjectMethodToProcess.C_RETURN_LIST.equals(objectMethodToProcess.returnType)){
                    
                    List listSourceVO = (List)ReflectionUtil.invoqueMethdod(objectVO, "get"+ Util.firstUpperCase(objectMethodToProcess.modelAttributeName));
                    if(listSourceVO instanceof LogicRemoveList){
                        listSourceVO = ((LogicRemoveList)listSourceVO).getLogicList();
                    }
                    List listTarget = (List)ReflectionUtil.invoqueMethdod(modelObject, "get"+ Util.firstUpperCase(objectMethodToProcess.modelAttributeName));

                    //si esta vacio es porque nunca hubo ni se le puso informacion
                    //por lo que no hace falta procesar mas nada
                    //recordar que el delete borra logico no fisico de la lista
                    if(objectMethodToProcess.isModelObject || objectMethodToProcess.isSimpleObject){
                        if(listSourceVO!=null && !listSourceVO.isEmpty()){
                            for (int j = 0; j < listSourceVO.size(); j++){

                                NameVO  childObjectVO =  (NameVO)listSourceVO.get(j);
                                ObjectConfigInfo removedObjectConfigInfo;
                                if(childObjectVO.isDeleteAction()){
                                     if(objectMethodToProcess.isModelObject){
                                        removedObjectConfigInfo = removeModelObject(objectVO.getId(), childObjectVO.getId());
                                        if(removedObjectConfigInfo!=null){
                                            objectConfigInfo.addObjectConfigInfoChild(removedObjectConfigInfo);
                                        }
                                     }else{
                                         
                                         if(listTarget!=null){
                                             
                                             int index = -1;
                                             for (int k = 0; k < listTarget.size(); k++) {
                                                 Object object = listTarget.get(k);
                                                 String id = (String)ReflectionUtil.invoqueMethdod(object, "getId");
                                                 if(StringUtils.isNotEmpty(id) && id.equals(childObjectVO.getId())){
                                                     index = k;
                                                 }
                                             }
                                             
                                             if(index>-1){
                                                 
                                                 Object objectRemove = listTarget.get(index);
                                                 listTarget.remove(index);
                                                 
                                                 //lo que habia antes se guarda
                                                 objectConfigInfo.addObjectListAttributeValue(objectMethodToProcess.modelAttributeName, objectRemove,false);
                                                 
                                             }
                                             
                                         }
                                         
                                     }
                                 }else if(childObjectVO.isNewAction()){
                                     
                                     ObjectConfigInfo newObjectConfigInfo = null;
                                     if(objectMethodToProcess.isModelObject){
                                        
                                        //buscar el nodo padre que le corresponde
                                        //porque puede tener separador
                                        insert(objectVO.getId(), childObjectVO);
                                        newObjectConfigInfo = getObjectConfInfo(objectVO.getId(), mapModelObject.get(childObjectVO.getId()));
                                        newObjectConfigInfo.setAction(ObjectConfigInfo.C_ACTION_NEW);
                                        objectConfigInfo.addObjectConfigInfoChild(newObjectConfigInfo);
                                        
                                     }else{
                                         
                                         
                                     }
                                     
                                 }else if(childObjectVO.isUpdateAction()){
                                     
                                    ObjectConfigInfo updatedObjectConfigInfo = null;
                                    if(objectMethodToProcess.isModelObject){ 
                                        Object childModelObject = mapModelObject.get(childObjectVO.getId());
                                        updatedObjectConfigInfo = _update( childObjectVO,childModelObject,true);
                                        if(updatedObjectConfigInfo != null){
                                            objectConfigInfo.addObjectConfigInfoChild(updatedObjectConfigInfo);
                                        }
                                        
                                    }else{
                                        
                                        //buscando el objeto que se va a actualizar
                                        Object objectChild = null;
                                        for (int k = 0; k < listTarget.size(); k++) {
                                            
                                             Object object = listTarget.get(k);
                                             String id = (String)ReflectionUtil.invoqueMethdod(object, "getId");
                                             if(StringUtils.isNotEmpty(id) && id.equals(childObjectVO.getId())){
                                                 objectChild = object;
                                             }
                                             
                                        }
                                        
                                        if(objectChild!=null){
                                            
                                            updatedObjectConfigInfo = _update( childObjectVO,objectChild,false);
                                            if(updatedObjectConfigInfo != null){
                                                objectConfigInfo.addObjectConfigInfoChild(updatedObjectConfigInfo);
                                            }
                                            
                                        }
                                        
                                    }
                                    
                                 } 
                               }

                            }
                        
                        }else if(objectMethodToProcess.isJavaLangObject){
                            
                            if(listTarget!=null){
                                
                                objectConfigInfo.addSimpleListAttributeValue(objectMethodToProcess.modelAttributeName, new ArrayList(listTarget),false);
                                objectConfigInfo.addSimpleListAttributeValue(objectMethodToProcess.modelAttributeName, new ArrayList(listSourceVO),false);

                                listTarget.clear();
                                listTarget.addAll(listSourceVO);  
                                
                            }
                        }

                    }else if(objectMethodToProcess.isModelObject || objectMethodToProcess.isSimpleObject){
                        
                        NameVO childObjectVO = (NameVO)ReflectionUtil.invoqueMethdod(objectVO, "get"+ Util.firstUpperCase(objectMethodToProcess.modelAttributeName));
                        Object childObject   = ReflectionUtil.invoqueMethdod(modelObject, "get"+ Util.firstUpperCase(objectMethodToProcess.modelAttributeName));
                        
                        if(childObjectVO == null){
                            
                            objectConfigInfo.addSimpleAttributeValue(objectMethodToProcess.modelAttributeName, childObject, false);
                            objectConfigInfo.addSimpleAttributeValue(objectMethodToProcess.modelAttributeName, null, true);
                            
                            ReflectionUtil.setValue(modelObject, "set"+ Util.firstUpperCase(objectMethodToProcess.modelAttributeName), null);
                            
                        }else{
                            
                            if(childObjectVO.isDeleteAction()){
                                 
                                if(objectMethodToProcess.isModelObject){
                                    ObjectConfigInfo removeObjectConfigInfo = removeModelObject(objectVO.getId(), childObjectVO.getId());
                                    if(removeObjectConfigInfo != null){
                                        objectConfigInfo.addObjectConfigInfoChild(objectConfigInfo);
                                    }
                                 }else{
                                    objectConfigInfo.addSimpleAttributeValue(objectMethodToProcess.modelAttributeName, childObject, false);
                                    
                                     ReflectionUtil.setValue(modelObject, "set"+ Util.firstUpperCase(objectMethodToProcess.modelAttributeName), null); 
                                 }
                                 
                             }else if(childObjectVO.isNewAction()){
                                 
                                 if(objectMethodToProcess.isModelObject){ 
                                    
                                     insert(objectVO.getId(), childObjectVO);
                                     ObjectConfigInfo newObjectConfigInfo = getObjectConfInfo(objectVO.getId(), mapModelObject.get(childObjectVO.getId()));
                                     newObjectConfigInfo.setAction(ObjectConfigInfo.C_ACTION_NEW);
                                     objectConfigInfo.addObjectConfigInfoChild(newObjectConfigInfo);

                                 }else{
                                    
                            
                                    Object modelObjectChild = null;
                                    ReflectionUtil.setValue(modelObject, "set"+ Util.firstUpperCase(objectMethodToProcess.modelAttributeName), modelObjectChild);   
                                 
                                    objectConfigInfo.addSimpleAttributeValue(objectMethodToProcess.modelAttributeName, childObject, false);
                                    objectConfigInfo.addSimpleAttributeValue(objectMethodToProcess.modelAttributeName, modelObjectChild, true);
                                 }
                                 
                             }else if(childObjectVO.isUpdateAction()){
                                 
                                if(objectMethodToProcess.isModelObject){ 
                                    Object childModelObject = mapModelObject.get(childObjectVO.getId());
                                    ObjectConfigInfo updateObjectConfigInfo = _update(childObjectVO,childModelObject,true);
                                    if(updateObjectConfigInfo!=null){
                                        objectConfigInfo.addObjectConfigInfoChild(updateObjectConfigInfo); 
                                    }
                                }else{
                                    Object childModelObject = ReflectionUtil.invoqueMethdod(modelObject, "get"+ Util.firstUpperCase(objectMethodToProcess.modelAttributeName));
                                    _update(childObjectVO,childModelObject,false);
                                }
                                
                             }
                            
                        } 
                    } 
                }
            }
            
            
            if( listNuevasPks!=null && listNuevasPks.size()>0){
                DbTable dbTable = (DbTable)modelObject; 
               
               //buscar relaciones donde es padre y si no tiene campos
               //procesar relacion y poner valores a la relacion y
               //a la tabla hija de manera automatica
               List<ObjectConfigInfo> listObjectConfigInfo1 = procesarRelacionesAutomaticamente(dbTable,listNuevasPks);
               if(listObjectConfigInfo1 != null){
                   objectConfigInfo.getListObjectConfigInfoChild().addAll(listObjectConfigInfo1);
               }
            }          
 
        
            //actualizando estructura del nodo
            refreshTreeNodeStructure(objectVO.getId());
                 
       return objectConfigInfo;
   
   }
    
    
    private List<String> tieneNuevasPks(DbTableVO dbTableVO, DbTable dbTable) {
        List<String> list = new ArrayList<>();
        
        if(dbTableVO != null){
            for (int i = 0; i < dbTableVO.getDbField().size(); i++) {
                
                DbFieldVO dbFieldVO = dbTableVO.getDbField().get(i);
                
                if(dbFieldVO.isPk()){
                    
                    if(dbFieldVO.isNewAction()){
                        //adicionando nueva pk
                        list.add(dbFieldVO.getId());
                        
                    }else if(dbFieldVO.isUpdateAction()){
                    
                        //buscar en el modelo el campo par ver si antes no
                        //era pk,para entonces adicionarlo a la lista de las
                        //nuevas pks
                        if(dbTable!=null){
                            for (int j = 0; j < dbTable.getDbField().size(); j++) {
                                DbField dbField = dbTable.getDbField().get(j);
                                if(dbField.getId().equals(dbFieldVO.getId())){
                                
                                    if(!dbField.isPk()){
                                        list.add(dbFieldVO.getId());
                                    }
                                }
                            }
                        }
                    }
                    
                }
            }
        }
        
        return list;
    }    
    
    protected boolean hasPks(DbTable dbTable){
    
        boolean hasPk = false;
        
            for (int i = 0; i < dbTable.getDbField().size(); i++) {
                DbField dbField = dbTable.getDbField().get(i);
                if(dbField.isPk()){
                    hasPk = true;
                    break;
                }   
            }
        
        return hasPk;
    
    }
    
    
    /**
     * Crear una relacion automaticamente.
     * Se usa cuando una tabla que no tenia pk, se actualiza y se le crean pks,
     * entonces de manera automatica se actualizan las relaciones que tiene
     * esa tabla donde aparece como padre de la relacion
     * @param dbTable
     * @param listNuevasPks
     * @return 
     */
    protected List<ObjectConfigInfo> procesarRelacionesAutomaticamente(DbTable dbTable, List<String> listNuevasPks){
    
         List<ObjectConfigInfo> listObjectConfigInfo = new ArrayList<>();
         
         //buscando relaciones de bd
         List<String> relaciones = getAllRelationIdsByType(dbTable.getId(), DbRelation.class.getSimpleName());
         if(relaciones!=null){
             
             //para cada relacion
             for (int i = 0; i < relaciones.size(); i++) {
                 String relationId = relaciones.get(i);
                 NameVO obRelation = null;
                 if(obRelation instanceof DbRelationVO ){
                     DbRelationVO dbRelationVO = (DbRelationVO)obRelation;
                     
                     //si es el dueno de la relacion
                     if(dbRelationVO.getParentTableId().equals(dbTable.getId())){
                         Object  dbObjChild = mapModelObject.get(dbRelationVO.getChildTableId());
                         //asegurarse de que el hijo es una tabla
                         if(dbObjChild instanceof DbTable ){
                             
                             DbTable dbTableChild = (DbTable)dbObjChild;
                             
                             //se busca el vo para actualizar los registros
                             DbTableVO dbChildTableVO = new DbTableVO();
                             _procesarRelationTablaHija(dbTable,dbChildTableVO, dbRelationVO, listNuevasPks);
                              
                             ObjectConfigInfo objectConfigInfo = update(dbRelationVO);
                             if(objectConfigInfo != null){ 
                                listObjectConfigInfo.add(objectConfigInfo); 
                             } 
                             
                             objectConfigInfo = update(dbChildTableVO);
                             if(objectConfigInfo != null){ 
                                listObjectConfigInfo.add(objectConfigInfo); 
                             }
                               
                         }
                     }
                 }
             }
         }
         
         return listObjectConfigInfo;
         
    }
    
    
    /**
     * Crear una relacion automaticamente.
     * Se usa cuando una tabla que no tenia pk, se actualiza y se le crean pks,
     * entonces de manera automatica se actualizan las relaciones que tiene
     * esa tabla donde aparece como padre de la relacion
     * 
     * @param dbTableParent
     * @param dbTableChildVO
     * @param dbRelationVO
     * @param listNuevasPks
     */
    protected void _procesarRelationTablaHija(DbTable dbTableParent, 
            DbTableVO dbTableChildVO, DbRelationVO dbRelationVO, List<String> listNuevasPks){
 
        
        int newAssociationType = new Integer(dbRelationVO.getType());
        
        for (int i = 0; i < dbTableParent.getDbField().size(); i++) {
            DbField  dbFieldParent = dbTableParent.getDbField().get(i);
            if(dbFieldParent.isPk() && (listNuevasPks==null || listNuevasPks.isEmpty() || listNuevasPks.contains(dbFieldParent.getId()))){

                //ver si esta en el padre
                DbFieldVO dbChildFieldVO  = null;
                //boolean fieldChildFound = false;

                for (int j = 0; j < dbTableChildVO.getDbField().size(); j++) {
                    DbFieldVO dbChildField1 = dbTableChildVO.getDbField().get(j);
                    if(dbChildField1.getName().toLowerCase().equals(dbFieldParent.getName().toLowerCase())){
                        dbChildFieldVO = dbChildField1;
                        //fieldChildFound = true;
                    }
                }

                if(dbChildFieldVO == null){ 
 
                    dbChildFieldVO.setNewAction();
                    dbChildFieldVO.setId(Util.generateId());
                    dbChildFieldVO.setCreatedByRelation(true);

                    dbTableChildVO.getDbField().add(dbChildFieldVO);

                }

                dbChildFieldVO.setFk(true);

                switch (newAssociationType) {
                    case CREATE_TABLE_RELATION_ONE_TO_ONE:
                        //poner campo fk, pk, quitar unique porque no hace falta
                        dbChildFieldVO.setPk(true);
                        dbChildFieldVO.setUnique(false);
                        break;
                    case CREATE_TABLE_RELATION_ONE_TO_ONE_UNIQUE:
                        //.si tiene pk, quitarla si NO tiene relacion don mas nadie donde
                        //la tabla sea padre
                        //.poner fk, poner unique
                        if(dbChildFieldVO.isPk() && !isParentDbRelation(dbRelationVO.getChildTableId())){
                            dbChildFieldVO.setPk(false);
                        }   dbChildFieldVO.setUnique(!dbChildFieldVO.isPk());
                        break;
                    case CREATE_TABLE_RELATION_ONE_TO_MANY:
                        //.si tiene pk, quitarla si NO tiene relacion don mas nadie donde
                        //la tabla sea padre
                        //.poner fk, quitar unique
                        //poner not null
                        if(dbChildFieldVO.isPk() && !isParentDbRelation(dbRelationVO.getChildTableId())){
                            dbChildFieldVO.setPk(false);
                        }   dbChildFieldVO.setUnique(false);
                        dbChildFieldVO.setNullable(false);
                        break;
                    case CREATE_TABLE_RELATION_ONE_TO_MANY_OPTIONAL:
                        //.si tiene pk, quitarla si NO tiene relacion don mas nadie donde
                        //la tabla sea padre
                        //.poner fk, quitar unique
                        //poner   null
                        if(dbChildFieldVO.isPk() && !isParentDbRelation(dbRelationVO.getChildTableId())){
                            dbChildFieldVO.setPk(false);
                        }   dbChildFieldVO.setUnique(false);
                        dbChildFieldVO.setNullable(true);
                        break;
                    default:
                        break;
                }

               dbRelationVO.getParentPkFieldIds().add(dbFieldParent.getId());
               dbRelationVO.getChildPkFiledIds().add(dbChildFieldVO.getId()); 

            }   
        } 
        
     }
    
    /**
     * Se usa en un update de la relacion, cuando se detecta que la relacion
     * cambio el tipo, entonces hay que cambiar la informacion en lso campos
     * de la tabla hija
     * 
     * @param dbRelationVO
     * @return Deuvelve el objeto de cambios de la tabla hija
     */
    protected  ObjectConfigInfo procesUpdateDbRelations(DbRelationVO dbRelationVO ){
       
       ObjectConfigInfo objectConfigInfo = null;
       
       //buscar objeto relacion
       DbRelation dbRelation = (DbRelation)mapModelObject.get(dbRelationVO.getId());
       
       if(dbRelation != null){
            
           //verificar que se haya cambiado el tipo de relacion
           if(!dbRelation.getType().equals(dbRelationVO.getType())){
 
                int newAssociationType = new Integer(dbRelationVO.getType());
                
                DbTableVO dbTableVOChild =  null;
                if(dbTableVOChild != null){
                    
                    for (int j = 0; j < dbTableVOChild.getDbField().size(); j++) {
                        DbFieldVO dbFieldChild = dbTableVOChild.getDbField().get(j);
                        if(dbRelation.getChildPkFiledIds().contains(dbFieldChild.getId())){

                            if(CREATE_TABLE_RELATION_ONE_TO_ONE == newAssociationType){
                               //poner campo fk, pk, quitar unique porque no hace falta
                                dbFieldChild.setPk(true);
                                dbFieldChild.setFk(true);
                                dbFieldChild.setUnique(false);

                            }else if(CREATE_TABLE_RELATION_ONE_TO_ONE_UNIQUE == newAssociationType){
                                //.si tiene pk, quitarla si NO tiene relacion don mas nadie donde
                                //la tabla sea padre
                                //.poner fk, poner unique
                                if(dbFieldChild.isPk() && !isParentDbRelation(dbRelation.getChildTableId())){
                                    dbFieldChild.setPk(false);
                                }
                                dbFieldChild.setUnique(!dbFieldChild.isPk());
                                dbFieldChild.setFk(true);


                            }else if(CREATE_TABLE_RELATION_ONE_TO_MANY == newAssociationType){
                                //.si tiene pk, quitarla si NO tiene relacion don mas nadie donde
                                //la tabla sea padre
                                //.poner fk, quitar unique
                                //poner not null
                                if(dbFieldChild.isPk() && !isParentDbRelation(dbRelation.getChildTableId())){
                                    dbFieldChild.setPk(false);
                                }
                                dbFieldChild.setFk(true);
                                dbFieldChild.setUnique(false);
                                dbFieldChild.setNullable(false);

                            }else if(CREATE_TABLE_RELATION_ONE_TO_MANY_OPTIONAL == newAssociationType){

                                //.si tiene pk, quitarla si NO tiene relacion don mas nadie donde
                                //la tabla sea padre
                                //.poner fk, quitar unique
                                //poner   null
                                if(dbFieldChild.isPk() && !isParentDbRelation(dbRelation.getChildTableId())){
                                    dbFieldChild.setPk(false);
                                }
                                dbFieldChild.setFk(true);
                                dbFieldChild.setUnique(false);
                                dbFieldChild.setNullable(true);

                           }  
                        }   
                    }
                    
                    objectConfigInfo = update(dbTableVOChild);
                
                }
                  
           }
       }
       
       return objectConfigInfo;
   
   }    
   
    /**
     *      * Refresca la estructura de un nodo y su padre
     * @param modelId 
     */
    @Override
    public void refreshTreeNodeStructure(String modelId){
    
       
    
    }
    
    public static void updateSimpleAttribute(NameVO nameVO, 
            ObjectConfigInfo objectConfigInfo, Object modelObject, boolean newValue ) {
        
        if(nameVO.getListAttributesName()!=null){
            for (int i = 0; i < nameVO.getListAttributesName().size(); i++) {
                String attributeName = nameVO.getListAttributesName().get(i);
                Object value = ReflectionUtil.getAttributeValue(modelObject, attributeName);
                objectConfigInfo.addSimpleAttributeValue(attributeName, value,newValue);
            }
        }
        
    }
    
   
   /**
    * metodo de apoya a update
    * @param referenceId
    * @param modelId
    * @param propertyName 
    */
    protected void _update_removeRerferencesFromMap(String referenceId, String modelId, String propertyName){

        if(mapModelObjectPropertyReferences.containsKey(referenceId)){
            List<ReferencedInformation>  mapReferencedInformation =  mapModelObjectPropertyReferences.get(referenceId).get(modelId);
            if(mapReferencedInformation!=null){
                int index = -1;
                for (int j = 0; j < mapReferencedInformation.size(); j++) {
                    ReferencedInformation referencedInformation1 = mapReferencedInformation.get(j);
                    if(propertyName!=null && propertyName.equals(referencedInformation1.getPropertyName())){
                        index = j;
                        break;
                    }
                }
                //borrando referencia
                if(index>-1){
                    mapReferencedInformation.remove(index); 
                }
            }  
        }   

    }
 
 
    
    @Override
    public LogicRemoveList getAllRelation(String id) {
        LogicRemoveList allRelationList = new LogicRemoveList();
        Map<String, List<String>> mapre = mapModelObjectRelationReferences.get(id);
        if(mapre!=null){
            for (Iterator<String> it = mapre.keySet().iterator(); it.hasNext();) {
                String classTypeName = it.next();
                List<String> relationsIds = mapre.get(classTypeName);
                if(relationsIds!=null){
                    for (int i = 0; i < relationsIds.size(); i++) {
                        String relId = relationsIds.get(i); 
                    }
                }
            }
        }
        return allRelationList;
    }
    
    
    /**
     * 
     * @param modelId
     * @param relationClassName
     * @return 
     */
    @Override
    public LogicRemoveList getAllRelationByType(String modelId, String relationClassName) {
       
        LogicRemoveList allRelationList = new LogicRemoveList();
        List<String> listAdded = new ArrayList();
        
        if(StringUtils.isNotEmpty(relationClassName)){
            
            if(StringUtils.isEmpty(modelId)){
                
                for (Iterator<String> it = mapModelObjectRelationReferences.keySet().iterator(); it.hasNext();) {
                    String modelElemtId = it.next();
                    //hay que quitar aquellas relaciones que ya fueron puestas
                    //porque como busca por elemento la relacion entonces ambas partes de la relacion tiene
                    //la misma info
                    LogicRemoveList list = _getAllRelationByType(modelElemtId, relationClassName);
                    for (int i = 0; i < list.size(); i++) 
                    {
                        DbRelationVO dbRelationVO = (DbRelationVO)list.get(i);
                        if(!listAdded.contains(dbRelationVO.getId())){
                            listAdded.add(dbRelationVO.getId());
                            allRelationList.add(dbRelationVO);
                        }  
                    } 
                }

            }else{ 
                
                allRelationList.addAll(_getAllRelationByType(modelId, relationClassName));
                
            }
            
        }
        
        return allRelationList;
        
    }
    
    
    /**
     * 
     * @param modelId
     * @param relationClassName
     * @return 
     */
    private LogicRemoveList _getAllRelationByType(String modelId, String relationClassName){
        
        LogicRemoveList allRelationList = new LogicRemoveList();
        
        Map<String, List<String>> mapre = mapModelObjectRelationReferences.get(modelId);
        if(mapre!=null){
            for (Iterator<String> it = mapre.keySet().iterator(); it.hasNext();) {
                String classTypeName = it.next();
                if(relationClassName.equals(classTypeName)){
                    List<String> relationsIds = mapre.get(classTypeName);
                    if(relationsIds!=null){
                        for (int i = 0; i < relationsIds.size(); i++) {
                            String relId = relationsIds.get(i); 
                        }
                    }
                    break;
                }
            }
        }
        
        return allRelationList;
        
    }  
    
    /**
     * 
     * @param modelId
     * @param relationClassName
     * @return 
     */
    public List<String> getAllRelationIdsByType(String modelId, String relationClassName) {
         List<String> allRelationList = new ArrayList<>();
        
        if(StringUtils.isNotEmpty(relationClassName)){
            Map<String, List<String>> mapre = mapModelObjectRelationReferences.get(modelId);
            if(mapre!=null){
                for (Iterator<String> it = mapre.keySet().iterator(); it.hasNext();) {
                    String classTypeName = it.next();
                    if(relationClassName.equals(classTypeName)){
                        List<String> relationsIds = mapre.get(classTypeName);
                        if(relationsIds!=null){
                            allRelationList.addAll(relationsIds);
//                            for (int i = 0; i < relationsIds.size(); i++) {
//                                String relId = relationsIds.get(i);
//                                allRelationList.add(relId);
//                            }
                        }
                        break;
                    }
                }
            }
        }
        return allRelationList;
    }
    
    
    
    @Override
    public boolean hasRelationByType(String modelId, String relationClassName) {
        boolean hasR = false;
        
        if(StringUtils.isNotEmpty(relationClassName)){
            Map<String, List<String>> mapre = mapModelObjectRelationReferences.get(modelId);
            if(mapre!=null){
                for (String classTypeName : mapre.keySet()) {
                    if(relationClassName.equals(classTypeName)){
                        List<String> relationsIds = mapre.get(classTypeName);
                        hasR = (relationsIds!=null && relationsIds.size()>0);
                        break;
                    }
                }
            }
        }
        return hasR;
    }    
    
    
    
    @Override
    public Object getModelObjectById(String id) {
        return mapModelObject.get(id);
    }

    @Override
    public GacelaModel getGacelaModel() {
        return gacelaModel;
    }
  
    
    @Override
    public String getFullPackageName(String modelId) {
        String packageName = "";
        Object modelObject = getMapModelObject().get(modelId);
       if(modelObject!=null){
           String parentId = (String) ReflectionUtil.invoqueMethdod(modelObject,"getParentId");
           if(StringUtils.isNotEmpty(parentId)){
            packageName = fullPackageName(parentId, false);
           }
       } 
       return packageName;
    }
    
    
    @Override
    public String getElementSimpleName(String modelId) {
        String name = "";
        Object modelObject = getMapModelObject().get(modelId);
       if(modelObject!=null){
           name =  (String) ReflectionUtil.invoqueMethdod(modelObject,"getName");
           
       } 
       return name;
    }
    

    @Override
    public String getFullPackageNameNameFirst(String modelId) {
       
        String packageName = "";
        Object modelObject = getMapModelObject().get(modelId);
        String parentId = (String)ReflectionUtil.invoqueMethdod(modelObject, "getParentId");
        
        if(StringUtils.isNotEmpty(parentId)){
           packageName = fullPackageName(parentId, true);
        }

        return packageName;
        
    }
    

    
    /**
     * 
     * @param modelId
     * @param nameFirst
     * @return 
     */
    protected String fullPackageName(String modelId, boolean nameFirst) {

        String packageName = "";
        if(StringUtils.isNotEmpty(modelId)){
            Object modelObject = getMapModelObject().get(modelId);

          
         
        }
        
        return packageName;
        
    }    
    

    
   /**
     * procesa el copiar en un arbol
     * Clona un listado de objetos
     * Actualiza las referencias de relaciones y de propiedades
     * Llama al metodo loadConfiguration para actualizar la informacion
     * de configuracion y el arbol
     * NOTAS:
     *  1-En los diagrmas de tipo PackageDiagram, hay un listado
     *    de objetos que el incluye. Este listado debe modificarse con los
     *    nuevos identificadores.
     * @param listModelObjectId
     * @param modelObjectParentId
     * @return 
     */
    @Override
    public CopyPasteResultBean copyPasteProcess(List<String> listModelObjectId, String modelObjectParentId) {
        
        List<String> listmodelObjectClonedIds = new ArrayList<>();
        Map<String,String> auxMapIdentifiers = new HashMap<>();
        CopyPasteResultBean copyPasteResultBean = null;
        if(listModelObjectId != null){
            
            copyPasteResultBean = new CopyPasteResultBean();

            //las relaciones que se duplican. Se guarda como identificador el id viejo
            //por si el otro elemento de la relacion tambien va a ser duplicado
            //entonces, no vuelve a crear una relacion, toma esta misma y actualiza
            //el identificador
            Map<String,Object> auxMapRelationReferences = new HashMap<>();
            Map<String, List<ObjectReference>> auxMapObjectReferences = new HashMap<>();
            List<Object> auxListRelations = new ArrayList<>();
            List<PackageDiagram> auxListPackageDiagrams = new ArrayList<>();
            Map<String,Object> auxMapDiagramElements = new HashMap<>();
            List<Object> listDiagramRelationElements = new ArrayList<>();
            List<String> listDiagramIds = new ArrayList<>();
              
            //listado de objetos clonados
            List<Object> listClonedObjects =  new ArrayList<>();
            
            for (int i = 0; i < listModelObjectId.size(); i++) {
               
                //id objeto que se desea clonar
                String modelObjectId = listModelObjectId.get(i);
                //objeto que se desea clonar
                Object modelObject = getMapModelObject().get(modelObjectId);
                //objeto que se desea clonar existe
                if(modelObject!=null){
 
                    //clonando el objeto del modelo y guardandolo en gacelaModel
                    Object modelObjectCloned = clone(modelObject,modelObjectParentId,null, auxMapIdentifiers,
                                                        auxMapRelationReferences,auxMapObjectReferences,
                                                        auxListRelations,auxListPackageDiagrams,
                                                        auxMapDiagramElements,listDiagramRelationElements,
                                                        listDiagramIds);
                    
                    listClonedObjects.add(modelObjectCloned);
                    
                }
            }
            
            //se actualizan las referencias de las relaciones de diagramas
            // los initDiagramId y finalDiagramId deberian estar configurados
            for (int i = 0; i < listDiagramRelationElements.size(); i++) {
                Object diagramRelationObject = listDiagramRelationElements.get(i);
                
                String auxModelId = (String)ReflectionUtil.invoqueMethdod(diagramRelationObject, "getId" );
                String initDiagramId = (String)ReflectionUtil.invoqueMethdod(diagramRelationObject, "getInitDiagramId" );
                String finalDiagramId = (String)ReflectionUtil.invoqueMethdod(diagramRelationObject, "getFinalDiagramId" );

                if(auxMapIdentifiers.containsKey(auxModelId)){
                       ReflectionUtil.setValue(diagramRelationObject, "setId" ,auxMapIdentifiers.get(auxModelId));
                }

                if(auxMapIdentifiers.containsKey(initDiagramId)){
                       ReflectionUtil.setValue(diagramRelationObject, "setInitDiagramId" ,auxMapIdentifiers.get(initDiagramId));
                }                
                
                 if(auxMapIdentifiers.containsKey(finalDiagramId)){
                       ReflectionUtil.setValue(diagramRelationObject, "setFinalDiagramId" ,auxMapIdentifiers.get(finalDiagramId));
                }                
                 
            }
            
            //procesando las configuraciones de relacion
            _loadRelationConfiguration(auxListRelations);
                
            //despues que todos los objetos fueron clonados y se llenaron
            //los mapas y listados con informacin de referencia
            //se procesan todos los objetos clonados
            for (int i = 0; i < listClonedObjects.size(); i++) {
                Object modelObjectCloned = listClonedObjects.get(i);
                
                try {
                    //Aqui es donde se guarda el objeto clonado en el padre
                    //formando parte del modelo
                    if(  ReflectionUtil.exsitsMethod(modelObjectCloned, "getName")){
                        updateByConflict(modelObjectParentId,modelObjectCloned);
                    }
                    insertInParent(modelObjectParentId, modelObjectCloned);
               
                } catch ( Exception ex) 
                {
                    Logger.getLogger(ModelInfoHandler.class.getName()).log(Level.SEVERE, null, ex);
                }
                
                //identificador del nuevo objeto
                String idModelObjectCloned = (String)ReflectionUtil.invoqueMethdod(modelObjectCloned, "getId");
                listmodelObjectClonedIds.add(idModelObjectCloned);
                
                //Para elementos del diagrama, cambiar el id del objeto del modelo al cual referencia
                //si este objeto del modelo tambien se duplico
                for (Iterator<String> it = auxMapDiagramElements.keySet().iterator(); it.hasNext();) {
                    String modelId = it.next();
                    String nuevoId = auxMapIdentifiers.get(modelId);
                    if(StringUtils.isNotEmpty(nuevoId))
                    {
                        Object diagramElementCloned = auxMapDiagramElements.get(modelId);
                        DataModelContainedElement dataModelContaindElement = null;
                        if(dataModelContaindElement!=null && dataModelContaindElement.isIsDiagramElement()){
                            //obtener el id objeto del modelo al cual hace referencia 
                            String modelPropertyIdName = dataModelContaindElement.getModelId();
                            ReflectionUtil.setValue(diagramElementCloned, "set" + Util.firstUpperCase(modelPropertyIdName),nuevoId);

                        }
                    }
                }
                
                //procesando referencias de relaciones a objetos que tambien
                //fueron duplicados, tomando la informacion del mapa auxiliar
                //auxMapRelationReferences que por cada elemento del modelo
                //guarda la informacion de referencia de la relacion
//                String oldModelId = null;
//                String newModelId = null;
//                //relaciones
//                RelationReference relationReference = null;
//                for (Iterator<String> it = auxMapRelationReferences.keySet().iterator(); it.hasNext();) {
//                    oldModelId = it.next();
//                    newModelId = auxMapIdentifiers.get(oldModelId);
//                    //aqui se comprueba que el oldRelation tiene un nuevo identificador en newRelationId
//                    if(  StringUtils.isNotEmpty(oldModelId) && StringUtils.isNotEmpty(newModelId)){
//                        relationReference = auxMapRelationReferences.get(oldModelId);
//                        _setRelationIdentifier(relationReference.dataModelContainedRelations, 
//                                                relationReference.relationObject, newModelId, relationReference.fieldName);
//                    }
//                }
                
                
                //procesando referencias a propiedades de un objetos
                //que tambien fueron duplicados
                List<ObjectReference> listObjectReferences;
                String newReferenceId;
                for (Iterator<String> it = auxMapObjectReferences.keySet().iterator(); it.hasNext();) {
                    String oldId = it.next();
                    newReferenceId = auxMapIdentifiers.get(oldId);
                    listObjectReferences = auxMapObjectReferences.get(oldId);
                    if(listObjectReferences!=null){
                        for (int j = 0; j < listObjectReferences.size(); j++) {
                            ObjectReference objectReference = listObjectReferences.get(j);
                            _setReferencesIdentifier(oldId,newReferenceId,objectReference.modelObject,objectReference.referencedInformation); 
                        }
                    }
                }

                //procesando informacion para PackageDiagram, con respecto a su
                //listado de identificadores
                if(!auxListPackageDiagrams.isEmpty()){
                    List<String> listNewDiagramChildIds = new ArrayList<>();
                    for (int j = 0; j < auxListPackageDiagrams.size(); j++) {
                        PackageDiagram packageDiagram = auxListPackageDiagrams.get(j);
                        if(packageDiagram.getDiagramChildIds()!=null){
                            for (int k = 0; k < packageDiagram.getDiagramChildIds().size(); k++) {
                                String diagramChildId = packageDiagram.getDiagramChildIds().get(k);
                                newReferenceId = auxMapIdentifiers.get(diagramChildId);
                                if(StringUtils.isNotEmpty(newReferenceId)){
                                    listNewDiagramChildIds.add(newReferenceId);
                                }
                            }
                            packageDiagram.getDiagramChildIds().clear();
                            packageDiagram.getDiagramChildIds().addAll(listNewDiagramChildIds);
                            listNewDiagramChildIds.clear();
                        }
                    }

                }
                
                GacelaMutableTreeNode parent = null;
                List<String> list =  getMapTreeNodeModelObjectReferences().get(modelObjectParentId);

                //TreeContainerBean treeContainerBean = new TreeContainerBean();
                 
                if(list!=null && list.size()>0){
                    
                    parent = getMapTreeNode().get(list.get(0));
                  
                    
                }else{
                    
//                    TreeElement treeElement = this.treeEvenManagerMappingHandler.getTreeElement(modelObjectCloned.getClass().getSimpleName());
//                     
//                    if(treeElement != null){
//                        
//                        TreeElementBelong treeElementBelong = this.treeEvenManagerMappingHandler.getTreeElementBelong(modelObjectCloned.getClass().getSimpleName());
//                        String treeId = null;
//                        if(treeElementBelong!=null){
//                            treeId =  treeElementBelong.getTreeId();
//                        }
//                        
//                        if(StringUtils.isEmpty(treeId)){ 
//                            
//                            parent = (GacelaMutableTreeNode) tree.getModel().getRoot();
//                            //treeContainerBean.setTree(parent);
//                            
//                        }else if ("DATABASE".equals(treeId)){
//                            
//                            parent = (GacelaMutableTreeNode) dbTree.getModel().getRoot();
//                            //treeContainerBean.setDbTree(parent);
//                            //treeContainerBean.setCurrentTreeId("DATABASE");
//                        }
//                         
//                    }                    
                    
                     
                }   
                
               // loadConfiguration(parent, modelObjectCloned,modelObjectParentId);

                //BUSCANDO TODA LA NUEVA INFORMACION GENERADA
//                List<ObjectConfigInfo> auxListObjectConfigInfo = loadObjectConfigurationInfo(modelObjectParentId,idModelObjectCloned);                
//                if(auxListObjectConfigInfo!=null){
//                    listObjectConfigInfo.addAll(auxListObjectConfigInfo);
//                }
                
            }
            
            
            copyPasteResultBean.setAuxMapIdentifiers(auxMapIdentifiers);
            copyPasteResultBean.setListmodelObjectClonedIds(listmodelObjectClonedIds);
            copyPasteResultBean.setListDiagramIds(listDiagramIds);

            //limpiando los mapas para ayudar
            //auxMapIdentifiers.clear();
            auxMapRelationReferences.clear();
            auxMapObjectReferences.clear();
            auxListRelations.clear();
            auxListPackageDiagrams.clear();
            auxMapDiagramElements.clear();
            listDiagramRelationElements.clear();
                
        }
        
        return copyPasteResultBean;
         
        
    }       
    
    
   /**
     * -Se utiliza en el copiar y pegar.
     * -Se duplican todos los elementos del modelo.
     * -Se toma en cuenta las referencias si son a objetos que no
     *  forman parte del copiar-pegar.
     * -Se toma en cuenta las relaciones a objetos que formen parte
     *  del copiar-pegar
     * -Se guarda una combinacion de identificadores viejos y nuevos
     *  para poder actualizar las referencias y relaciones.
     * -Si algun elemento que forme parte del copiar-pegar esta siendo
     *  referenciado o forme parte de una relacion, se cambia el
     *  identificador viejo por el nuevo.
     * -SE GUARDA LA INFORMACION DE RELACION EN EL MODELO
     * -NO SE GUARDA INFORMACION DE OBJETOS  EN EL MODELO, se hace en el procedimiento de copyPasteProcess
     * -NO SE GUARDA NADA EN LOS MAPAS DE CONFIGURACION
     * -IMPORTANTE:Devuelve el objeto clonado,al copyPasteProcess, y este guarda en un listado
     * los objetos principales que fueron clonados, y no sus hijos
     * @param source
     * @param parentId
     * @param oldParentId
     * @param auxMapIdentifiers
     * @param auxMapDiagramElements
     * @param listDiagramIds
     * @param auxMapRelationReferences
     * @param auxMapObjectReferences
     * @param listRelations
     * @param auxListPackageDiagrams
     * @param listDiagramRelationElements
     * @return 
     */
    public Object clone(Object source, String parentId, String oldParentId, Map<String,String> auxMapIdentifiers,
                        Map<String,Object> auxMapRelationReferences,
                        Map<String, List<ObjectReference>> auxMapObjectReferences,
                        List<Object> listRelations,List<PackageDiagram> auxListPackageDiagrams,
                        Map<String,Object> auxMapDiagramElements,List<Object> listDiagramRelationElements,
                        List<String> listDiagramIds) {
      
        if (source != null) {
             
            //buscar identificador viejo y generar el nuevo
            String oldId = (String)ReflectionUtil.invoqueMethdod(source, "getId");
            String newId = null;
            Object target;
            if(StringUtils.isNotEmpty(oldId)){
                
                target = CloneUtil.mapper.map(source, source.getClass());
                
                newId = "_"+target.getClass().getSimpleName().toLowerCase() +  Util.generateId();
                ReflectionUtil.setValue(target, "setId", newId);
                auxMapIdentifiers.put(oldId, newId);
                
                //si lleva identificador del padre se pone tambien
                if(ReflectionUtil.exsitsMethod(target, "getParentId")){
                    ReflectionUtil.setValue(target, "setParentId", parentId);
                }

                //si es un PackageDiagram se guarda para luego arreglar
                //el listado de identificadores de elementos q contiene
                if(target instanceof PackageDiagram){
                    auxListPackageDiagrams.add((PackageDiagram)target);
                }
                
                //verificar que sea un elemento de un diagrama para luego
                //cambiar el id del objeto del modelo al cual referencialistDiagramIds
                //si este objeto del modelo tambien se duplico
                DataModelContainedElement dataModelContaindElement = null;
                
                if(dataModelContaindElement!=null && (dataModelContaindElement.isIsDiagramElement())){
                    //obtener el id objeto del modelo al cual hace referencia 
                    String modelPropertyIdName = dataModelContaindElement.getModelId();
                    String modelPropertyId = (String) ReflectionUtil.invoqueMethdod(target, "get" + Util.firstUpperCase(modelPropertyIdName));
                    auxMapDiagramElements.put(modelPropertyId, target);
                    
                    
                }else if(dataModelContaindElement!=null && (dataModelContaindElement.isIsDiagram())){
                        
                    listDiagramIds.add(newId);

                }else if(StringUtils.isNotEmpty(oldParentId)){
                
                    //ver si es un elemento del diagram de tipo relacion
                    //buscando la configuracion con el padre que debe ser un diagrama
                    //si aparece se inserta en listDiagramRelationElements
                    Object diagramParent = mapModelObject.get(oldParentId);
                    
                    
                }
                
                //buscar en las configuraciones si tiene relaciones para
                //duplicarlas
                Map<String, List<String>> mapRelaciones =  getMapRelationReferences().get(oldId);
                if(mapRelaciones != null){
                    DataModelContainedRelations dataModelContainedRelations ; 
                    RelationInfoBean relationInfoBean;
                    Object modelObjectRelationCloned;
                    Object modelObjectRelation;
                    for (Iterator<String> it = mapRelaciones.keySet().iterator(); it.hasNext();) {
                        String relationClassName = it.next();
                        //se tiene el nombre de la clase de la relacion
                        //y el listado de las relaciones
                        //Se busca las configuraciones la relacion para duplicarla
                        List<String> listRelationIds = mapRelaciones.get(relationClassName);
                        if(listRelationIds!=null){
                            
                            for (int i = 0; i < listRelationIds.size(); i++) {
                                String relationId = listRelationIds.get(i);
                                modelObjectRelation = getMapModelObject().get(relationId);
                                
                                //buscar informacion para un relacion como buscar los campos
                                //de identificdores del cliente y supplier de la relacion
                                dataModelContainedRelations = null;
                                if(modelObjectRelation!=null && dataModelContainedRelations!=null){
                                    
                                    //auxiliar de informacion de estructura de clase de la relacion
                                    relationInfoBean = _getRelationIdentifiers(modelObjectRelation, dataModelContainedRelations);
                                    
                                    //duplicando la relacion si aun no ha sido duplicada
                                    //por la otra parte de la relacion
                                    modelObjectRelationCloned = auxMapRelationReferences.get(relationId);
                                    if(modelObjectRelationCloned==null){
                                        
                                        //clonando la relacion
                                        modelObjectRelationCloned = CloneUtil.clone(modelObjectRelation);
                                        ReflectionUtil.setValue(modelObjectRelationCloned, "setId", "modelassociation_" + Util.generateId());
                                        
                                        //variable auxiliar para luego procesar en los map de referencias
                                        //a todas las relaciones duplicadas
                                        listRelations.add(modelObjectRelationCloned);
                                        
                                        if(relationInfoBean.clientId.equals(oldId)){ 
                                            _setRelationIdentifier(dataModelContainedRelations, modelObjectRelationCloned,newId,
                                                        relationInfoBean.clientPropertyName,true );
                                        }
                                        
                                        if(relationInfoBean.supplierId.equals(oldId)){
                                            _setRelationIdentifier(dataModelContainedRelations, modelObjectRelationCloned,newId,
                                                    relationInfoBean.supplierPropertyName,false);
                                        }
                                        
                                        //guardando la nueva relacion con el id viejo por si el otro objeto
                                        //tambien se duplica
                                        auxMapRelationReferences.put(relationId, modelObjectRelationCloned);
                                        
                                        //GUARDANDOLO LA INFORMACION DE RELACION EN EL MODELO
                                        List list = (List)ReflectionUtil.invoqueMethdod( getGacelaModel(), "get" + relationClassName);
                                        if(list != null){
                                            list.add(modelObjectRelationCloned);
                                        }
                                        
                                    }else{
                                        
                                        if(relationInfoBean.clientId.equals(oldId)){ 
                                            _setRelationIdentifier(dataModelContainedRelations, modelObjectRelationCloned,newId,
                                                    relationInfoBean.clientPropertyName,true );
                                        }
                                        
                                        if(relationInfoBean.supplierId.equals(oldId)){
                                            _setRelationIdentifier(dataModelContainedRelations, modelObjectRelationCloned,newId,
                                                    relationInfoBean.supplierPropertyName,false);
                                        }
                                        
                                    } 
                                }
                                
                            }
                        }
                    }
                }
                 
                                
            }else{
                
                //es un objeto sin id.
                //se decide clonarlo y procesar posibles casos
                //ESTO ES porque al clonar un diagrama las relaciones
                //dentro de diagrams tienen lisado de ModelBoundLine que no
                //son objetos del modelo, pero que hay que dejar clonar tambien
                //sino devuelve null y da error
                target = CloneUtil.mapper.map(source, source.getClass());
                
            }                

            Method[] methods = source.getClass().getMethods();
            String setMethodName;
            for (Method method : methods) {

                if (method.getName().startsWith("get") && method.getReturnType().isAssignableFrom(List.class)) {

                        List listObjects = null;
                        List listSources = null;
                        try {
                            listObjects = (List) method.invoke(target);
                            listSources = (List) method.invoke(source);
                        } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException ex) {
                            Logger.getLogger(ModelInfoHandler.class.getName()).log(Level.SEVERE, null, ex);
                        }
                        if (listObjects != null && listSources != null && listObjects.size() != listSources.size()) {
                            try {

                                for (Object objectSourceFromList : listSources) {
                                    if (objectSourceFromList.getClass().getPackage().getName().equals("java.lang")) {
                                        listObjects.add(objectSourceFromList);
                                    } else {
                                        listObjects.add(clone(objectSourceFromList,newId, oldId,auxMapIdentifiers,
                                            auxMapRelationReferences,auxMapObjectReferences,
                                                listRelations,auxListPackageDiagrams,auxMapDiagramElements,
                                                  listDiagramRelationElements,listDiagramIds));
                                    }
                                }
                            } catch (Exception ex) {
                                Logger.getLogger(ModelInfoHandler.class.getName()).log(Level.SEVERE, null, ex);
                            }
                        }

                }
                if (method.getName().startsWith("is") && method.getReturnType().isAssignableFrom(Boolean.class)) {
                    setMethodName = "set" + method.getName().substring(2, method.getName().length());
                    try {
                        target.getClass().getMethod(setMethodName, Boolean.class).invoke(target, method.invoke(source));
                    } catch (IllegalAccessException | IllegalArgumentException | NoSuchMethodException | SecurityException | InvocationTargetException ex) {
                        Logger.getLogger( ModelInfoHandler.class.getName()).log(Level.SEVERE, null, ex);
                    }
                }
            } 
            
            
             
            return target;

        }
        return null;
    }      
    
    
    /**
     * NOTA SE ASUME QUE ES UN SOLO NODO AL CUAL IR
     * 
     * @param modelOldParentId
     * @param modelNewParentId
     * @param modelId 
     */
    @Override
    public void dragDropProcess(String modelOldParentId, String modelNewParentId, String modelId) {
    
      
        
        
    }
    
    

    /**
     * 
     * @param listModelIds
     * @param modelParentId
     * @return 
     */
    @Override
    public CopyPasteResultBean copyPasteProcessModelProcess(List<String> listModelIds, String modelParentId){
    
       CopyPasteResultBean copyPasteResultBean = copyPasteProcess(listModelIds,modelParentId);
                
//       List<String> list =  getMapTreeNodeModelObjectReferences().get(diagramPanelId);
//    
//       if(list!=null && list.size()>0){
//            GacelaMutableTreeNode gacelaMutableTreeNode = getMapTreeNode().get(list.get(0));
//            if(gacelaMutableTreeNode!=null){
//                copyPasteResultBean = copyPasteProcess(listModelIds, (GacelaMutableTreeNode)gacelaMutableTreeNode.getParent());
//            }
//       }
       
       return copyPasteResultBean;
       
       
    }
    
    
    /**
     * duplica elementos de diagrama y relaciones de diagrama
     * @param diagramPanelId
     * @param mapModelDuplicate
     * @param mapModelRelationDuplicate
     * @return 
     */
//    @Override
//    public List<ObjectConfigInfo> copyPasteDiagramElementsProcess(String diagramPanelId, 
//                                        Map<String, String> mapModelDuplicate, 
//                                            Map<String, String> mapModelRelationDuplicate) {
//        
//        List<ObjectConfigInfo> listObjectConfigInfo = new ArrayList<ObjectConfigInfo>();
//        
//        Map<String,String> mapNewDiagramElement = new HashMap<String, String>();
//        
//        if(mapModelDuplicate != null){
//            
//            for (Iterator<String> it = mapModelDuplicate.keySet().iterator(); it.hasNext();) {
//                
//                String modelId = it.next();
//                String diagramId = mapModelDuplicate.get(modelId);
//                
//                ObjectConfigInfo ObjectConfigInfo = _copyPasteDiagramElementsProcess(diagramPanelId, modelId, diagramId,mapNewDiagramElement,false);
//                listObjectConfigInfo.add(ObjectConfigInfo);
//                 
//            }
//        
//        }
//        
//        
//        if(mapModelRelationDuplicate != null){
//        
//            for (Iterator<String> it = mapModelRelationDuplicate.keySet().iterator(); it.hasNext();) {
//                String modelRelationId = it.next();
//                String diagramRelationId = mapModelRelationDuplicate.get(modelRelationId);
//                
//                ObjectConfigInfo ObjectConfigInfo = _copyPasteDiagramElementsProcess(diagramPanelId, modelRelationId, diagramRelationId,mapNewDiagramElement,true);
//                
//                
//                listObjectConfigInfo.add(ObjectConfigInfo);
//                
//            }
//            
//        }
//        
//        return listObjectConfigInfo;
//        
//    }    
    
    /**
     * buscando si tiene informacion de referencias
     * se guarda esta informacion para al finalizar
     * saber si tiene que cambiarlas por un id nuevo
     * 
     * @param modelObject
     * @param modelObjectCloned
     * @param listReferencedInformation
     * @param mapObjectReferences 
     */
    protected void referencesByCloneProcess(Object modelObject, Object modelObjectCloned, 
                                            List<ReferencedInformation> listReferencedInformation, 
                                                Map<String, List<ObjectReference>> mapObjectReferences){
      
        //verificar si tiene configuracion de referencias 
        if(listReferencedInformation!=null && 
                !listReferencedInformation.isEmpty()){

            //chequear que este referenciado
            boolean estaReferenciado;
            String referenceId;
            for (int i = 0; i < listReferencedInformation.size(); i++) {
                ReferencedInformation referencedInformation = listReferencedInformation.get(i);

                //Si tiene chequeo de referencias no es un listado.
                //Se determina que los listados no llevan
                //chequeo de referencia, porque se asume que el listado es homogeneo.
                //por lo tanto si lleva chequeo de referencia entonces es un atributo
                if(referencedInformation.isReferencesCheckField()){

                    estaReferenciado = (Boolean)ReflectionUtil.invoqueMethdod(modelObject, "is" + Util.firstUpperCase(referencedInformation.getPropertyName()) + "Referenced"); 

                    if(estaReferenciado){

                        //buscar informacion de referencia, el id del objeto al cual hace referencia 
                        referenceId = (String)ReflectionUtil.invoqueMethdod(modelObject,"get" + Util.firstUpperCase(referencedInformation.getPropertyName()));
                        if(!StringUtils.isEmpty(referenceId)){
                           //guardar la informacion de referencia 
                           if(!mapObjectReferences.containsKey(referenceId)){
                               mapObjectReferences.put(referenceId, new ArrayList<>());
                           }

                           ObjectReference objectReference = new ObjectReference();
                           objectReference.modelObject = modelObjectCloned;
                           objectReference.referencedInformation = referencedInformation; 
                           mapObjectReferences.get(referenceId).add(objectReference);
                        }
                    }

                }else{

                    //aqui si se chequea que sea si es listado o es un atribut
                    //si tienen valores entonces entonces esa referenciado
                    //automaticamente
                    //el valor en referenceId, es el de los objetos del modelo
                    //que estan siendo usados por el objeto con identificador id
                    if("list".equals(referencedInformation.getType())){

                        List list = (List)ReflectionUtil.invoqueMethdod(modelObject,"get" + Util.firstUpperCase(referencedInformation.getPropertyName()));
                        if(list != null){
                            for (int j = 0; j < list.size(); j++) {
                                referenceId = (String)list.get(j);
                                if(!StringUtils.isEmpty(referenceId)){

                                   if(!mapObjectReferences.containsKey(referenceId)){
                                       mapObjectReferences.put(referenceId, new ArrayList<>());
                                   }

                                   ObjectReference objectReference = new ObjectReference();
                                   objectReference.modelObject = modelObjectCloned;
                                   objectReference.referencedInformation = referencedInformation; 
                                   mapObjectReferences.get(referenceId).add(objectReference); 
                                }
                            }
                        }

                    }else if("attribute".equals(referencedInformation.getType())){

                        //buscar informacion de referencia, el id del objeto al cual hace referencia 
                        referenceId = (String)ReflectionUtil.invoqueMethdod(modelObject,"get" + Util.firstUpperCase(referencedInformation.getPropertyName()));
                        if(!StringUtils.isEmpty(referenceId)){
                           if(!mapObjectReferences.containsKey(referenceId)){
                               mapObjectReferences.put(referenceId, new ArrayList<>());
                           }

                           ObjectReference objectReference = new ObjectReference();
                           objectReference.modelObject = modelObjectCloned;
                           objectReference.referencedInformation = referencedInformation; 
                           mapObjectReferences.get(referenceId).add(objectReference); 
                        }

                    }
                } 

            }
        }    
   
    }        
    
    /**
     * Elimina la informacion de configuracion de un objeto en
     * el modelo y actualiza el arbol
     * 
     * NOTA:Aqui no se trabaja directamente con los diagramas abiertos
     * @par am listObjectConfigurationInfo 
     */
//    @Override
//    public void removeObjectConfigurationInfo(List<ObjectConfigInfo> listObjectConfigInfo, DefaultTreeModel treeModel){
//       
//        if(listObjectConfigInfo!=null){
//            
//            for (int i = 0; i < listObjectConfigInfo.size(); i++) {
//                
//                ObjectConfigInfo objectConfigInfo = listObjectConfigInfo.get(i);
//                
//                //relaciones de un objeto del modelo que no es una relacion
//                if(objectConfigInfo.getMapRelationReferences()!=null){
//                
//                    for (Iterator<String> it = objectConfigInfo.getMapRelationReferences().keySet().iterator(); it.hasNext();) {
//                        String modelId = it.next();
//                        
//                        Map<String, List<String>> auxMapRelacionesPorTipo = objectConfigInfo.getMapRelationReferences().get(modelId); 
//                        
//                        //insertandolo el mapa de relaciones
//                        if(auxMapRelacionesPorTipo!=null){
//                            mapModelObjectRelationReferences.remove(modelId);
//
//
//                            for (Iterator<String> it1 = auxMapRelacionesPorTipo.keySet().iterator(); it.hasNext();) {
//                                String relationClassName = it1.next();
//                                //listado de identificadores de relaciones para un tipo de relacion
//                                //contenida para el objeto del modelo que se esa procesando
//                                List<String> listRelationsId = auxMapRelacionesPorTipo.get(relationClassName);
//                                if(listRelationsId!=null){ 
//                                    //buscando el listado de relaciones en GacelaModel
//                                    List list = (List)ReflectionUtil.invoqueMethdod(getGacelaModel(),"get" + Util.firstUpperCase(relationClassName));
//                                    if(list!=null){
//                                        //listado de identificadres de relaciones a insertar nuevamente
//                                        for (int j = 0; j < listRelationsId.size(); j++) {
//                                            String relationId = listRelationsId.get(j);
//                                            Object relationModelObject = mapModelObject.get(relationId);
//                                            list.remove(relationModelObject);
//                                        }
//                                    }
//                                }
//                            }
//                        }
//                    }
//                }
//                
//                //relaciones en los nodos de los arboles, id de la relacion->nodos
//                if(objectConfigInfo.getMapRelationReferencesTreeNode()!=null){
//                    for (Iterator<String> it = objectConfigInfo.getMapRelationReferencesTreeNode().keySet().iterator(); it.hasNext();) {
//                        String relationId = it.next();
//                        //borrando relaciones del arbol
//                        TreeNodeRelationReferences treeNodeRelationReferences = mapRelationReferencesTreeNode.get(relationId);
//                        if(treeNodeRelationReferences!=null){
//
//                            //eliminandolo del nodo padre
//                            treeNodeRelationReferences.treeNodeReferences1.childTreeNode.removeFromParent();
//                            treeNodeRelationReferences.treeNodeReferences2.childTreeNode.removeFromParent();
//
//                            //quitando la referencia del mapa
//                            mapRelationReferencesTreeNode.remove(relationId);
//
//                             
//                        }
//                    }
//                }    
//                    
//                //referencia a objetos por su id en otros nodos
//                //Idobjetoreferenciado->IdObjectoContenedorReferencia->Informacion de referencia
//                if(objectConfigInfo.getMapObjectPropertyReferences()!=null){
//                    
//                    for (Iterator<String> it = objectConfigInfo.getMapObjectPropertyReferences().keySet().iterator(); it.hasNext();) {
//                        
//                        String objectReferencedId = it.next();
//                        Map<String,List<ReferencedInformation>> auxMapReferencias = objectConfigInfo.getMapObjectPropertyReferences().get(objectReferencedId);
//                        if(auxMapReferencias!=null){
//                            for (Iterator<String> it1 = auxMapReferencias.keySet().iterator(); it.hasNext();) {
//                                String auxModelId = it1.next();
//                                 Object auxModelObject = mapModelObject.get(auxModelId);
//                                 if(auxModelObject!=null){
//                                     List<ReferencedInformation> auxReferencedInfo = auxMapReferencias.get(auxModelId);
//                                     if(auxReferencedInfo!=null){
//                                         for (int j = 0; j < auxReferencedInfo.size();j++) {
//                                             ReferencedInformation referencedInformation = auxReferencedInfo.get(j);
//                                             //pone a null la informacion de referencia, o la borra de un listado
//                                             _setReferencesIdentifier(objectReferencedId, null, auxModelObject, referencedInformation);
//                                         }
//                                     }
//                                 }
//                            }
//                            //quitando en el mapa
//                            mapModelObjectPropertyReferences.remove(objectReferencedId);
//                        }
//                          
//                        
//                    }                
//                
//                }
//                
//                //referencia en los diagramas
//                if(objectConfigInfo.getMapObjectReferencesDiagram()!=null ){
//                    
//                    //identificador del objeto del modelo que tiene referencias
//                    //en diagramas
//                    for (Iterator<String> it = objectConfigInfo.getMapObjectReferencesDiagram().keySet().iterator(); it.hasNext();) {
//                        
//                        String modelId = it.next();
//                        
//                        Map<String,List<String>> auxMapDiagramRef = mapModelObjectReferencesDiagram.get(modelId);
//                        if(auxMapDiagramRef!=null){
//                            //se itera por cada diagrama
//                            for (Iterator<String> it1 = auxMapDiagramRef.keySet().iterator(); it.hasNext();){
//                                String diagramId = it1.next();
//                                //buscar el diagrama
//                                Object modelDiagram = mapModelObject.get(diagramId);
//                                if(modelDiagram!=null){
//                                    //buscar los elementos del diagrama que estan referenciados en el
//                                    List<String> listDiagramElements = auxMapDiagramRef.get(diagramId);
//                                    if(listDiagramElements!=null){
//                                        for (int j = 0; j < listDiagramElements.size(); i++) {
//                                            String modelDiagramId = listDiagramElements.get(j);
//                                            removeFromParent(diagramId, modelDiagramId);
//                                        }
//                                    }
//                                }
//                            }
//                            
//                            //quitando  la configuracion
//                            mapModelObjectReferencesDiagram.remove(modelId);
//
//                        }
//                    }
//                    
//                }                
//                
//                //quitando las referencias en los nodos del arbol.
//                //si tiene nodo es un nodo principal a eliminar tambien
//                //del modelo
//                TreeNodeReferences treeNodeReferences = objectConfigInfo.getTreeNodeReferences();
//                if(treeNodeReferences!=null && treeNodeReferences.childTreeNode!=null &&
//                        treeNodeReferences.parentTreeNode!=null){
//                   
//                    //treeNodeReferences.parentTreeNode.remove(treeNodeReferences.childTreeNode);
//                   //treeNodeReferences.childTreeNode.removeFromParent();
//                   treeModel.removeNodeFromParent(treeNodeReferences.childTreeNode);
//                   String parentId = treeNodeReferences.parentTreeNode.getId();
//                   String childId = treeNodeReferences.childTreeNode.getId();
//                   removeFromParent(parentId, childId);
//                }
//                
//                
//            }
//        }
//    
//    }    
     
     
    @Override
    public  void cleanAll(){      
        this.gacelaModel = null; 
        
        this.mapModelObject.clear();
        this.mapModelObjectRelationReferences.clear(); 
        this.mapModelObjectPropertyReferences.clear(); 
        this.mapModelObjectReferencesDiagram.clear();
    }      
 
 
    @Override
    public Map<String, Object> getMapModelObject() {
        return mapModelObject;
    }

    public void setMapModelObject(Map<String, Object> mapModelObject) {
        this.mapModelObject = mapModelObject;
    }

    public Map<String, Map<String,List<ReferencedInformation>>> getMapObjectPropertyReferences() {
        return mapModelObjectPropertyReferences;
    }

    public void setMapObjectPropertyReferences(Map<String, Map<String,List<ReferencedInformation>>> mapObjectPropertyReferences) {
        this.mapModelObjectPropertyReferences = mapObjectPropertyReferences;
    }

    public Map<String, Map<String, List<String>>> getMapRelationReferences() {
        return mapModelObjectRelationReferences;
    }

    public void setMapRelationReferences(Map<String, Map<String, List<String>>> mapRelationReferences) {
        this.mapModelObjectRelationReferences = mapRelationReferences;
    }

    @Override
    public Map<String, List<String>> getMapTreeNodeModelObjectReferences() {
        return null;
    }

    public void setMapTreeNodeModelObjectReferences(Map<String, List<String>> mapTreeNodeModelObjectReferences) {
       
    }

    @Override
    public  Map<String,Map<String,List<String>>> getMapModelObjectReferencesDiagram() {
        return mapModelObjectReferencesDiagram;
    }

    @Override
    public Map<String, GacelaMutableTreeNode> getMapTreeNode() {
        return null;
    }

    @Override
    public Object newInstance(Class modelObjectClass) {
        Object ob = ReflectionUtil.createInstance(modelObjectClass);
        
        String id = modelObjectClass.getSimpleName().toLowerCase() + "_" + Util.generateId() ;
        ReflectionUtil.setValue(ob, "setId", id);
        
        return ob;
        
    }
//
//    /**
//     * Dado el identificador padre de una clase, buscar su verdado identificador
//     * de nodo.
//     * Se busca por si lleva separador, encontrarlo en la configuracion de nodos
//     * del arbol
//     * @param modelParentId
//     * @param voClassName
//     * @return 
//     */
//    private String getRealTreeNodeParentToChildId(String modelParentId, String voClassName) {
//        
//        Object modelObject = mapModelObject.get(modelParentId);
//        String treeNodeParentId = null;
//        if(modelObject!=null){
//            String parentClassName = modelObject.getClass().getSimpleName();
//            String childClassName  =  voClassName.substring(0,voClassName.length()-2);
//            GacelaMutableTreeNode realParentTreeNode = getRealTreeNodeParentToChild(modelParentId, parentClassName, childClassName);
//            if(realParentTreeNode!=null){
//            
//            }
//        }
//        return treeNodeParentId;
//        
//    }
    
    /**
     * dado un identificador de objeto del modelo y su tipo, se busca
     * si esta mapeado en el arbol, si existe el nodo, buscar en las 
     * configuracion esi para la clase childClassname tiee separador, si
     * tiee separador se busca ese separador dentro del nodo padre(no se
     * busca en el mapeo porque los separadores no se incluyen en el mapeo)
     * @param modelParentId
     * @param parentClassName
     * @param childClassName
     * @return 
     */
     private GacelaMutableTreeNode getRealTreeNodeParentToChild(String modelParentId, String parentClassName, 
                                                                    String childClassName, String treeBelongId) {
      
       
        return null;
        
    }

 
     


    /**
     * 
     * @param treeNode
     * @return 
     */
    private String getTreeNodeParentId(GacelaMutableTreeNode treeNode ) {
        
        String parentId = null;
        GacelaMutableTreeNode treeNodeParent =(GacelaMutableTreeNode) treeNode.getParent();
        if(treeNodeParent!=null){
            if(treeNodeParent.isModel()){
                parentId = treeNodeParent.getTreeNodeId();
            }else{
                parentId = getTreeNodeParentId(treeNodeParent);  
            }
        }
        
        return parentId;
    }
   
    
    @Override
    public List  getAllElementBySimpleClassName(String classTypeName){
        
        List  list = new ArrayList();
    
        for (Iterator<String> it = getMapModelObject().keySet().iterator(); it.hasNext();) {
            String modelObjectId = it.next();
            Object modelObject = getMapModelObject().get(modelObjectId);
            if(modelObject.getClass().getSimpleName().equals(classTypeName) &&
                    !listRemovedElements.contains(modelObjectId)){ 
                list.add(modelObject);
            }
        }
        
        return list;
        
    }  
    
    
    @Override
    public List  search(String text, String classTypeName){
        
        List  list = new ArrayList();
    
        for (Iterator<String> it = getMapModelObject().keySet().iterator(); it.hasNext();) {
            String modelObjectId = it.next();
            Object modelObject = getMapModelObject().get(modelObjectId);
            String name = (String)ReflectionUtil.invoqueMethdod(modelObject, "getName");
            if(modelObject.getClass().getSimpleName().equals(classTypeName) &&
                    !listRemovedElements.contains(modelObjectId) &&
                    (StringUtils.isNotEmpty(name) && name.toLowerCase().startsWith(text.toLowerCase()))){ 
                list.add(modelObject);
            }
        }
        
        return list;
        
    }       
         
    
    
     @Override
    public List  getAllElementByClassName(String classTypeName){
        
        List  list = new ArrayList();
    
        for (Iterator<String> it = getMapModelObject().keySet().iterator(); it.hasNext();) {
            String modelObjectId = it.next();
            Object modelObject = getMapModelObject().get(modelObjectId);
            if(modelObject.getClass().getName().equals(classTypeName)&&
                    !listRemovedElements.contains(modelObjectId)){ 
                list.add(modelObject);
            }
        }
        
        return list;
        
    }       
    
    
    @Override
    public LogicRemoveList  getAllElementByStereotype(String stereotypeId){
        
        LogicRemoveList  list = new LogicRemoveList();
    
       
        
        return list;
        
    }
    
     
    @Override
    public LogicRemoveList  getAllElementByStereotype(String stereotypeId, String simpleName){
        
        LogicRemoveList  list = new LogicRemoveList();
    
        for (Iterator<String> it = getMapModelObject().keySet().iterator(); it.hasNext();) {
            String modelObjectId = it.next();
            if(!listRemovedElements.contains(modelObjectId)){
                Object modelObject = getMapModelObject().get(modelObjectId);
                if(modelObject!=null && modelObject.getClass().getSimpleName().equals(simpleName)){
                    List<String> listStereotypesIds = (List<String>)ReflectionUtil.invoqueMethdod(modelObject, "getStereotypeIds");
                    if(listStereotypesIds!=null && listStereotypesIds.contains(stereotypeId) ){
                      
                    }
                }
            }
        }
        
        return list;
        
    }    
    

    /**
     *  1.INFORMACION DE REFERENCIA
     *   1.1 De otros objetos a este
     *   1.2 De este objeto en propiedades haciendo referencia a otros
     * 
     *  2. RELACIONES
     *     POR CADA RELACION:
     *      2.1 sus referencias en diagramas
     *      2.2 sus referencias en arboles
     * 
     *  3.REFERENCIAS EN DIAGRAMAS
     * 
     *  4.REFERENCIA EN LOS ARBOLES
     * 
     * Se utiliza cuando se desea obtener toda
     * la informacion de configuracion de un
     * objeto del modelo o relacion
     * @param parentId
     * @param modelObject
     * @return 
     */
    public ObjectConfigInfo getObjectConfInfo(String parentId, Object modelObject) {
        
        String modelId = (String)ReflectionUtil.invoqueMethdod(modelObject, "getId"); 
        ObjectConfigInfo objectConfigInfo =  new ObjectConfigInfo(parentId, modelId, null);
        
         
         
        return objectConfigInfo;
        
    }  
    
    

    /**
     * 
     * Sobre escribe las configuraciones de objetos del modelo(objetos y relaciones),
     * NO de la informacion del objeto del modelo.
     * Vuelve  a poner la informacion de configuracion de un objeto en
     * el modelo y actualiza el arbol
     * 
     *  1.INFORMACION DE REFERENCIA
     *   1.1 De otros objetos a este
     *   1.2 De este objeto en propiedades haciendo referencia a otros
     *  3.REFERENCIAS EN DIAGRAMAS
     *  4.REFERENCIA EN LOS ARBOLES
     *  2. RELACIONES que internamente incluye referencias en diagramas
     * 
     * SE USA EN EL ACUALIZAR
     * NOTA:Aqui no se trabaja directamente con los diagramas abiertos
     * @param objectConfigInfo
     * @param reUpdate
     */
    @Override
    public void reWriteUpdate(ObjectConfigInfo objectConfigInfo, boolean reUpdate){
        
        if(objectConfigInfo != null){ 
             
            //BUSCANDO OBJETO DEL MODELO  
            Object modelObject = mapModelObject.get(objectConfigInfo.getModelId());
            
            //SI ES UN OBJETO DEL MODELO
            if(modelObject != null){
                
                
                if(objectConfigInfo.isUpdateAction()){
                    //actualizando valores de atributos
                    Map<String, Object> mapValueAdd;
                    Map<String, Object> mapValueRemove;

                    
                    
                    //SIMPLE ATTRIBUTE
                    if(reUpdate){
                        mapValueAdd =    objectConfigInfo.getAttributesSimple(true);
                        mapValueRemove = objectConfigInfo.getAttributesSimple(false);
                    }else{
                        mapValueAdd =    objectConfigInfo.getAttributesSimple(false);
                        mapValueRemove = objectConfigInfo.getAttributesSimple(true);
                    }                
                    
                    if(mapValueAdd!=null){
                        for (Iterator<String> it = mapValueAdd.keySet().iterator(); it.hasNext();) {
                            String attributeName = it.next();
                            Object value = mapValueAdd.get(attributeName);
                            ReflectionUtil.setAttributeValue(modelObject,attributeName,value);
                        }
                    }
                    
                    
                    //LISTAS JAVA LANG SIMPLES, se pone toda la lista
                    if(reUpdate){
                        mapValueAdd =    objectConfigInfo.getAttributesSimpleList(true);
                        mapValueRemove = objectConfigInfo.getAttributesSimpleList(false);
                    }else{
                        mapValueAdd =    objectConfigInfo.getAttributesSimpleList(false);
                        mapValueRemove = objectConfigInfo.getAttributesSimpleList(true);
                    }                      
                
                    if(mapValueAdd!=null){
                        for (Iterator<String> it = mapValueAdd.keySet().iterator(); it.hasNext();) {
                            String attributeName = it.next();
                            List listValues = (List) mapValueAdd.get(attributeName);
                            ReflectionUtil.setAttributeValue(modelObject,attributeName,listValues);
                        }
                    }
                    
    
                
                    //LISTAS OBJETOS SIMPLES
                    if(reUpdate){
                        mapValueAdd =    objectConfigInfo.getAttributesObjectList(true);
                        mapValueRemove = objectConfigInfo.getAttributesObjectList(false);
                    }else{
                        mapValueAdd =    objectConfigInfo.getAttributesObjectList(false);
                        mapValueRemove = objectConfigInfo.getAttributesObjectList(true);
                    }
                    
                    if(mapValueRemove != null){

                        for (Iterator<String> it = mapValueRemove.keySet().iterator(); it.hasNext();) {
                            String attributeName = it.next();
                            List listToAdd = (List)mapValueRemove.get(attributeName);
                            if(listToAdd!=null && listToAdd.size()>0){
                                List list = (List)ReflectionUtil.invoqueMethdod(modelObject,"get" + Util.firstUpperCase(attributeName));
                                if(list!=null){
                                    for (int i = 0; i < listToAdd.size(); i++) {
                                        Object object = listToAdd.get(i);
                                        list.add(object);
                                    }
                                }   
                            }  
                        }

                    }
                
                    if(mapValueAdd != null){

                        for (Iterator<String> it = mapValueAdd.keySet().iterator(); it.hasNext();) {
                            String attributeName = it.next();
                            List listToAdd = (List)mapValueAdd.get(attributeName);
                            if(listToAdd!=null && listToAdd.size()>0){
                                List list = (List)ReflectionUtil.invoqueMethdod(modelObject,"get" + Util.firstUpperCase(attributeName));
                                if(list!=null){
                                    for (int i = 0; i < listToAdd.size(); i++) {
                                        Object object = listToAdd.get(i);
                                        list.add(object);
                                    }
                                }   
                            }  
                        }

                    }
                 
             
                    //REFERENCIAS
                    Map<String,List<ReferencedInformation>> mapInsertReferences = null;
                    Map<String,List<ReferencedInformation>> mapRemoveReferences = null;
                    if(reUpdate){
                        mapInsertReferences = objectConfigInfo.getMapNewReferences();
                        mapRemoveReferences = objectConfigInfo.getMapOldReferences();
                    }else{
                        mapRemoveReferences = objectConfigInfo.getMapNewReferences();
                        mapInsertReferences = objectConfigInfo.getMapOldReferences();
                    } 

                    if(mapRemoveReferences!=null){
                        for (Iterator<String> it = mapRemoveReferences.keySet().iterator(); it.hasNext();) {
                            String referenceId = it.next();
                            List<ReferencedInformation>  listReferencesInformation = mapRemoveReferences.get(referenceId);
                            if(listReferencesInformation!=null){
                                for (int i = 0; i < listReferencesInformation.size(); i++) {
                                    ReferencedInformation referencedInformation = listReferencesInformation.get(i);
                                    _update_removeRerferencesFromMap(referenceId, objectConfigInfo.getModelId(),referencedInformation.getPropertyName());
                                }
                            }
                        }
                    }
                    if(mapInsertReferences!=null){
                        for (Iterator<String> it = mapInsertReferences.keySet().iterator(); it.hasNext();) {
                            String referenceId = it.next();
                            List<ReferencedInformation>  listReferencesInformation = mapInsertReferences.get(referenceId);
                            if(listReferencesInformation!=null){
                                for (int i = 0; i < listReferencesInformation.size(); i++) {
                                    ReferencedInformation referencedInformation = listReferencesInformation.get(i);
                                     _setMapObjectReferences(referenceId, objectConfigInfo.getModelId(), referencedInformation);
                                }
                            }
                        }
                    }
                    
                    //refrescar el arbol
                    refreshTreeNodeStructure(objectConfigInfo.getModelId());
                
                }else if(objectConfigInfo.isNewAction()){
                
                    if(reUpdate){
                        saveObjectConfigurationInfo(objectConfigInfo);
                    }else{
                        removeObjectConfigurationInfo(objectConfigInfo);
                    }
                
                }else if(objectConfigInfo.isDeleteAction()){
                   if(reUpdate){
                        removeObjectConfigurationInfo(objectConfigInfo);
                    }else{
                        saveObjectConfigurationInfo(objectConfigInfo);
                    } 
                }
                
                
                if(objectConfigInfo.getListObjectConfigInfoChild()!=null){
                    for (int i = 0; i < objectConfigInfo.getListObjectConfigInfoChild().size(); i++) {
                        ObjectConfigInfo objectConfigInfo1 = objectConfigInfo.getListObjectConfigInfoChild().get(i);
                         reWriteUpdate(objectConfigInfo1, reUpdate);
                    }
                }
                
            }
                         
                    
       }
    
    }    
    
    /**
     * 
     * @param modelId 
     */
    private Map<String,List<String>> _duplicate_Diagrams_References(String modelId){
        
        Map<String,List<String>> mapReferencesDiagramAux = null;
        Map<String, List<String>> mapReferencesDiagram = mapModelObjectReferencesDiagram.get(modelId);
        if(mapReferencesDiagram!=null){
            mapReferencesDiagramAux = new HashMap<>();
            Iterator iterator = mapReferencesDiagram.keySet().iterator();
            while (iterator.hasNext()) {                
                String diagramId = (String)iterator.next();
                mapReferencesDiagramAux.put(diagramId, new ArrayList(mapReferencesDiagram.get(diagramId)));
            }
        } 
        
        return mapReferencesDiagramAux;
    
    }
    
    
    /**
     * qse quita el y a sus hijos del mapTreeNode, para no tener esas referncias
     * por justo
     * @param childTreeNode 
     */
//    private void _removeFromMapTreeNode(GacelaMutableTreeNode childTreeNode) {
//        
//        mapTreeNode.remove(childTreeNode.getTreeNodeId());
//        
//        Enumeration enumeration = childTreeNode.children();
//        while (enumeration.hasMoreElements()) {
//           GacelaMutableTreeNode gacelaMutableTreeNode = (GacelaMutableTreeNode)enumeration.nextElement();
//            
//           mapTreeNode.remove(gacelaMutableTreeNode.getTreeNodeId());
//           _removeFromMapTreeNode(gacelaMutableTreeNode);
//           
//        }
//                            
//    }
    
    /**
     * volver a insertar el nodo en el mapa de nodos
     * @param childTreeNode 
     */
//    private void _insertFromMapTreeNode(GacelaMutableTreeNode childTreeNode) {
//        
//        mapTreeNode.put(childTreeNode.getTreeNodeId(),childTreeNode);
//        
//        Enumeration enumeration  = childTreeNode.children();
//        while (enumeration.hasMoreElements()) {
//           GacelaMutableTreeNode gacelaMutableTreeNode = (GacelaMutableTreeNode)enumeration.nextElement();
//            
//           mapTreeNode.put(gacelaMutableTreeNode.getTreeNodeId(),gacelaMutableTreeNode);
//           _insertFromMapTreeNode(gacelaMutableTreeNode);
//           
//        }
//                            
//    }    

    /**
     * 1-Para el elemento del modelo se busc el listado que hace referencia a los
     *   identificadores de los nodos del arbol.
     * 2- se busca el nodo, se guarda en objectConfigInfo 
     * 3-si tiene padre se elimina del padre
     * 4-se elimiina de la configuracion de referencia del arbol
     * 
     * @param parentTreeNode
     * @param modelId 
     */
    private void _remove_All_FromReferencesTreeNode(ObjectConfigInfo objectConfigInfo, String modelId){
       
       

    }
    
    
    private void _remove_FromReferencesTreeNode(ObjectConfigInfo objectConfigInfo,String modelId, String treeNodeId){
    
          
    
    }

    
    /**
     * Adicionando referencias que hacen propiedades de 
     * modelObject a otros objetos
     * @param modelId
     * @param modelObject 
     */
    private void _add_Own_Properties_References(String modelId, Object modelObject,
            Map<String,Map<String,List<ReferencedInformation>>> mapModelObjectPropertyReferences1) {
         
    }

    
    /**
     * Dado un id del modelo, una informacion de referencia,
     * se buscan todos los id de objetos a los cualese se hace
     * referencia
     * @param modelId
     * @param referencedInformation
     * @param mapReferences
     * @return 
     */
    private List<String> _getReferensIds(String modelId, ReferencedInformation referencedInformation, Map<String, Map<String, List<ReferencedInformation>>> mapReferences) {
       List<String> listReferencesIds = new ArrayList<>();
       
       //mapa de referencias
       if(mapReferences!=null){
           mapReferences.keySet().forEach((referenceId) -> {
               //referencias al objeto con id referenceId
               Map<String, List<ReferencedInformation>> mapRefInfo =  mapReferences.get(referenceId);
               if (mapRefInfo!=null) {
                   //referencias de modelId a referenceId
                   List<ReferencedInformation> listReferences =  mapRefInfo.get(modelId);
                   if (listReferences!=null) {
                       for (int i = 0; i < listReferences.size(); i++) {
                           ReferencedInformation referencedInformation1 = listReferences.get(i);
                           
                           //inserar si esta referenciado
                           if(referencedInformation.getPropertyName().equals(referencedInformation1.getPropertyName())){
                               listReferencesIds.add(referenceId);
                           }
                       }
                   }
               }
           });
       }
       
       return listReferencesIds;
    }

    /**
     * 
     * @param objectConfigInfo
     * @param modelId 
     */
    private void _removeObjectConfigurationInfo_DiagramReferences(ObjectConfigInfo objectConfigInfo ) {
        
        if(objectConfigInfo.getMapObjectReferencesDiagram()!=null ){

            //identificador del objeto del modelo que tiene referencias
            //en diagramas
            for (Iterator<String> it = objectConfigInfo.getMapObjectReferencesDiagram().keySet().iterator(); it.hasNext();) {

                String modelId = it.next();

                Map<String,List<String>> auxMapDiagramRef = objectConfigInfo.getMapObjectReferencesDiagram().get(modelId);
                if(auxMapDiagramRef!=null){
                    //se itera por cada diagrama
                    for (Iterator<String> it1 = auxMapDiagramRef.keySet().iterator(); it1.hasNext();){
                        String diagramId = it1.next(); 
                        //buscar los elementos del diagrama que estan referenciados en el
                        List<String> listDiagramElements = auxMapDiagramRef.get(diagramId);
                        if(listDiagramElements!=null){
                            for (int j = 0; j < listDiagramElements.size(); j++) {
                                String modelDiagramId = listDiagramElements.get(j);
                                removeFromParent(diagramId, modelDiagramId);
                            }
                        }
                        
                    }

                    //quitando  la configuracion
                    mapModelObjectReferencesDiagram.remove(modelId);

                }
            }
        }
    }

    /**
     * se ultiliza en el eliminar usando objectCofig.
     * elimina nuevamente de un objeto si alguna de sus
     * propiedaes estan referenciadas
     * @param modelObject
     * @param dataModelContaindElement 
     */
    private void _remove_All_Own_object_properties_references(Object modelObject,String modelId, DataModelContainedElement dataModelContaindElement) {
        
        List<ReferencedInformation> listReferencedInformation = dataModelContaindElement.getReferencedInformation();
        if(listReferencedInformation!=null && !listReferencedInformation.isEmpty()){

            //chequear que este referenciado
            boolean estaReferenciado;
            String referenceId;
            for (int i = 0; i < listReferencedInformation.size(); i++) {
                ReferencedInformation referencedInformation = listReferencedInformation.get(i);

                //Si tiene chequeo de referencias no es un listado.
                //Se determina que los listados no llevan
                //chequeo de referencia, porque se asume que el listado es homogeneo.
                //por lo tanto si lleva chequeo de referencia entonces es un atributo
                if(referencedInformation.isReferencesCheckField()){ 
                    estaReferenciado = (Boolean)ReflectionUtil.invoqueMethdod(modelObject, "is" + Util.firstUpperCase(referencedInformation.getPropertyName()) + "Referenced");  
                    if(estaReferenciado){
                        //buscar informacion de referencia, el id del objeto al cual hace referencia 
                        referenceId = (String)ReflectionUtil.invoqueMethdod(modelObject,"get" + Util.firstUpperCase(referencedInformation.getPropertyName()));
                        if(!StringUtils.isEmpty(referenceId)){
                            mapModelObjectPropertyReferences.get(referenceId).remove(modelId); 
                        }
                    }                   
                }
            }
        }
    }

    /**
     * 
     * @param modelId
     * @param diagramId
     * @param diagramElementId
     * @param insertConfiguration 
     */
    @Override
    public void updateDiagramElementMapConfiguration(String modelId, String diagramId, 
            String diagramElementId, boolean insertConfiguration) {
        
        if(insertConfiguration){
            
            Map<String, List<String>> map = getMapModelObjectReferencesDiagram().get(modelId);
            if(map==null){
                map = new HashMap<>();
                map.put(diagramId, new ArrayList<>());
                getMapModelObjectReferencesDiagram().put(modelId, map);
            
            }else{
                if(!map.containsKey(diagramId)){
                    map.put(diagramId, new ArrayList<>());
                }
            }
            
            map.get(diagramId).add(diagramElementId);
             
        
            insertInParent(diagramId, diagramElementId);
        
        }else{
        
            Map<String, List<String>> map = getMapModelObjectReferencesDiagram().get(modelId);
            if(map!=null){
                List list = map.get(diagramId);
                if(list!=null){
                    list.remove(diagramElementId);
                }
            }
            
            removeFromParent(diagramId, diagramElementId);
            
        }
        
    } 
    
    
    /**
     * 
     * @param modelId
     * @return 
     */
    @Override
    public int diagramReferencesCount(String modelId) {
        
        int returnCount=0;
          

        Map<String,List<String>> auxMapDiagramRef = mapModelObjectReferencesDiagram.get(modelId);
        if(auxMapDiagramRef!=null){
            //se itera por cada diagrama
            for (Iterator<String> it1 = auxMapDiagramRef.keySet().iterator(); it1.hasNext();){
                String diagramId = it1.next(); 
                //buscar los elementos del diagrama que estan referenciados en el
                List<String> listDiagramElements = auxMapDiagramRef.get(diagramId);
                if(listDiagramElements!=null){
                      returnCount+=listDiagramElements.size();
                } 
            } 
        }
        
        return returnCount;
             
         
    }    
    
    
   

  

    
    /**
     * cdo se guardan solo las referencias a diagramas.
     * Util cuando se eliminan y  luego se quieren recuperar elementos de diagrma de un panel
     * @param objectConfigInfo 
     */
    protected void _save_diagram_configuration_references(ObjectConfigInfo objectConfigInfo) {
        
        if(objectConfigInfo.getMapObjectReferencesDiagram()!=null){

            for (Iterator<String> it = objectConfigInfo.getMapObjectReferencesDiagram().keySet().iterator(); it.hasNext();) {

                String externalModelId = it.next();

                if(!mapModelObjectReferencesDiagram.containsKey(externalModelId)){
                    HashMap<String,List<String>> auxMap = new HashMap<>();
                    //id=identificador del diagrama
                    //modelPropertyIdValue=identificador del objeto del modelo
                    mapModelObjectReferencesDiagram.put(externalModelId, auxMap);
                }

                Map<String, List<String>> mapDiagram = objectConfigInfo.
                                                            getMapObjectReferencesDiagram().get(externalModelId);
                if(mapDiagram != null){
                    for (Iterator<String> it1 = mapDiagram.keySet().iterator(); it1.hasNext();) {
                        String diagramId = it1.next();
                        if(!mapModelObjectReferencesDiagram.get(externalModelId).containsKey(diagramId)){
                            mapModelObjectReferencesDiagram.get(externalModelId).put(diagramId, new ArrayList<>());
                        }

                        List listDiagramElements = mapDiagram.get(diagramId);
                        if(listDiagramElements!=null && listDiagramElements.size()>0){
                            for (int i = 0; i < listDiagramElements.size(); i++) {
                                String diagramElementId = (String)listDiagramElements.get(i);
                                if(!mapModelObjectReferencesDiagram.get(externalModelId).get(diagramId).contains(diagramElementId)){
                                    mapModelObjectReferencesDiagram.get(externalModelId).get(diagramId).add(diagramElementId);
                                }

                            }
                        }
                    }

                }

            }

        }
    }

//    protected ObjectConfigInfo _copyPasteDiagramElementsProcess(String diagramPanelId,
//                                                String modelId, String diagramId,
//                                                Map<String,String> mapNewDiagramElement, boolean isRelation) {
//            
//        Object diagramElement = getMapModelObject().get(diagramId);
//
//        //duplicando elemento diagrama, nunk es una relacion lo que hay en este map
//        String newDiagramId = "_"+diagramElement.getClass().getSimpleName().toLowerCase() +  Util.generateId();
//        Object diagramElementCloned = CloneUtil.mapper.map(diagramElement, diagramElement.getClass());
//        ReflectionUtil.setValue(diagramElementCloned, "setId", newDiagramId);
//
//        //cambiando su id  y guardandolo en auxiliar por si hay relacion 
//        mapNewDiagramElement.put(diagramId, newDiagramId);
//
//        //adicionandolo en configuracion
//        getMapModelObject().put(newDiagramId, diagramElementCloned);
//
//        //adicionandolo al panel
//        insertInParent(diagramPanelId, newDiagramId);
//        
//        if(isRelation){
//            String  initDiagramId = (String)ReflectionUtil.invoqueMethdod(diagramElementCloned, "get"+ Util.firstUpperCase("initDiagramId"));
//            String  finalDiagramId = (String)ReflectionUtil.invoqueMethdod(diagramElementCloned, "get"+ Util.firstUpperCase("finalDiagramId"));
//                  
//            if(mapNewDiagramElement.containsKey(initDiagramId)){
//                   ReflectionUtil.setValue(diagramElementCloned, "set"+ Util.firstUpperCase("initDiagramId"),mapNewDiagramElement.get(initDiagramId));
//            }
//            
//            if(mapNewDiagramElement.containsKey(finalDiagramId)){
//                   ReflectionUtil.setValue(diagramElementCloned, "set"+ Util.firstUpperCase("finalDiagramId"),mapNewDiagramElement.get(finalDiagramId));
//            }
//            
//        }
//
//        //insertar referencia
//        if(!mapModelObjectReferencesDiagram.containsKey(modelId)){
//            HashMap<String,List<String>> auxMap = new HashMap<String, List<String>>();
//            //id=identificador del diagrama
//            //modelPropertyIdValue=identificador del objeto del modelo
//            auxMap.put(diagramPanelId, new ArrayList<String>());
//            mapModelObjectReferencesDiagram.put(modelId, auxMap);
//        }else if (mapModelObjectReferencesDiagram.get(modelId).get(diagramPanelId)==null){
//                mapModelObjectReferencesDiagram.get(modelId).put(diagramPanelId, new ArrayList<String>());
//        }
//
//        mapModelObjectReferencesDiagram.get(modelId).get(diagramPanelId).add(newDiagramId);
//
//        ObjectConfigInfo objectConfigInfo = new ObjectConfigInfo(diagramPanelId, newDiagramId, ObjectConfigInfo.C_ACTION_NEW);
//        objectConfigInfo.addObjectReferencesDiagram(modelId, diagramPanelId, diagramId);
//        
//        
//                
//        return objectConfigInfo;
//                
//    }

    /**
     * Vuelve a poner la informacion del arbol de un objeto del modelo o
     * de una relacion. Es por eso q se pasa el modelId y no se toma
     * directo del objectConfigInfo.
     * @param objectConfigInfo
     * @param modelId 
     */
    private void _saveObjectConfigurationTreeNode(ObjectConfigInfo objectConfigInfo, String modelId) {
         
    }
    
    /**
     * Se buscan todas las relaciones que admite el diagrama
     * Por cda relacion que tenga mapeado el objeto del modelo
     *   .se busca si forma parte de las relaciones que dmite el diagrama
     *   .se busca en ModelObjectDiagramRelationBean si ya tiene esa relacion
     *   .se guardan en ModelObjectRelationsHiddenBean, el idModeloRelation y la otra parte
     * @param modelObjectDiagramRelationBean
     * @return 
     */
    protected ModelObjectRelationsHiddenBean getModelObjectHiddenRelations(ModelObjectDiagramRelationBean modelObjectDiagramRelationBean){
    
        ModelObjectRelationsHiddenBean modelObjectRelationsHiddenBean = new ModelObjectRelationsHiddenBean();
        modelObjectRelationsHiddenBean.setDiagramId(modelObjectDiagramRelationBean.getModelDiagramId());
        modelObjectRelationsHiddenBean.setModelId(modelObjectDiagramRelationBean.getModelId());
        
        //buscando objeto diagrama
        Object modelDiagram = mapModelObject.get(modelObjectRelationsHiddenBean.getDiagramId());
        if(modelDiagram != null){
     
            //buscando relaciones del modelId
            Map<String, List<String>> mapRelations = mapModelObjectRelationReferences.get(modelObjectRelationsHiddenBean.getModelId());
            if(mapRelations != null){
                for (Iterator<String> it = mapRelations.keySet().iterator(); it.hasNext();) {
                    String relationClassName = it.next();
                    List<String> listRelationsIds = mapRelations.get(relationClassName);
                    if(listRelationsIds!=null){ 
                        for (int i = 0; i < listRelationsIds.size(); i++) {
                            String relationId = listRelationsIds.get(i);
 

                        }
                    }

                }
            }
            
        
            
             
        }
        
        return modelObjectRelationsHiddenBean;
               
              
    }

    /**
     * actualiza nombres por conflicto en paquetes
     * @param modelObjectParentId
     * @param modelObjectCloned 
     */
    private void updateByConflict(String modelObjectParentId, Object modelObjectCloned) {
       
        String currentName = (String)ReflectionUtil.invoqueMethdod(modelObjectCloned, "getName");
        if(StringUtils.isNotEmpty(currentName)){ 
            Object modelParentObject;
            if(StringUtils.isNotEmpty(modelObjectParentId)){
                modelParentObject = mapModelObject.get(modelObjectParentId);
            }else{
                modelParentObject = getGacelaModel();
            }  
             
        }
        
    }
    
    
    /**
     * Se eliminan del modelo los objetos de base de datos
     */
    protected void cleanModelDataBaseObject(){
    
        for (DbRelation dbRelation : getGacelaModel().getDbRelation()) {
             getMapModelObject().remove(dbRelation.getId());
        }
        getGacelaModel().getDbRelation().clear();
        
        for (DbTable dbTable : getGacelaModel().getDataBaseDiagramPanelSeparator().getDbTable()) {
            getMapModelObject().remove(dbTable.getId());
        }
        getGacelaModel().getDataBaseDiagramPanelSeparator().getDbTable().clear();
        
        for (DataBaseDiagramPanel dataBaseDiagramPanel : getGacelaModel().getDataBaseDiagramPanelSeparator().getDataBaseDiagramPanel()) {
            getMapModelObject().remove(dataBaseDiagramPanel.getId());
        }
        getGacelaModel().getDataBaseDiagramPanelSeparator().getDataBaseDiagramPanel().clear();
        
//        if(dbTree != null){
//            DefaultTreeModel treeModel = (DefaultTreeModel) dbTree.getModel(); 
//            if (treeModel.getRoot() != null) {
//                ((DefaultMutableTreeNode) treeModel.getRoot()).removeAllChildren();
//                //treeModel.setRoot(null);
//            }        
//        }        
    
    }
    
    /**
     * remove from the model all the database objects mapped
     */
    private void cleanDatabaseMapConfigurations(){
        
        List<String> listAux = new ArrayList<>();
        for (Map.Entry<String, Object> entry : mapModelObject.entrySet()) {
            String modelId = entry.getKey();
            Object modelObject = entry.getValue();
            
            if(modelObject instanceof DbTable ||
                        modelObject instanceof DbField ||
                            modelObject instanceof DbRelation ||
                                modelObject instanceof DataBaseDiagramPanel){
                
                
                
                mapModelObjectRelationReferences.remove(modelId);
                mapModelObjectReferencesDiagram.remove(modelId);
                mapModelObjectPropertyReferences.remove(modelId);
                
                //auxiliar para borrar despues en mapModelObject
                 listAux.add(modelId);
            }
            
        }
        
        for (String modelId : listAux) {
            mapModelObject.remove(modelId);
        }        
         
    }
    
    /**
     * 
     * @param listDbTable
     * @param listDataBaseDiagramPanel 
     */
    private void updateModelParent(List<DbTable>  listDbTable, List<DataBaseDiagramPanel> listDataBaseDiagramPanel ){
    
        String modelParentId = getGacelaModel().getDataBaseDiagramPanelSeparator().getId();
        if(listDataBaseDiagramPanel!=null)
        {
            for (int i = 0; i < listDataBaseDiagramPanel.size(); i++) {
                DataBaseDiagramPanel dataBaseDiagramPanel = listDataBaseDiagramPanel.get(i);
                dataBaseDiagramPanel.setParentId(modelParentId);
            }
        }
        
        if(listDbTable!=null)
        {
            for (int i = 0; i < listDbTable.size(); i++) {
                DbTable dbTable = listDbTable.get(i);
                dbTable.setParentId(modelParentId);
            }
        }        
          
    }
    
    
    /**
     * 
     * @param listDbTable
     * @param listRelation 
     * @param listDataBaseDiagramPanel 
     */
    @Override
    public void loadProcessedFisicalModel(List<DbTable> listDbTable, 
                                            List<DbRelation> listRelation,
                                                List<DataBaseDiagramPanel> listDataBaseDiagramPanel) {
        
        //por si  acaso se borran los diagramas anteriores
        //relaciones y tablas
        cleanModelDataBaseObject();
        cleanDatabaseMapConfigurations();
        updateModelParent(listDbTable,listDataBaseDiagramPanel);

        //adicionando los elmentos al modelo
        getGacelaModel().getDbRelation().addAll(listRelation);

        
        getGacelaModel().getDataBaseDiagramPanelSeparator().getDbTable().addAll(listDbTable);
        getGacelaModel().getDataBaseDiagramPanelSeparator().getDataBaseDiagramPanel().addAll(listDataBaseDiagramPanel);
        
        
        
        GacelaMutableTreeNode dbGacelaMutableTreeNode = null; 
 
        
        
    }   
    

    /**
     * se usa cuando se crea por primera vez un diagrama de base de datos 
     * sin que sea por ing. inversa de bd
     * @return 
     */
    public DataBaseDiagramPanel createDataBaseDiagramPanel() {

        DataBaseDiagramPanel dataBaseDiagramPanel = new DataBaseDiagramPanel();
        dataBaseDiagramPanel.setId(Util.generateId());
        dataBaseDiagramPanel.setName("DataBase Diagram");
        return dataBaseDiagramPanel;
       
    }
    
    
    
    /**
     * 
     * @return 
     */
//    public boolean existsFisicalModel() {
//       return getGacelaModel().getDbTable().size()>0 || 
//               getGacelaModel().getDataBaseDiagramPanel().size()>0;
//    }
    
    private void addDeletedElementId(String modelId) {
        
        if(!listRemovedElements.contains(modelId)){
            listRemovedElements.add(modelId);
        }
        
    }

    
    /**
     * se busca la tabla, el campo, se cambia el tipo,
     * si el campo es pk cambiar el tipo en todas
     * las relaciones donde se la tabla padre
     * @param childTableId
     * @param dbFieldId
     * @param type 
     */ 
    public void propagarTipoDato(String childTableId, String dbFieldId, String type) {
         
        Object object = mapModelObject.get(childTableId);
        if(object != null && object instanceof DbTable){
            
            DbTable dbTable = (DbTable)object;
            for (int i = 0; i < dbTable.getDbField().size(); i++) {
                DbField dbField = dbTable.getDbField().get(i);
                if(dbField.getId().equals(dbFieldId)){
                    
                    //cambiando tipo
                    dbField.setType(type);
                    //si es pk se propaga
                    if(dbField.isPk()){
                        propagarTipoPorRelaciones(childTableId,dbFieldId,type);
                    } 
                    break;
                    
                }
            } 
        } 
    }
    
    
    
    /**
     * para todas mis relaciones de relacion de base de datos
     * busco aquellas donde tableId es padre de relacion,es decir, da la pk
     * se busca el indice de la pk y con ese indice el de la fk de la otra tabla
     * se busca la otra tabla, el campo y se propaga
     * @param tableId
     * @param dbFieldId
     * @param type 
     */
    private void propagarTipoPorRelaciones(String tableId, String dbFieldId, String type){
    
        Map<String, List<String>>  mapRelations = mapModelObjectRelationReferences.get(tableId);
        if(mapRelations!=null){
            List<String> listRelation = mapRelations.get(DbRelation.class.getSimpleName());
            if(listRelation!=null){
                for (int i = 0; i < listRelation.size(); i++) {

                    String relationId = listRelation.get(i);
                    Object object = mapModelObject.get(relationId);
                    if(object != null && object instanceof DbRelation){
            
                        DbRelation dbRelation = (DbRelation)object;
                        if(dbRelation.getParentTableId().equals(tableId)){
                            //es la tabla q da la pk a la relacion
                            //buscar la posicion del pk padre para obtener
                            //la pk hija y cambiar el tipo de dato
                            //luego continuar el proceso recursivamente
                            for (int j = 0; j < dbRelation.getParentPkFieldIds().size(); j++){
                                String parentPkFieldId = dbRelation.getParentPkFieldIds().get(j);
                                if(dbFieldId.equals(parentPkFieldId)){
                                    String childPkFieldId = dbRelation.getChildPkFiledIds().get(i);
                                    propagarTipoDato(dbRelation.getChildTableId(), childPkFieldId, type);
                                    break;
                                }
                            }
                        }
                        
                    }    
                    
                }
            }
        }
    }
    
    
    private void removeDeletedElementId(String modelChild) {
        listRemovedElements.remove(modelChild);
    }


    private boolean isAllReadyRemoved(String modelChild){ 
        return listRemovedElements.contains(modelChild);
    }

    @Override
    public void save() {
        
    }

    /**
     * 
     * @param treeNodeId
     * @param id
     * @param parentModelId
     * @param modelClassName
     * @param b
     * @param b0
     * @param treeNodeSeparatorId
     * @param treeBelongId
     * @return 
     */
    private GacelaMutableTreeNode createTreeNodeInstance(String treeNodeParentId, String id, String parentModelId, 
                                                            String modelClassName, boolean model, boolean separator, 
                                                                String treeNodeSeparatorId, String treeBelongId, Object obj) {
       
        GacelaMutableTreeNode treeNode;
        
       /** if(TreeEvenManagerMappingHandler.C_GACELA_APPLICATION_TREE.equals(treeBelongId))
        {
            String type = null;
            String label = modelClassName; 
            if(obj.getClass().getSimpleName().equals(SecuritySeparator.class.getSimpleName()))
            {
                label = (String) ReflectionUtil.getAttributeValue(obj, "name");
                type  = SecuritySeparator.class.getSimpleName();
            
            }
            else if(obj.getClass().getSimpleName().equals(SecurityElement.class.getSimpleName()))
            {
                label = (String) ReflectionUtil.getAttributeValue(obj, "name");
                type  = (String) ReflectionUtil.getAttributeValue(obj, "type");
                
            }else if(obj.getClass().getSimpleName().equals(SourceSeparator.class.getSimpleName()))
            {
                label = (String) ReflectionUtil.getAttributeValue(obj, "name");
                type  = SourceSeparator.class.getSimpleName();
            }
                
            treeNode = new ApplicationTreeNode(treeNodeParentId, label, type, null);
            treeNode.setModel(model);
            treeNode.setSeparator(separator);
            treeNode.setModelClassName(modelClassName);
            treeNode.setTreeBelongId(treeBelongId);
            treeNode.setModelParentId(parentModelId);
        }else
        {*/
            treeNode = new GacelaMutableTreeNode(treeNodeParentId, id,parentModelId,modelClassName, model,separator,treeNodeSeparatorId,treeBelongId);
        //}
        return treeNode;
        
    }

    @Override
    public String findModelObjectName(String modelId) {
         String modelName = "";
        Object modelObject = getMapModelObject().get(modelId);
        if( modelObject!=null){
            modelName = (String)ReflectionUtil.invoqueMethdod(modelObject, "getName");
        
        }
        
        return modelName;
    }

    @Override
    public ModelObjectRelationsHiddenBean getHideRelations(ModelObjectDiagramRelationBean modelObjectDiagramRelationBean) {
        return getModelObjectHiddenRelations(modelObjectDiagramRelationBean);
    }

  

    @Override
    public void save(String modelId) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    /**
     * estereotipos por basse del modelo
     * @param stereotypesIds
     * @return 
     */
    @Override
    public List<String> getStereoTypeNamesByIds(List<String> stereotypesIds) {
        List<String> stereotypesNames = new ArrayList<>();
         
        
        return stereotypesNames;
    }

    @Override
    public void seeOnTree(String auxModelId) {
      }

    @Override
    public List getAllElementByClassType(String simpleClassName) {
        List<NameVO>  list = new ArrayList<>();
        
        return list;
    }

    @Override
    public List<TaggedValueVO> getTaggedValueFromStereoType(String stereotypeId) {
         
        
       //todos los estereotipos
       List<Stereotype> listStereotype = _getStereotype();
       
       //lista resultante
       List<TaggedValueVO> listTaggedValues = new ArrayList<>();
       
       
        return listTaggedValues;
    }

    
   /**
     * Dada un elemento del diagrama busca los estereotipos qeu le corresponden
     * Esta informacion esta guardada en el workspaces
     * @param elementId
     * @return
     */    
    @Override
    public List<StereotypeVO> getStereoTypeByElement(String elementId) {
        List<  StereotypeVO>  listStereotypesVOs = null;

        try {
             
            
            List<DiagramElement> listDiagramElement = _getDiagramElement();
              
            for (int i = 0; i < listDiagramElement.size(); i++) {
                DiagramElement diagramElement = listDiagramElement.get(i);
                if (diagramElement.getId().equals(elementId)) {
                    
                    listStereotypesVOs = listStereotypes(diagramElement.getStereotypeIds());  
                    break;
                }
            }
            

        } catch (Exception ex) {
            Logger.getLogger(this.getClass().getName()).log(Level.SEVERE, null, ex);
        }
        
        if(listStereotypesVOs == null)
            listStereotypesVOs = new ArrayList<>();
        


        return listStereotypesVOs;       
    }
    
     
    private   List<StereotypeVO> listStereotypes(List<String> stereotypesIds){
    
        List<StereotypeVO> list = new ArrayList<> ();
            
        return list;
        
        
    } 
    
    protected List<DiagramElement> _getDiagramElement()
    {
        if(gacelaModel.getExtensionSructure() == null)
          gacelaModel.setExtensionSructure(new ExtensionSructure());
      
        return gacelaModel.getExtensionSructure().getDiagramElement();
    
    }

    @Override
    public List<TaggedValueVO> getTaggedValueByElement(String elementId) {
      List<TaggedValueVO> listTaggedValues = new ArrayList<>();
      
       List<DiagramElement> listDiagramElement = _getDiagramElement();
       
        for (DiagramElement  diagramElement : listDiagramElement) 
        {
            if (diagramElement.getId().equals(elementId)) {
                
                try {
                   
                    listTaggedValues = listTaggedValues(diagramElement.getTaggedValueIds());
                       
                    break;
                    
                } catch (BadConfigurationException ex) {
                    Logger.getLogger(this.getClass().getName()).log(Level.SEVERE, null, ex);
                }
            }
        }
        
        return listTaggedValues;
    }
    
    protected List<TaggedValue>  _getTaggedValue()
    {
        return gacelaModel.getExtensionSructure().getTaggedValue();
    }
    
    private List<TaggedValueVO> listTaggedValues(List<String> taggedValueIds) throws BadConfigurationException{
    
        List<TaggedValueVO> list = new ArrayList<> ();
        
        for (int i = 0; i < taggedValueIds.size(); i++) {

            String taggedValueId = taggedValueIds.get(i);
           List<TaggedValue> listTaggedValue =  _getTaggedValue();
            //busando el taggedVAlue
            for (int j = 0; j < listTaggedValue.size(); j++) {
                TaggedValue  taggedValue = listTaggedValue.get(j);
                if(taggedValue.getId().equals(taggedValueId)){
                     

                }
            }

        }        
        
        return list;
    }    

    @Override
    public List<String> getElementPermissionTypes(String modelElementSimpleClassName) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    
    @Override
    public TaggedValueVO getTaggedValue(String idTaggedValue) {
      TaggedValueVO taggedValueVO = null;
        
       List<TaggedValue> listTaggedValue = _getTaggedValue();
       
       
       if(taggedValueVO==null){
           //puede ser un taggedvalue de un estereotipo
           List<Stereotype> listStereotype      =  _getStereotype();
           List<TaggedValue> auxListTaggedValue =  _getTaggedValue();
           for (int i = 0; i < listStereotype.size(); i++) {
               Stereotype archStereotype = listStereotype.get(i);
             
           }
       }
       
        return taggedValueVO;  
    }

    @Override
    public String getDataType(String dataTypeId, boolean isReferenced) {
        String auxType = "";
 
        if(StringUtils.isNotEmpty(dataTypeId)){
            if(isReferenced){
                //si es por referencia el type es el identificador
                Object modelObject = getMapModelObject().get(dataTypeId);
                if(modelObject!=null){
                   String dataTypeName = (String)ReflectionUtil.invoqueMethdod(modelObject, "getName");
                   String  packageAuxType = getFullPackageName(dataTypeId);
                   if(StringUtils.isNotEmpty(packageAuxType)){
                        auxType = packageAuxType + "." + dataTypeName;
                   }else{
                       auxType =  dataTypeName;
                   }
                }
                
            }else{
                
                if(C_VOID_TYPE.equals(dataTypeId)){
                    auxType = dataTypeId;
                }else{
                    MappingVO mapping = getLanguageMapping(dataTypeId);
                    if(mapping!=null){
                        auxType = mapping.getName();
                    } 
                }
                
            }
        }
        return auxType;
    }

     
    private MappingVO getLanguageMapping(String mappingId) {
          
     
             
        return null;
         
    }
    
    @Override
    public String getDataBaseId() {
        return gacelaModel.getDatabaseId();
    }
    
    @Override
    public String getLanguageId() {
        return gacelaModel.getLanguageId();
    }   
    
    @Override
    public ExtensionSructureVO getExtensionSructureVO() {
        
        
        
        return null;
    }      

    @Override
    public List<MappingVO> getLanguageMapping() {
        
       
           return new ArrayList<>();
        
        
    }
    


    @Override
    public List<DbMappingVO> getDataBaseTypesMapping() { 
       
       
       
        return new ArrayList<>();
    }

    @Override
    public void saveExtension(ExtensionSructureVO extensionSructureVO) {
    
        
    }

    @Override
    public String getDataBaseTypeName(String dataTypeId) {    
       
           return "";
       
    } 

    @Override
    public List<StereotypeVO> getStereoType() 
    {
        List<StereotypeVO> lisStereotypeVO = new ArrayList<>();
      
        
        return lisStereotypeVO;
        
    }

    @Override
    public String getValueFromTaggedValueByName(NameVO modelObject, String tvId) {
        String value = "";
        
        List list = (List)ReflectionUtil.invoqueMethdod(modelObject, "getTaggedValueData");
        
        TaggedValueDataVO taggedValueData = getTaggedValueByName(list, tvId);
        
        if(taggedValueData!=null){
            value = taggedValueData.getValues().get(0);
        }
        
        return value;
    }
    
    
    @Override
    public TaggedValueDataVO getTaggedValueByName(List<TaggedValueDataVO> listTVData, 
                                                            String tvName) {
        TaggedValueDataVO taggedValueData = null;
         
        return taggedValueData;
    }    

    @Override
    public List<ModelGeneralizationVO> getGeneralizations(String clientId) {
        
        List list =  getAllRelationByType(clientId, ModelGeneralization.class.getSimpleName());
        
       List<ModelGeneralizationVO> listModelDepen = new ArrayList<>();
       if(list!=null){
           for (int i = 0; i < list.size(); i++) {
               Object object = list.get(i);
           
           }
       }
       
       return listModelDepen;  
    }
    
    @Override
    public boolean hasStereotypeByName(AttributesVO modelObject, String stereotypeName){
    
        boolean tiene = false;
        StereotypeVO archStereotypeVO =  getFirstStereotypeByName(stereotypeName);
        if(archStereotypeVO!=null){
            
            List list = (List)ReflectionUtil.invoqueMethdod(modelObject, "getStereotypeIds");
            tiene =(list!=null && list.contains(archStereotypeVO.getId()));
            
        } 
        
        return tiene;
    
    }    
    
    
    public StereotypeVO getFirstStereotypeByName(String stereotypeName) {
     
        StereotypeVO archStereotypeVO = null;
        
        if(StringUtils.isNotEmpty(stereotypeName)){
            List<Stereotype> listArchStereotype = _getStereotype();

            for (int i = 0; i < listArchStereotype.size(); i++) {
                Stereotype archStereotype = listArchStereotype.get(i);
                
            }
            
        }
        
        return archStereotypeVO;
        
    }    

    @Override
    public ModelGeneralizationVO getRootGeneralizationSupplier(String modelClassId1,  List<String> processedIds)throws CycleInheritancesException {
         
         boolean keepSearching = true;
         ModelGeneralizationVO modelGeneralizationVO = null;
         String modelClassId = modelClassId1;
         
         while (keepSearching) {             
             
             ModelGeneralizationVO ModelGeneralization1;
             if(processedIds==null || !processedIds.contains(modelClassId)){  
                ModelGeneralization1 = getSuplierGeneralization(modelClassId);
                if(ModelGeneralization1!=null){
                    
                    modelGeneralizationVO = ModelGeneralization1;
                    // modelGeneralizationVO = (ModelGeneralizationVO)modelInfoHandler.getObjectVO(ModelGeneralization1);
                    processedIds.add(ModelGeneralization1.getId());
                    modelClassId = ModelGeneralization1.getSupplierId();
                    
                }else if(ModelGeneralization1==null){
                    keepSearching = false;
                }
                
             }else{
                  throw new CycleInheritancesException();
             } 
             
             
         }
         
         return modelGeneralizationVO;
         
     }
 
 
    public ModelGeneralizationVO getSuplierGeneralization(String modelClassId) {
        ModelGeneralizationVO modelGeneralization = null;
        List listGeneralizations = getAllRelationByType(modelClassId, ModelGeneralization.class.getSimpleName());
        if(listGeneralizations!=null && listGeneralizations.size()>0 ){
            for (int i = 0; i < listGeneralizations.size(); i++) {
                ModelGeneralization modelGeneralizations1 = (ModelGeneralization) listGeneralizations.get(i);
                if(modelGeneralizations1.getClientId().equals(modelClassId)){
                   
                    break;
                }
            } 
        }
       
        return modelGeneralization;
    }

    @Override
    public List<ModelAssociationVO> getAssociations(String modelId) {
        List list =  getAllRelationByType(modelId, ModelAssociation.class.getSimpleName());
        
       List<ModelAssociationVO> listModelDepen = new ArrayList<>();
       if(list!=null){
           for (int i = 0; i < list.size(); i++) {
               Object object = list.get(i); 
           }
       }
       
       return listModelDepen;        
    }

    private List<Stereotype> _getStereotype() 
    {
        return gacelaModel.getExtensionSructure().getStereotype();
    }

    public void setGacelaModel(GacelaModel gacelaModel) {
        this.gacelaModel = gacelaModel;
    }

    @Override
    public NameVO getObjectVO(String id) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public NameVO getObjectVO(Object modelObject) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
   
      
         
   
}