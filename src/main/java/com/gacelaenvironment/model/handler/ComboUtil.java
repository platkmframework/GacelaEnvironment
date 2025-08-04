/*
 * Copyright 2015 Gacela Environment, Inc. All rights reserved.
 * Gacela Environment PROPRIETARY/CONFIDENTIAL. Use is subject to license terms.
 */


package com.gacelaenvironment.model.handler;
  
import com.gacelaenvironment.model.vo.StereotypeVO;
import com.gacelaenvironment.repository.language.vo.MappingVO;
import com.gacelaenvironment.repository.visualcomponent.VisualComponentTag;
import com.gacelaenvironment.utils.Element;
import com.gacelaenvironment.utils.Util;  
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import javax.swing.JComboBox; 

/**
 *
 * @author Eduardo IT
 */
public class ComboUtil {
    
    public static String C_VOID_TYPE ="void";
    /**
     * el boolean en Element es para decir si es refernciado o no 
     * @param cmbLanguages
     * @param selectedValue
     * @param modelInfoHelper
     * @param includeVoid
     */
    public static void llenarComboLanguage(JComboBox cmbLanguages, String selectedValue,
                                                ModelInfoHandlerI modelInfoHelper, boolean includeVoid){
    
        cmbLanguages.removeAllItems();
        List<Element> listLanguages = new ArrayList<>();
         
        
        //Map<String,Mapping> languageMapping = drawingPanelInfoHelper.getLanguageMapping();
        //List<ArchDataTypeMappingVO> languageMapping =  modelInfoHelper.getLanguageMapping();
        List<MappingVO> languageMapping =  modelInfoHelper.getLanguageMapping();
        
        if(languageMapping!=null){
            for (MappingVO mapping : languageMapping) {
                listLanguages.add(new Element(mapping.getId(), mapping.getName(),false)); 
            }
//            for (Iterator it = languageMapping.keySet().iterator(); it.hasNext();) {
//                String key = (String)it.next();
//                listLanguages.add(new Element(key, languageMapping.get(key).getName(),false)); 
//            }
        }
        
        //se ponen las clases
//        List<SimpleObjectVO> listClass = modelInfoHelper.getAllClassElement();
//        for (SimpleObjectVO modelClass : listClass) {
//            String modelClassName = modelClass.getName();
//            if(!Util.isEmpty(modelClass.getName())){
//
//                String nombrePaquete = modelInfoHelper.getFullPackageNameNameFirst(modelClass.getId());
//                if(Util.isEmpty(nombrePaquete)){
//                    nombrePaquete = "";
//                }else{
//                      nombrePaquete =  "["+ nombrePaquete +"]";
//                }
//                listLanguages.add(new Element(modelClass.getId(), modelClassName + nombrePaquete,true)); 
//            }
//        }
        
        //ordenar la informacion
        Collections.sort(listLanguages, new Comparator<Element>() {

            @Override
            public int compare(Element o1, Element o2) {
                return ((String)(o1).getText()).compareTo(((String)(o2).getText()));
            }
            
        });
           
         //llenar el combo
        List<Element> realListLanguages = new ArrayList<>();
        Element emptyElement = new Element("","<none>",false);
        realListLanguages.add(emptyElement);
        realListLanguages.addAll(listLanguages); 
        
        if (includeVoid) {
            Element voidElement = new Element(C_VOID_TYPE,C_VOID_TYPE,false);
            realListLanguages.add(voidElement);
        }
        
        listLanguages.clear();
        listLanguages = null;
        
        Element elementSelected = null; 
        for (Element element : realListLanguages) {
           ((javax.swing.DefaultComboBoxModel)cmbLanguages.getModel()).addElement(element); 
           if( (Util.isEmpty(element.getId()) && Util.isEmpty(selectedValue)) ||
                   (element.getId()!=null && element.getId().equals(selectedValue)) ){
               elementSelected= element;
           }
        }
        
        if(elementSelected != null){
            ((javax.swing.DefaultComboBoxModel)cmbLanguages.getModel()).setSelectedItem(elementSelected);
        }else {
           ((javax.swing.DefaultComboBoxModel)cmbLanguages.getModel()).setSelectedItem(emptyElement);
        }
      
        
        realListLanguages.clear();
        realListLanguages = null;
         
    }
    
    public static List<Element> listComponentTagElement( ){
        
        List<Element> listComponent = new ArrayList<>();
         
        
        return listComponent;
    
    }
    
    /**
     * 
     * @param modelInfoHelper
     * @return 
     */
    public static List<Element> listaBaseDatosTipos(ModelInfoHandlerI modelInfoHelper){
    
    
        List<Element> listLanguages = new ArrayList<>();
        
        List<com.gacelaenvironment.repository.database.vo.DbMappingVO> languageMapping =  modelInfoHelper.getDataBaseTypesMapping();
        
        if(languageMapping!=null){
            for (com.gacelaenvironment.repository.database.vo.DbMappingVO mapping : languageMapping) {
                listLanguages.add(new Element(mapping.getId(), mapping.getName(),false)); 
            }
 
        }
                
        //ordenar la informacion
        Collections.sort(listLanguages, new Comparator<Element>() {

            @Override
            public int compare(Element o1, Element o2) {
                return ((String)(o1).getText()).compareTo(((String)(o2).getText()));
            }
            
        });
           
         //llenar el combo
        List<Element> realListLanguages = new ArrayList<>();
        Element emptyElement = new Element("","<none>",false);
        realListLanguages.add(emptyElement);
        realListLanguages.addAll(listLanguages);
                
        return realListLanguages;
    }
    
    public static List<Element> listaLenguajeTipos(ModelInfoHandlerI modelInfoHelper){
    
    
        List<Element> listLanguages = new ArrayList<>();
        
        List<MappingVO> languageMapping =  modelInfoHelper.getLanguageMapping();
        
        if(languageMapping!=null){
            for (MappingVO mapping : languageMapping) {
                listLanguages.add(new Element(mapping.getId(), mapping.getName(),false)); 
            }
 
        }
                
        //ordenar la informacion
        Collections.sort(listLanguages, new Comparator<Element>() {

            @Override
            public int compare(Element o1, Element o2) {
                return ((String)(o1).getText()).compareTo(((String)(o2).getText()));
            }
            
        });
           
         //llenar el combo
        List<Element> realListLanguages = new ArrayList<>();
        Element emptyElement = new Element("","<none>",false);
        realListLanguages.add(emptyElement);
        realListLanguages.addAll(listLanguages);
                
        return realListLanguages;
    }    
    
    
    public static void llenarComboBaseDatosTipos(JComboBox cmbLanguages, String selectedValue,
                                                ModelInfoHandlerI modelInfoHelper, boolean includeVoid){
    
        cmbLanguages.removeAllItems();
        List<Element> listLanguages = new ArrayList<>();
         
        
        //Map<String,Mapping> languageMapping = drawingPanelInfoHelper.getLanguageMapping();
        //List<ArchDataTypeMappingVO> languageMapping =  modelInfoHelper.getLanguageMapping();
        List<com.gacelaenvironment.repository.database.vo.DbMappingVO> languageMapping =  modelInfoHelper.getDataBaseTypesMapping();
        
        if(languageMapping!=null){
            for (com.gacelaenvironment.repository.database.vo.DbMappingVO mapping : languageMapping) {
                listLanguages.add(new Element(mapping.getId(), mapping.getName(),false)); 
            }
 
        }
                
        //ordenar la informacion
        Collections.sort(listLanguages, new Comparator<Element>() {

            @Override
            public int compare(Element o1, Element o2) {
                return ((String)(o1).getText()).compareTo(((String)(o2).getText()));
            }
            
        });
           
         //llenar el combo
        List<Element> realListLanguages = new ArrayList<>();
        Element emptyElement = new Element("","<none>",false);
        realListLanguages.add(emptyElement);
        realListLanguages.addAll(listLanguages); 
        
        listLanguages.clear();
        listLanguages = null;
        
        Element elementSelected = null; 
        for (Element element : realListLanguages) 
        {
           ((javax.swing.DefaultComboBoxModel)cmbLanguages.getModel()).addElement(element); 
           if( (Util.isEmpty(element.getId()) && Util.isEmpty(selectedValue)) ||
                   (element.getId()!=null && element.getId().equals(selectedValue)) ){
               elementSelected= element; 
           }
        }
        
        if(elementSelected != null)
        {
            ((javax.swing.DefaultComboBoxModel)cmbLanguages.getModel()).setSelectedItem(elementSelected);
        }else {
           ((javax.swing.DefaultComboBoxModel)cmbLanguages.getModel()).setSelectedItem(emptyElement);
        }
      
        realListLanguages.clear();
        realListLanguages = null;
         
    }    
    
    /**
     * el valor a comparar es 
     *  Element("0", "0"        , new String[]{"0",""});
     *           |el primero cero con la suma de arreglo 0 + ""
     * @param cmbMultiplicidad 
     */
    public static void llenarComboMultiplicidad(JComboBox cmbMultiplicidad){
        
        cmbMultiplicidad.removeAllItems(); 
        
        
        Element element = new Element("", "");
        ((javax.swing.DefaultComboBoxModel)cmbMultiplicidad.getModel()).addElement(element); 
        
        
        element = new Element("0", "0",new String[]{"0",""});
        ((javax.swing.DefaultComboBoxModel)cmbMultiplicidad.getModel()).addElement(element); 
 
        
        element = new Element("01", "0..1",new String[]{"0","1"});
        ((javax.swing.DefaultComboBoxModel)cmbMultiplicidad.getModel()).addElement(element); 
 
        
        element = new Element("0-1", "0..*",new String[]{"0","-1"});
        ((javax.swing.DefaultComboBoxModel)cmbMultiplicidad.getModel()).addElement(element); 
 
        
        element = new Element("1", "1",new String[]{"1",""});
        ((javax.swing.DefaultComboBoxModel)cmbMultiplicidad.getModel()).addElement(element); 
 
        
        element = new Element("1-1", "1..*",new String[]{"1","-1"});
        ((javax.swing.DefaultComboBoxModel)cmbMultiplicidad.getModel()).addElement(element); 
 
        
        element = new Element("-1", "*",new String[]{"-1",""});
        ((javax.swing.DefaultComboBoxModel)cmbMultiplicidad.getModel()).addElement(element); 
  
           
    }
    
    
    public static void setSelectedMultiplicidad(JComboBox cmbMultiplicidad, String lower, String upper){
        
        int cant = ((javax.swing.DefaultComboBoxModel)cmbMultiplicidad.getModel()).getSize();
        String multiplicity =  lower + upper;
                
        for (int i = 0; i < cant; i++) {
            Element element = (Element) ((javax.swing.DefaultComboBoxModel)cmbMultiplicidad.getModel()).getElementAt(i);
            if(element.getValues()!=null){
                String auxMulti = ((String[])element.getValues())[0] + ((String[])element.getValues())[1];
                if(auxMulti.equals(multiplicity)){
                    ((javax.swing.DefaultComboBoxModel)cmbMultiplicidad.getModel()).setSelectedItem(element);
                    break;
                }
            }
        }  
    }

    public  static void llenarComboStereotypes(JComboBox cmbStereotypes, String selectedValue,
                                                List<StereotypeVO> steretotypesMapping){
    
        cmbStereotypes.removeAllItems();
        List<Element> listStereotypes = new ArrayList<>();
         
         //llenar el combo 
        Element emptyElement = new Element("","<none>",false);
        listStereotypes.add(emptyElement);         
        
        //Map<String,Mapping> languageMapping = drawingPanelInfoHelper.getLanguageMapping();
        //List<ArchDataTypeMappingVO> languageMapping =  modelInfoHelper.getLanguageMapping();
        //List<ArchStereotypeVO> steretotypesMapping =  modelInfoHelper.getStereoTypes();
        
        if(steretotypesMapping!=null){
            for (StereotypeVO archStereotypeVO : steretotypesMapping) {
                listStereotypes.add(new Element(archStereotypeVO.getId(), archStereotypeVO.getName())); 
            }
        }

        
        //ordenar la informacion
        Collections.sort(listStereotypes, new Comparator<Element>() {
            @Override
            public int compare(Element o1, Element o2) {
                return ((String)(o1).getText()).compareTo(((String)(o2).getText()));
            }
            
        });
           

         
        
        //selected
        Element elementSelected = null; 
        for (Element element : listStereotypes) {
           ((javax.swing.DefaultComboBoxModel)cmbStereotypes.getModel()).addElement(element); 
           if( (Util.isEmpty(element.getId()) && Util.isEmpty(selectedValue)) ||
                   (element.getId()!=null && element.getId().equals(selectedValue)) ){
               elementSelected= element; 
           }
        }
        
        if(elementSelected != null){
            ((javax.swing.DefaultComboBoxModel)cmbStereotypes.getModel()).setSelectedItem(elementSelected);
        }else {
           ((javax.swing.DefaultComboBoxModel)cmbStereotypes.getModel()).setSelectedItem(emptyElement);
        }
      
         
    }  
    
    
    
    
}
