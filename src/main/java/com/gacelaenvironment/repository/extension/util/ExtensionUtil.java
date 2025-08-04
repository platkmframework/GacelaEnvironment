/*
 * Copyright 2015 Gacela Environment, Inc. All rights reserved.
 * Gacela Environment PROPRIETARY/CONFIDENTIAL. Use is subject to license terms.
 */

package com.gacelaenvironment.repository.extension.util;
 
import com.gacelaenvironment.repository.extension.Extension;
import com.gacelaenvironment.repository.extension.Stereotype;
import com.gacelaenvironment.repository.extension.TaggedValue;
import com.gacelaenvironment.repository.extension.vo.ExtensionVO;
import com.gacelaenvironment.repository.extension.vo.StereotypeVO;
import com.gacelaenvironment.repository.extension.vo.TaggedValueVO;
import com.gacelaenvironment.utils.clone.BadConfigurationException; 
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author Eduardo IT
 */
public class ExtensionUtil {
    
    
    public static List<TaggedValueVO> listTaggedValues(Extension extension, List<String> taggedValueIds 
         ){
    
        List<TaggedValueVO> list = new ArrayList<> ();
                
        
        
        return list;
    }
    
    
    public static List<TaggedValueVO> listTaggedValues(ExtensionVO extension, List<String> taggedValueIds){
    
        List<TaggedValueVO> list = new ArrayList<> ();
        
        for (int i = 0; i < taggedValueIds.size(); i++) {

            String taggedValueId = taggedValueIds.get(i);

            //busando el taggedVAlue
            for (int j = 0; j < extension.getTaggedValue().size(); j++) {
                TaggedValueVO  taggedValue = extension.getTaggedValue().get(j);
                if(taggedValue.getId().equals(taggedValueId)){
 
                    list.add(taggedValue);

                }
            }

        }        
        
        return list;
    }
    
    
    
    public static List<StereotypeVO> listStereotypes(Extension extension, List<String> stereotypesIds){
    
        List<StereotypeVO> list = new ArrayList<> ();
        
              
        
        
        return list;
    } 
    
    /**
     * 
     * @param extension
     * @param stereotypesIds
     * @return 
     */
    public static List<StereotypeVO> listStereotypes(ExtensionVO extension, List<String> stereotypesIds){
    
        List<StereotypeVO> list = new ArrayList<> ();
        
        for (int i = 0; i < stereotypesIds.size(); i++) {

            String stereotypeId = stereotypesIds.get(i);

            //busando el taggedVAlue
            for (int j = 0; j < extension.getStereotype().size(); j++) {
                StereotypeVO  stereotypeVO = extension.getStereotype().get(j);
                if(stereotypeVO.getId().equals(stereotypeId)){
 
                    list.add(stereotypeVO);

                }
            }

        }        
        
        return list;
        
        
    }

    
    
    
    
    
}
