/*
 * Copyright 2015 Gacela Environment, Inc. All rights reserved.
 * Gacela Environment PROPRIETARY/CONFIDENTIAL. Use is subject to license terms.
 */


package com.gacelaenvironment.io;

import com.gacelaenvironment.utils.exceptions.LoadXMLException;
import com.gacelaenvironment.utils.exceptions.SaveXMLException;
import java.io.File;
import java.io.InputStream;
import java.net.URL;

/**
 *
 * @author Eduardo IT
 */
public interface JacobXMLoaderI {
    
    
  public Object loadJacobXML(InputStream inputStream, Class classtoLoad) throws LoadXMLException;
    
    /**
     * Se usa para los ficheros externos.
     * Si lleva desencriptacion
     * @param xmlFilePath
     * @param classtoLoad
     * @return
     * @throws LoadXMLException 
     */
   public  Object loadJacobXML(String xmlFilePath, Class classtoLoad) throws LoadXMLException;
   
   public  Object loadJacobXMLNE(String xmlFilePath, Class classtoLoad) throws LoadXMLException;
   
   public  Object loadJacobXML(File file, Class classtoLoad, boolean encriptar) throws LoadXMLException;

    /**
    * Guardar ficheros externos
    * Lleva encriptacion
    * @param filePathName
    * @param beanObject
    * @throws SaveXMLException 
    */
   public  void saveJacobXML(String filePathName, Object beanObject) throws SaveXMLException;
   
   public  void saveJacobXMLNE(String filePathName, Object beanObject) throws SaveXMLException;

   public  void encriptToFile(String info, String filePathName) throws SaveXMLException;
 
   
   public  String unEncript(String filePath); 
   
   public Object loadJacobXML(URL fileInputStream, Class classtoLoad) throws Exception;
   
   public void saveJacobXMLToExport(String filePathName, Object beanObject) throws SaveXMLException;
   
}
