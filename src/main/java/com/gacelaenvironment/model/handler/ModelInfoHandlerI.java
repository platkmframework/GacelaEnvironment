/*
 * Copyright 2015 Gacela Environment, Inc. All rights reserved.
 * Gacela Environment PROPRIETARY/CONFIDENTIAL. Use is subject to license terms.
 */

package com.gacelaenvironment.model.handler;
 
import com.gacelaenvironment.architecturepackage.model.handler.CycleInheritancesException;
import com.gacelaenvironment.model.DataBaseDiagramPanel;
import com.gacelaenvironment.model.DbRelation;
import com.gacelaenvironment.model.DbTable;
import com.gacelaenvironment.model.GacelaModel;
import com.gacelaenvironment.model.handler.bean.CopyPasteResultBean;
import com.gacelaenvironment.model.handler.bean.ObjectConfigInfo;
import com.gacelaenvironment.model.vo.AttributesVO; 
import com.gacelaenvironment.model.vo.ExtensionSructureVO;
import com.gacelaenvironment.model.vo.ModelAssociationVO; 
import com.gacelaenvironment.model.vo.ModelGeneralizationVO;
import com.gacelaenvironment.model.vo.StereotypeVO;
import com.gacelaenvironment.model.vo.TaggedValueDataVO;
import com.gacelaenvironment.model.vo.TaggedValueVO;
import com.gacelaenvironment.repository.database.vo.DbMappingVO;
import com.gacelaenvironment.repository.language.vo.MappingVO;
import com.gacelaenvironment.utils.desktop.treenode.GacelaMutableTreeNode;
import com.gacelaenvironment.utils.list.LogicRemoveList;
import com.gacelaenvironment.utils.list.NameVO;
import java.util.List;
import java.util.Map;

/**
 * Interface que contiene los metodos para actualizar la informacion
 * del objeto del modelo
 * @author Eduardo IT
 */
public interface ModelInfoHandlerI {
    
    
    public static int CREATE_TABLE_RELATION_ONE_TO_ONE              = 9002;
    
    public static int CREATE_TABLE_RELATION_ONE_TO_MANY             = 9003;
    
    public static int CREATE_TABLE_RELATION_ONE_TO_MANY_OPTIONAL    = 9004;
    
    public static int CREATE_TABLE_RELATION_MANY_TO_MANY            = 9005;
      
    public static int CREATE_TABLE_RELATION_ONE_TO_ONE_UNIQUE       = 9006;
    
     public static String C_VOID_TYPE = "void";
    

    public NameVO getObjectVO(String id);
    
    public NameVO getObjectVO(Object modelObject);
    
   public void removeFromParent(String modelParentId, String modelId);

    public void insertInParent(String modelParentId, String modelId);   
    
    public void insertInParent(String modelParentId, Object modelChild) throws Exception;
            
    public ObjectConfigInfo removeModelObject(String modelParentId, String modelId);
    
    public ExtensionSructureVO getExtensionSructureVO();
    
    public List setProjectInformation(GacelaModel pgacelaModel );
    /**
     * Vuelve  a poner la informacion de configuracion de un objeto en
     * el modelo y actualiza el arbol
     * Se usa en el UNDOREDO de eliminacion
     * NOTA:Aqui no se trabaja directamente con los diagramas abiertos 
     * @param objectConfigInfo
     */
    public void saveObjectConfigurationInfo(ObjectConfigInfo objectConfigInfo );    
    
    
    /**
     * Se vuelve a elminiar un objeto que inmediatamente habia sido
     * re inertado.
     * Llama a removeModelObject pidiendole que no devuelve nueva
     * informacion de configuracion de eliminacion
     * SE UTILIZA EN EL UNDO REDO DE ELIMINACION 
     * @param objectConfigInfo
     */
    public void removeObjectConfigurationInfo(ObjectConfigInfo objectConfigInfo);
    
    
    /**
     * 
     * @param stereotypeId
     * @return 
     */
    public LogicRemoveList  getAllElementByStereotype(String stereotypeId);
    
    /**
     * se usa en los diagramas
     * @param modelObjectClass 
     * @return  
     */
    public Object newInstance(Class modelObjectClass);
    
    
    /**
     * se usa en los diagramas
     * @param modelParentId
     * @param modelObject 
     */
    public void insert(String modelParentId,Object modelObject);
    
    
    /**
     * insertando un nuevo objeto de modelo
     * @param modelParentId ide del padre o contenedor en el modelo
     * @param NameVO 
     */
    
    public void insert(String modelParentId, NameVO NameVO);
    
    
   /**
    * actualiza la inforamcion de un objeto del modelo
    * @param NameVO 
     * @return  
    */
   public ObjectConfigInfo update(NameVO NameVO);    
   
   
   /**
    * busca todas las relaciones de un objeto del modelo
     * @param modelId
     * @return 
    */
   public LogicRemoveList getAllRelation(String modelId);
   
   /**
    * busca tods las relaciones de un tipo asociadas a un objeto del modelo
    * @param modelId
    * @param relationClassName
    * @return 
    */
   public LogicRemoveList getAllRelationByType(String modelId, String relationClassName);
   
       
   public List  getAllElementBySimpleClassName(String classTypeName);
   
   /**
    * 
     * @param modelId
     * @param relationClassName
     * @return 
    */
   public boolean hasRelationByType(String modelId, String relationClassName);
           
   /**
    * obtiene el objeto del modelo del mapa
    * @param id
    * @return 
    */    
   public Object getModelObjectById(String id);
    
   public String getFullPackageName(String modelId);
         
   public String getFullPackageNameNameFirst(String modelId);
   
   public CopyPasteResultBean copyPasteProcess(List<String> listModelObjectId, String modelParentId);
   
   public void dragDropProcess(String modelOldParentId, String modelNewParentId, String modelId);
   
  // public List<ObjectConfigInfo> copyPasteDiagramElementsProcess(String diagramPanelId, Map<String, String> mapModelDuplicate, Map<String, String> mapModelRelationDuplicate);
    
   public CopyPasteResultBean copyPasteProcessModelProcess(List<String> listModelIds, String diagramPanelId);
   
   public void refreshTreeNodeStructure(String modelId);
   
   public String getElementSimpleName(String modelId);

    public List getAllElementByStereotype(String stereotype, String simpleName);
    
    public List  search(String text, String classTypeName);
    
    public void reWriteUpdate(ObjectConfigInfo objectConfigInfo, boolean reUpdate);
    
    public void save();
    
     public void save(String modelId);

    public String findModelObjectName(String relationClientId);

    public int diagramReferencesCount(String modelId);

    public ModelObjectRelationsHiddenBean getHideRelations(ModelObjectDiagramRelationBean modelObjectDiagramRelationBean);

    public void updateDiagramElementMapConfiguration(String modelId, String diagramId, String diagramElementId, boolean b);

    public List<String> getStereoTypeNamesByIds(List<String> modelStereotypesIds);

    public void seeOnTree(String auxModelId);
 

    public List getAllElementByClassType(String simpleName);

    public List<TaggedValueVO> getTaggedValueFromStereoType(String stereotypeId);

    public List<StereotypeVO> getStereoTypeByElement(String elementKey);

    public List<TaggedValueVO> getTaggedValueByElement(String elementKey);

    public List<String> getElementPermissionTypes(String modelElementSimpleClassName);

    public TaggedValueVO getTaggedValue(String id);

    public Map<String, List<String>> getMapTreeNodeModelObjectReferences();

    public GacelaModel getGacelaModel();

    public String getDataType(String type, boolean b);

    public String getDataBaseId();
    
    public String getLanguageId();

    public List<MappingVO> getLanguageMapping();

    public List<DbMappingVO> getDataBaseTypesMapping();

    public void cleanAll();

    public Map<String, Object> getMapModelObject();

    public Map<String, GacelaMutableTreeNode>  getMapTreeNode();

    public List getAllElementByClassName(String className);

    public  Map<String,Map<String,List<String>>>   getMapModelObjectReferencesDiagram();
    
    public String getDataBaseTypeName(String dataTypeId);

    public List<StereotypeVO> getStereoType();

    public String getValueFromTaggedValueByName(NameVO nameVO, String entityTaggedValueInheritances_ID);

    public List<ModelGeneralizationVO> getGeneralizations(String clientId);

    public TaggedValueDataVO getTaggedValueByName(List<TaggedValueDataVO> listTaggedValues, String tv);

    public boolean hasStereotypeByName(AttributesVO attributes, String stPk);

    public ModelGeneralizationVO getRootGeneralizationSupplier(String modelClassId1,  List<String> processedIds)throws CycleInheritancesException;

    public List<ModelAssociationVO> getAssociations(String id);
    
    public void loadProcessedFisicalModel(List<DbTable> listDbTable, 
                                            List<DbRelation> listRelation,
                                                List<DataBaseDiagramPanel> listDataBaseDiagramPanel);
    
    public void saveExtension(ExtensionSructureVO extensionSructureVO);
}
