/*
 * Copyright 2015 Gacela Environment, Inc. All rights reserved.
 * Gacela Environment PROPRIETARY/CONFIDENTIAL. Use is subject to license terms.
 */



package com.gacelaenvironment.graphics.ui.diagram.stereotype;
   
import com.gacelaenvironment.model.handler.ModelInfoHandlerI;
import com.gacelaenvironment.model.vo.StereotypeVO;
import java.util.List;
import javax.swing.JList;
 

import com.gacelaenvironment.utils.Element; 
import com.gacelaenvironment.model.vo.TaggedValueDataVO;    
import com.gacelaenvironment.model.vo.TaggedValueVO;
import com.gacelaenvironment.utils.list.LogicRemoveList; 
import java.util.ArrayList;
import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.collections.Predicate;

/**
 *
 * @author Eduardo IT
 */
public class StereotypesTaggedValueUtil {
 
    /**
     * 
     * @param modelInfoHelper
     * @param jListNoSelected
     * @param jListSelected
     * @param elementKey
     * @param stereotypes
     */
    public static void fillStereotypes(ModelInfoHandlerI modelInfoHelper,JList jListNoSelected, JList jListSelected, String elementKey,
                                List<String> stereotypes){
 
        ((javax.swing.DefaultListModel)jListNoSelected.getModel()).clear();
        ((javax.swing.DefaultListModel)jListSelected.getModel()).clear();
 
        //estereotipos de un elemento
        List<StereotypeVO> listStElement = modelInfoHelper.getStereoTypeByElement(elementKey);

        //listStElement.addAll(getStereotypesByElement(elementKey));
         
        //para cada estereotipo de un elemento
        if(listStElement!=null){
            for (StereotypeVO stereotype : listStElement) {
                //ver si esta o no, entre los selecionados
                boolean isSelected = false;
                for (int i = 0; i < stereotypes.size(); i++) {
                    String stId = stereotypes.get(i);
                    if(stereotype.getId().equals(stId)){
                        isSelected = true;
                        i=stereotypes.size();
                    }
                }
                
                Element element = new Element(stereotype.getId(), stereotype.getName());
                if(isSelected){
                     ((javax.swing.DefaultListModel)jListSelected.getModel()).addElement(element);
                }else{
                     ((javax.swing.DefaultListModel)jListNoSelected.getModel()).addElement(element);
                }
                
            }
        }
    }
    
    
//   public static List<ArchStereotypeVO> getStereotypesByElement(String elementId){
//   
//       List<ArchStereotypeVO> listSt = new ArrayList<>();
//       
//       List<DataBaseEstereotype> list = DatabaseExtensionManager.getInstance().getDataBaseEstereotypeByElementType(elementId);
//   
//       if(list!=null){
//           
//           for (int i = 0; i < list.size(); i++) {
//               
//               DataBaseEstereotype dataBaseEstereotype = list.get(i);
//               
//               ArchStereotypeVO archStereotypeVO = new ArchStereotypeVO();
//               
//               archStereotypeVO.setId(dataBaseEstereotype.getStereotypeId());
//               archStereotypeVO.setName(dataBaseEstereotype.getStereotypeName());
//               archStereotypeVO.setDescription(dataBaseEstereotype.getComment());
//                 
//               listSt.add(archStereotypeVO);               
//               
//           }
//
//       }
//       
//       return listSt;
//   }    

    
    /**
     * 
     * @param modelInfoHelper
     * @param listTaggedValues JList con tagged values
     * @param elementKey: identificador del elemento(clase, operacion, atributo etc)
     * @param stereotypesSelected: estereotipos seleccionados por el usuario para buscarle
     *        sus valores etiquetados
     * @param tvDatas : valores seteados por el usuario
     * @param abstractionType
     */
    
    public static void fillTaggedValues(ModelInfoHandlerI modelInfoHelper, JList listTaggedValues, String elementKey, 
                                        List<String> stereotypesSelected, LogicRemoveList<TaggedValueDataVO> tvDatas , String abstractionType) {
        
        //valores etiquetados por defecto del elemento
        List<TaggedValueVO> listTv = modelInfoHelper.getTaggedValueByElement(elementKey);

        //insertando en el componente listado los valores etiquetados por defecto
        //del elemento
        if(listTv!=null){
            for (TaggedValueVO taggedValue : listTv) {

                //buscando valores seteados por el usuario para un valor etiquetado  
                List<String> values = valoresTaggedValue(taggedValue.getId(), tvDatas);

                //insertando id, nombre y valores
                ((javax.swing.DefaultListModel)listTaggedValues.getModel()).addElement(new Element(taggedValue.getId(), taggedValue.getName(),values));
            }
        }

        //para cada estereotipo seleccionado por el usuario, buscar los
       //valores etiquetados que estan asociados a el para insertarlos en el
        //componente de listado.
        if(stereotypesSelected!=null){
            for (String stId : stereotypesSelected) {

                //buscando valores etiquetados del estereotipo
                List<TaggedValueVO> taggedValues = modelInfoHelper.getTaggedValueFromStereoType(stId);
                for (TaggedValueVO tv : taggedValues) {

                    //buscando valores seteados por el usuario para un valor etiquetado    
                    List<String> values = valoresTaggedValue(tv.getId(), tvDatas);

                    //insertando id, nombre y valores
                    ((javax.swing.DefaultListModel)listTaggedValues.getModel()).addElement(new Element(stId,tv.getId(), tv.getName(),values));
                }
            }
        }
    }
    
    public static void fillTaggedValues(ModelInfoHandlerI modelInfoHelper,JList listTaggedValues, String elementKey, 
                                        List<String> stereotypesSelected, LogicRemoveList<TaggedValueDataVO> tvDatas ){

        fillTaggedValues(modelInfoHelper,listTaggedValues, elementKey, stereotypesSelected, tvDatas,null);
    }

    /**
     * Para un valor etiquetado buscar si tiene valores seteados por el usuario
     * @param taggedValueId
     * @param tvDatas
     * @return
     */
    private static List<String> valoresTaggedValue(String taggedValueId, List<TaggedValueDataVO> tvDatas) {


        List<String> values = new ArrayList<>();
        
        for (TaggedValueDataVO taggedValueData : tvDatas) {
            if(taggedValueId.equals(taggedValueData.getId()) && !taggedValueData.isDeleteAction()){
                values.addAll(taggedValueData.getValues());
                break;
            } 
         }

        return values;
    }
 


    public static TaggedValueDataVO getTaggedValueData( List<TaggedValueDataVO> listTvData, final String idTaggedValueData){

        TaggedValueDataVO  taggedValueData = null;

        if(listTvData!=null){

            taggedValueData =( TaggedValueDataVO ) CollectionUtils.find(listTvData,new Predicate() {

                @Override
                public boolean evaluate(Object o) {
                    return( idTaggedValueData.equals(((TaggedValueDataVO)o).getId()) && !((TaggedValueDataVO)o).isDeleteAction());
                }

            });
        }
        
        return taggedValueData;
    }


    

}
