/*
 * Copyright 2015 Gacela Environment, Inc. All rights reserved.
 * Gacela Environment PROPRIETARY/CONFIDENTIAL. Use is subject to license terms.
 */



package com.gacelaenvironment.utils;
 
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List; 


/**
 *  
 * @author Eduardo IT
 */
public abstract class GenerationUtilBase {

   /**
     * @param String
     * @return <code>String</code>.
     */
    public   String firstUpperCase(String value) {
        if (value == null || "".equals(value)) {
            return value;
        }
        if (value.length() == 1) {
            return value.toUpperCase();
        }
        return (value.substring(0, 1)).toUpperCase() + value.substring(1);
    }

    public   String firstLowerCase(String value) {
        return Util.firstLowerCase(value);
    }

    public List<String> splitValue(String value){
        List<String> result = new ArrayList<String>();

        if(value!=null && value.trim().length()>0){
            String[] splitValue = value.trim().split(",");
            result.addAll(Arrays.asList(splitValue));
        }
        return result;

    }
     

    public String emtpyIfNull(String value){

        if(value==null) value = "";

        return value;
    }

    public boolean notJavaLangType(String typeValue){
        return !(typeValue.indexOf("java.lang")==0);
    }

    public String shortTypePart(String text){
      return text.substring( text.lastIndexOf(".")+1);
    }


    public String removeFileExtension(String fileName){
      return fileName.substring(0, fileName.lastIndexOf(".")-1);
    }

    public boolean isEmpty(Object value){ 
        return value == null || "".equals(value.toString());
    }


}
