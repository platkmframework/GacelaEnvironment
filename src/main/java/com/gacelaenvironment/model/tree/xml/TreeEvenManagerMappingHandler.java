/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.gacelaenvironment.model.tree.xml;
 
import com.gacelaenvironment.model.tree.Separator;
import com.gacelaenvironment.model.tree.TreeElement;
import com.gacelaenvironment.model.tree.TreeElementBelong;
import com.gacelaenvironment.utils.desktop.treenode.GacelaMutableTreeNode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.swing.JTree;

/**
 * Clase que se encarga de gestionar los mapping
 * configurados para ser usados en el proceso con
 * el arbol de datos del modelo
 * @author Eduardo IT
 */
public class TreeEvenManagerMappingHandler {

    public static final String C_GACELA_DIAGRAM_TREE  = "GACELA_DIAGRAM_TREE";
    public static final String C_GACELA_APPLICATION_TREE  = "GACELA_APPLICATION_TREE";
    //public static final String C_METODOLOGIES_DIAGRAM_TREE  = "METODOLOGIES_DIAGRAM_TREE";
    
    //private static TreeEvenManagerMappingHandler treeEvenManagerMappingHandler = null;
    
    private Map<String,TreeElement> mapTreeElement = null;
    private Map<String,TreeElementBelong> mapTreeElementBelong = null;
    
    private Map<String,JTree> mapDiagramJTree = null;
    
    private Map<String,List<String>> mapDiagramsSeparator = null;
    
    
    public TreeEvenManagerMappingHandler() { 
        
        this.mapDiagramJTree = new HashMap<>();
        this.mapDiagramsSeparator = new HashMap<>();
        
        addMapDiagramSeparator();
        
    }


//    public static TreeEvenManagerMappingHandler getInstance(){
//        
//        if(treeEvenManagerMappingHandler == null){
//            treeEvenManagerMappingHandler = new TreeEvenManagerMappingHandler();
//        }
//        
//        return treeEvenManagerMappingHandler;
//        
//    }
     
    public void addJTree(String id, JTree jTree){
        this.mapDiagramJTree.put(id, jTree);
    }

    public JTree getJTree(String treeId) {
        return this.mapDiagramJTree.get(treeId);
    }
    
    public TreeElement getTreeElement(String simpleName) {
        return mapTreeElement.get(simpleName);
    }
    
    
    public TreeElementBelong getTreeElementBelong(String simpleName) {
        return mapTreeElementBelong.get(simpleName);
    }    
    
    /**
     * 
     * @param gacelaMutableTreeNode
     * @return 
     */
    public String getDiagramSeparatorParentClassName(GacelaMutableTreeNode gacelaMutableTreeNode){
    
        String parentSeparatorDiagramSimpleName =  null;
        
        TreeElement treeElement = getTreeElement(gacelaMutableTreeNode.getModelClassName());
        if(treeElement != null){ 
            List<String> list = treeElement.getContainElementParentDependencyList();
            if(list != null){ 
                 parentSeparatorDiagramSimpleName  = getDiagramSeparatorClassName(list,gacelaMutableTreeNode);
            } 
        }    
        
        return parentSeparatorDiagramSimpleName;
    
    }

/**
     * 
     * @param list
     * @param gacelaMutableTreeNode
     * @return 
     */
    private String getDiagramSeparatorClassName(List<String> list, GacelaMutableTreeNode gacelaMutableTreeNode) {
       
        String modelClassName = null;
        if(gacelaMutableTreeNode.getParent()!=null){
            GacelaMutableTreeNode parentGacelaMutableTreeNode = (GacelaMutableTreeNode) gacelaMutableTreeNode.getParent();
            if(list.contains(parentGacelaMutableTreeNode.getModelClassName())){
                modelClassName = parentGacelaMutableTreeNode.getModelClassName();
            }else{
                modelClassName = getDiagramSeparatorClassName(list, parentGacelaMutableTreeNode);
            }
        }
        return modelClassName;
    }
    
    /**
     * Dada una clase busca sus posibles tipos de padre
     * @param childType
     * @return 
     */
    public List<String> getParents(String childType) {
        
        List<String> list = new ArrayList<>();
        
        for (Iterator it = mapTreeElement.keySet().iterator(); it.hasNext();) {
            
            String key = (String)it.next();
            TreeElement treeElement = mapTreeElement.get(key);
            
            if(treeElement!=null && treeElement.getContainElementList().contains(childType)){
                list.add(key);
            }
            
        }
        
        return list;
    }
     
    /**
     * Dice si va con separador en el padre
     * @param parentModelClassName
     * @param childModelClassName
     * @return 
     */
    public boolean hasSeparatorClassName(String parentModelClassName, String childModelClassName) {
        boolean tiene = false;
        
        TreeElement treeElement = mapTreeElement.get(parentModelClassName);
        if(treeElement!=null){
            if(treeElement.getSeparator()!=null){
                for (int i = 0; i < treeElement.getSeparator().size(); i++) {
                    Separator separator = treeElement.getSeparator().get(i);
                    if(separator.getSeparatorClassName()!=null &&
                            separator.getSeparatorClassName().contains(childModelClassName)){
                        tiene = true;
                        break;
                    }
                }
            }
        }
        
       return tiene;
    }

    /**
     * dado un padre se busca para la clase hija su separdor si lleva
     * @param parentModelClassName
     * @param childModelClassName
     * @return 
     */
    public String getSeparatorNameToClassName(String parentModelClassName, String childModelClassName){
        String separatorName = null;
        
        TreeElement treeElement = mapTreeElement.get(parentModelClassName);
        if(treeElement!=null){
            if(treeElement.getSeparator()!=null){
                for (int i = 0; i < treeElement.getSeparator().size(); i++) {
                    Separator separator = treeElement.getSeparator().get(i);
                    if(separator.getSeparatorClassName()!=null &&
                            separator.getSeparatorClassName().contains(childModelClassName)){
                        separatorName = separator.getSeparatorName();
                        break;
                    }
                }
            }
        }        
        
        return separatorName;
    
    }

    public Map<String, TreeElement> getMapTreeElement() {
        return mapTreeElement;
    }

    public void setMapTreeElement(Map<String, TreeElement> mapTreeElement) {
        this.mapTreeElement = mapTreeElement;
    }

    public Map<String, TreeElementBelong> getMapTreeElementBelong() {
        return mapTreeElementBelong;
    }

    public void setMapTreeElementBelong(Map<String, TreeElementBelong> mapTreeElementBelong) {
        this.mapTreeElementBelong = mapTreeElementBelong;
    }

    public Map<String, JTree> getMapDiagramJTree() {
        return mapDiagramJTree;
    }

    public void setMapDiagramJTree(Map<String, JTree> mapDiagramJTree) {
        this.mapDiagramJTree = mapDiagramJTree;
    }

    
    public boolean isDiagramSeparator(String classSimpleName){
    
        return mapDiagramsSeparator.get(C_GACELA_APPLICATION_TREE).contains(classSimpleName) ||
                    mapDiagramsSeparator.get(C_GACELA_DIAGRAM_TREE).contains(classSimpleName) ;
        
         //return   mapDiagramsSeparator.get(C_GACELA_DIAGRAM_TREE).contains(classSimpleName) ;
    }
    
    public boolean belongToTee(String modelClassName, String treeBelongId) {
        return mapDiagramsSeparator.get(treeBelongId).contains(modelClassName);
    }


    private void addMapDiagramSeparator() 
    {
      
        mapDiagramsSeparator.put(C_GACELA_DIAGRAM_TREE, new ArrayList<>());
        mapDiagramsSeparator.put(C_GACELA_APPLICATION_TREE, new ArrayList<>());
        
        //mapDiagramsSeparator.get(C_GACELA_APPLICATION_TREE).add("SecuritySeparator");
       // mapDiagramsSeparator.get(C_GACELA_APPLICATION_TREE).add("MenuSeparator");
       // mapDiagramsSeparator.get(C_GACELA_APPLICATION_TREE).add("SourceSeparator");
//      mapDiagramsSeparator.get(C_METODOLOGIES_DIAGRAM_TREE).add("CollaborationDiagramPanelSeparator");
//      mapDiagramsSeparator.get(C_METODOLOGIES_DIAGRAM_TREE).add("ActivityDiagramPanelSeparator"); 
//      mapDiagramsSeparator.get(C_METODOLOGIES_DIAGRAM_TREE).add("StateDiagramPanelSeparator"); 
        
         
        //mapDiagramsSeparator.get(C_GACELA_DIAGRAM_TREE).add("VisualComponentDiagramPanelSeparator");
        //mapDiagramsSeparator.get(C_GACELA_DIAGRAM_TREE).add("VisualRepresentationDiagramPanelSeparator");
        //mapDiagramsSeparator.get(C_GACELA_DIAGRAM_TREE).add("OrganizationChartDiagramPandelSeparator");
        mapDiagramsSeparator.get(C_GACELA_DIAGRAM_TREE).add("DataBaseDiagramPanelSeparator");
        mapDiagramsSeparator.get(C_GACELA_DIAGRAM_TREE).add("BpmDiagramPanelSeparator");
        mapDiagramsSeparator.get(C_GACELA_DIAGRAM_TREE).add("ReportDiagramSeparator"); 
        mapDiagramsSeparator.get(C_GACELA_DIAGRAM_TREE).add("NamedQuerySeparator");
        mapDiagramsSeparator.get(C_GACELA_DIAGRAM_TREE).add("PageSeparator"); 
        mapDiagramsSeparator.get(C_GACELA_DIAGRAM_TREE).add("MenuSeparator");
        mapDiagramsSeparator.get(C_GACELA_DIAGRAM_TREE).add("SecuritySeparator");
        //mapDiagramsSeparator.get(C_GACELA_DIAGRAM_TREE).add("SourceSeparator");        
        
    }



 
    
    
    
}
