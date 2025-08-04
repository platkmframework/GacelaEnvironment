/*
 * Copyright 2015 Gacela Environment, Inc. All rights reserved.
 * Gacela Environment PROPRIETARY/CONFIDENTIAL. Use is subject to license terms.
 */


package com.gacelaenvironment.model.handler.bean;
  
import com.gacelaenvironment.utils.contained.ReferencedInformation;
import com.gacelaenvironment.utils.list.PartRelationReferences;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


/**
 *
 * @author Eduardo IT
 */
public class ObjectConfigInfo {
    
    public static final String C_ACTION_UPDATE ="U";
    public static final String C_ACTION_REMOVE ="R";
    public static final String C_ACTION_NEW ="N";
    
    public static final String SIMPLE_ATTRIBUTE      = "SIMPLE_ATTRIBUTE";
    public static final String LIST_OBJECT_ATTRIBUTE = "LIST_OBJECT_ATTRIBUTE";
    public static final String LIST_SIMPLE_ATTRIBUTE = "LIST_SIMPLE_ATTRIBUTE";
    
    
           
    private  String modelId  = null;
    private  String parentId = null;
    
    private String action = null;
    
    private boolean openedDiagram = false;
     
    /**
     * Referencias de otros objetos al actual BORRAR?
     */
    private Map<String,Map<String,List<ReferencedInformation>>> mapReferences = null;
    
    private Map<String,List<ReferencedInformation>> mapNewReferences = null;
    private Map<String,List<ReferencedInformation>> mapOldReferences = null;
    
    
    private Map<String,Map<String,Object>> mapOldAttributes;
    private Map<String,Map<String,Object>> mapNewAttributes;
    
    /**
     * Contiene la inf de representacion del objeto actual y de sus relaciones en diagramas
     * id modelo, id del diagrama-id del objeto diagrama que representa al objeto actual
     */ 
    public  Map<String, Map<String,List<String>>>  mapObjectReferencesDiagram = null;    
    
        
    //para el objeto del modelo , guarda el nombre de la clase relacion y  el identificador
    //de la relacion
    private Map<String, List<String>>   mapRelationReferences  = null;
    
    private List<ObjectConfigInfo> listObjectConfigInfoChild;
    
    //por cada objeto del modelo y sus relaciones, se guarda su referencia
    //en el arbol
    Map<String, List<String>> mapTreeNodeModelObjectReferences;
    
     
    private PartRelationReferences partRelationReferences;
     
    
    public ObjectConfigInfo(String parentId, String pmodelId, String action) {
        
        this.mapOldAttributes = new HashMap<>();
        this.mapNewAttributes = new HashMap<>();
        
        this.parentId = parentId;
        this.modelId  = pmodelId;
        this.action   = action;
         
        
    }
         
     
    public void addRelationReferences( Map<String, List<String>> mapRelationn){
    
        mapRelationReferences =  mapRelationn ; 
    
    }    
    
    
    /**
     * 
     * @param mapReferences1
     */
    public void addObjectPropertyReferences(Map<String,List<ReferencedInformation>> mapReferences1){
        getMapReferences().put(modelId, mapReferences1);
    }
    
    
    
    
    /**
     * 
     * @param modelId
     * @param mapDiagramRef 
     */
    public void addObjectReferencesDiagram(String modelId, Map<String,List<String>> mapDiagramRef){
          
        if(mapObjectReferencesDiagram==null){
            mapObjectReferencesDiagram = new HashMap<>(); 
        }
        
        if(!mapObjectReferencesDiagram.containsKey(modelId)){
            mapObjectReferencesDiagram.put(modelId, mapDiagramRef);
        }        
        
    }
    
    
    public void addObjectReferencesDiagram(String externalModelId,String diagramId, String diagramElementId){
          
        if(mapObjectReferencesDiagram==null){
            mapObjectReferencesDiagram = new HashMap<>(); 
        }
        
        if(!mapObjectReferencesDiagram.containsKey(externalModelId)){
            mapObjectReferencesDiagram.put(externalModelId, new HashMap<String, List<String>>());
        } 
        
        if(!mapObjectReferencesDiagram.get(externalModelId).containsKey(diagramId)){
            mapObjectReferencesDiagram.get(externalModelId).put(diagramId, new ArrayList<String>());
        }
        
        if(!mapObjectReferencesDiagram.get(externalModelId).get(diagramId).contains(diagramElementId)){
            mapObjectReferencesDiagram.get(externalModelId).get(diagramId).add(diagramElementId);
            
        }
         
        
    }
    

    public Map<String, Map<String, List<String>>> getMapObjectReferencesDiagram() {
        return mapObjectReferencesDiagram;
    }

 

    public Map<String, List<String>> getMapRelationReferences() {
        return mapRelationReferences;
    }

 
 
    public void addMapReferences(String referenceId, String modelObjectId, ReferencedInformation referencedInformation) {

        if(!getMapReferences().containsKey(referenceId)){
             getMapReferences().put(referenceId, new HashMap<String, List<ReferencedInformation>>());
        } 
        if(!getMapReferences().get(referenceId).containsKey(modelObjectId)){
            getMapReferences().get(referenceId).put(modelObjectId, new ArrayList<ReferencedInformation>());
        }

        getMapReferences().get(referenceId).get(modelObjectId).add(referencedInformation); 
        
    } 
    
    public void addMapOldReferences(String referenceId,   ReferencedInformation referencedInformation) {

        if(!getMapOldReferences().containsKey(referenceId)){
             getMapOldReferences().put(referenceId, new ArrayList<ReferencedInformation> ());
        } 
         
        getMapOldReferences().get(referenceId).add(referencedInformation); 
        
    }   
    
    public void addMapNewReferences(String referenceId,   ReferencedInformation referencedInformation) {

        if(!getMapNewReferences().containsKey(referenceId)){
             getMapNewReferences().put(referenceId, new ArrayList<ReferencedInformation> ());
        } 
         
        getMapNewReferences().get(referenceId).add(referencedInformation); 
        
    }    
    
    
    public Map<String,Map<String,List<ReferencedInformation>>> getMapReferences() {
        if(mapReferences==null){
            mapReferences = new HashMap<>();
        }
        return mapReferences;
    }
    
    public Map<String,List<ReferencedInformation>> getMapOldReferences() {
        if(mapOldReferences==null){
            mapOldReferences = new HashMap<>();
        }
        return mapOldReferences;
    }

    public Map<String, List<ReferencedInformation>> getMapNewReferences() {
        if(mapNewReferences==null){
            mapNewReferences = new HashMap<>();
        }
        return mapNewReferences;
    }

    public void setMapNewReferences(Map<String, List<ReferencedInformation>> mapNewReferences) {
        this.mapNewReferences = mapNewReferences;
    }

    public String getModelId() {
        return modelId;
    }

    public void setModelId(String modelId) {
        this.modelId = modelId;
    }

    public void addObjectConfigInfoChild(ObjectConfigInfo objectConfigInfoChild) { 
        getListObjectConfigInfoChild().add(objectConfigInfoChild);
    }

    public String getParentId() {
        return parentId;
    }

    public void setParentId(String parentId) {
        this.parentId = parentId;
    }

    public List<ObjectConfigInfo> getListObjectConfigInfoChild() {
        
        if(listObjectConfigInfoChild==null){
            listObjectConfigInfoChild = new ArrayList<>();  
        }        
        return listObjectConfigInfoChild;
    }

    public String getAction() {
        return action;
    }

    public void setAction(String action) {
        this.action = action;
    }
    
    public boolean isDeleteAction(){
        return C_ACTION_REMOVE.equals(action);
    }
    
    public boolean isUpdateAction(){
        return C_ACTION_UPDATE.equals(action);
    }
    
    public boolean isNewAction(){
        return C_ACTION_NEW.equals(action);
    }    

    public void addTreeNodeRefererences(  String nodeId) {
        addTreeNodeRefererences(modelId, nodeId);
    }
    
    
    /**
     * 
     * @param pModelId
     * @param nodeId 
     */
   public void addTreeNodeRefererences(String pModelId, String nodeId) {
        
       List<String> list = getMapTreeNodeModelObjectReferences().get(pModelId);
       if(list==null){
            getMapTreeNodeModelObjectReferences().put(pModelId, new ArrayList<String>());
       }
        
       getMapTreeNodeModelObjectReferences().get(pModelId).add(nodeId);
        
    }    


    public void addSimpleAttributeValue(String attributeName, Object attributeValue, boolean newOne){
        _getMapAttributesByType(SIMPLE_ATTRIBUTE, newOne).put(attributeName, attributeValue);
    }
    
  
    public void addSimpleListAttributeValue(String attributeName, Object attributeValue, boolean newOne){
        _getMapAttributesByType(LIST_SIMPLE_ATTRIBUTE, newOne).put(attributeName, attributeValue);
    } 
    
    public void addObjectListAttributeValue(String attributeName, Object attributeValue, boolean newOne){
        _getMapAttributesByType(LIST_OBJECT_ATTRIBUTE, newOne).put(attributeName, attributeValue);
    }      
 
     
    public Map<String, List<String>> getMapTreeNodeModelObjectReferences() {
       
        if(mapTreeNodeModelObjectReferences == null){
            mapTreeNodeModelObjectReferences = new HashMap<>();
        }
        return mapTreeNodeModelObjectReferences;
        
    }

    public void setMapTreeNodeModelObjectReferences(Map<String, List<String>> mapTreeNodeModelObjectReferences) {
        this.mapTreeNodeModelObjectReferences = mapTreeNodeModelObjectReferences;
    }
    
     
    public Map<String, Object> getAttributesSimple( boolean newOne) {
        return _getMapAttributesByType(SIMPLE_ATTRIBUTE, newOne);
    }
    
    public Map<String, Object> getAttributesSimpleList( boolean newOne) {
        return _getMapAttributesByType(LIST_SIMPLE_ATTRIBUTE, newOne);
    }
    
    public Map<String, Object> getAttributesObjectList( boolean newOne) {
        return _getMapAttributesByType(LIST_OBJECT_ATTRIBUTE, newOne);
    }    

    private Map<String, Object> _getMapAttributesByType(String type, boolean newOne) {
       Map<String,Map<String,Object>> mapAttributesAux = null;
       Map<String, Object> map = null;
       
       if(newOne){
           
           mapAttributesAux = mapNewAttributes;
           map = mapAttributesAux.get(type);
           
       }else{
           
           mapAttributesAux = mapOldAttributes;
           map =  mapAttributesAux.get(type);
           
       }
        
       
       if(map==null){
           map = new HashMap<>();
           mapAttributesAux.put(type, map);
       }
        return map;
    }

    public boolean isOpenedDiagram() {
        return openedDiagram;
    }

    public void setOpenedDiagram(boolean openedDiagram) {
        this.openedDiagram = openedDiagram;
    }

    public PartRelationReferences getPartRelationReferences() {
        return partRelationReferences;
    }

    public void setPartRelationReferences(PartRelationReferences partRelationReferences) {
        this.partRelationReferences = partRelationReferences;
    }
 
   
    
     
 
}
