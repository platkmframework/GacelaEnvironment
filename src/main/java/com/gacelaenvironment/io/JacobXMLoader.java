/*
 * Copyright 2015 Gacela Environment, Inc. All rights reserved.
 * Gacela Environment PROPRIETARY/CONFIDENTIAL. Use is subject to license terms.
 */

package com.gacelaenvironment.io;
  
import com.gacelaenvironment.utils.exceptions.LoadXMLException;
import com.gacelaenvironment.utils.exceptions.SaveXMLException; 
import com.gacelaenvironment.utils.file.FileEncript;
import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXBException;
import jakarta.xml.bind.Marshaller;
import jakarta.xml.bind.Unmarshaller;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.StringReader;
import java.io.StringWriter;
import java.net.URL;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;
 

/**
 *
 * @author Eduardo IT
 */
public class JacobXMLoader implements JacobXMLoaderI { 
 
    
    
    private final  String clave = "////232..keidk**...dddd$$$#33AD,EEA;DERCJCKIDLA,08656M*@#$44NNNSWD323|";
    
    /**
     * 
     * @param xmlFilePath
     * @return
     * @throws GacelaSaveXMLExceptionn
     */
    
    
    /**
     * Se usa en el caso de cargar un recurso dentro de los paqutes de la
     * aplicacion, es decir, recursos internos.
     * No lleva desencriptacion
     * @param inputStream
     * @param classtoLoad
     * @return
     * @throws LoadXMLException 
     */
    @Override
    public Object loadJacobXML(InputStream inputStream, Class classtoLoad) throws LoadXMLException{

         Object resultBean;
        
         try {

             JAXBContext ctx = JAXBContext.newInstance(classtoLoad);
             Unmarshaller u = ctx.createUnmarshaller(); 
            resultBean =  u.unmarshal(inputStream);
            inputStream.close();
             

        } catch (IOException | JAXBException ex) {
            throw new LoadXMLException(ex.getMessage());
        }

        return resultBean;

    }
    
    /**
     * Se usa para los ficheros externos.
     * Si lleva desencriptacion
     * @param xmlFilePath
     * @param classtoLoad
     * @return
     * @throws LoadXMLException 
     */
    @Override
    public  Object loadJacobXML(String xmlFilePath, Class classtoLoad) throws LoadXMLException{
        return loadJacobXML(new File(xmlFilePath), classtoLoad, true);
    }
    
   
    @Override
    public  Object loadJacobXML(File file, Class classtoLoad, boolean encriptar) throws LoadXMLException
    {

        Object resultBean;
        
        try 
        {
            //System.out.println("cargado->" + xmlFilePath); 
            
            JAXBContext ctx = JAXBContext.newInstance(classtoLoad);
            Unmarshaller u = ctx.createUnmarshaller(); 
            
            if(encriptar)
            {
                //byte[] b= FileUtils.readFileToByteArray(file);
                String fileContent = FileEncript.unencript(file);
                StringReader stringReader = new StringReader(fileContent);

                resultBean =  u.unmarshal(stringReader);
            
            }else
            {
                resultBean =  u.unmarshal(file);
            }
             

        } catch (JAXBException ex) {
            System.out.println(ex);
            throw new LoadXMLException(ex.getMessage());
        }
//System.out.println("todo bien->" + resultBean);
        return resultBean;

    }
   
    public  Object loadFromStringJacobXML(String strXML, Class classtoLoad) throws LoadXMLException{

         Object resultBean;
        try { 
            
            JAXBContext ctx = JAXBContext.newInstance(classtoLoad);
            Unmarshaller u = ctx.createUnmarshaller(); 
             
            //byte[] b= FileUtils.readFileToByteArray(file);
            //String fileContent = FileEncript.unencript(file);
            StringReader stringReader = new StringReader(strXML);

            resultBean =  u.unmarshal(stringReader);
             

        } catch (JAXBException ex) {
           // System.out.println("error->" + xmlFilePath);
            throw new LoadXMLException(ex.getMessage());
        }
//System.out.println("todo bien->" + resultBean);
        return resultBean;

    }   

    /**
    * Guardar ficheros externos
    * Lleva encriptacion
    * @param filePathName
    * @param beanObject
    * @throws SaveXMLException 
    */
    @Override
    public  void saveJacobXML(String filePathName, Object beanObject) throws SaveXMLException{
        saveJacobXML(filePathName, beanObject, true);
    }
   public  void saveJacobXML(String filePathName, Object beanObject, boolean encriptar) throws SaveXMLException{
 

        try {

            JAXBContext ctx = JAXBContext.newInstance(beanObject.getClass());
            Marshaller m = ctx.createMarshaller();
            m.setProperty("jaxb.formatted.output", true);
             
            if(encriptar){
            
                StringWriter stringWriter = new StringWriter(); 
                m.marshal(beanObject, stringWriter);
                //byte[] b = stringWriter.toString().getBytes("ISO-8859-1"); 
                FileEncript.encript(stringWriter.toString(),  filePathName);
            
            }else{
                File file = new File(filePathName);
                m.marshal(beanObject, file);
                
            }
            
        } catch ( JAXBException ex) {
             throw new SaveXMLException(ex.getMessage());

        } 
        
    
   }
   
   /**
    * Guardar ficheros externos
    * Lleva encriptacion
    * @param filePathName
    * @param beanObject
    * @throws SaveXMLException 
    */
    @Override
   public  void saveJacobXMLToExport(String filePathName, Object beanObject) throws SaveXMLException{
 

        try {

            JAXBContext ctx = JAXBContext.newInstance(beanObject.getClass());
            Marshaller m = ctx.createMarshaller();
            m.setProperty("jaxb.formatted.output", true);
             
    
            File file = new File(filePathName);
            m.marshal(beanObject, file);
           
            
        } catch ( JAXBException ex) {
             throw new SaveXMLException(ex.getMessage());

        } 
        
    
   }   

    @Override
   public  void encriptToFile(String info, String filePathName) throws SaveXMLException{
          
       FileEncript.encript(info, filePathName);
   }
 
   
    @Override
   public  String unEncript(String filePath)
   {
        File  file = new File(filePath);
        String strResult = FileEncript.unencript(file);
        
        return strResult;
   }
   
   
   
   /**
    * 
    * @param fileInputStream
    * @param classtoLoad
    * @return
    * @throws Exception 
    */
    @Override
   public Object loadJacobXML(URL fileInputStream, Class classtoLoad) throws Exception
   {

        Object resultBean;
        try 
        {

            JAXBContext ctx = JAXBContext.newInstance(classtoLoad);
            Unmarshaller u = ctx.createUnmarshaller(); 
            resultBean =  u.unmarshal(fileInputStream);
            
        } catch (JAXBException ex) {
            throw new  Exception(ex.getMessage());
        }

        return resultBean;

    }   

    @Override
    public Object loadJacobXMLNE(String xmlFilePath, Class classtoLoad) throws LoadXMLException {
        return loadJacobXML(new File(xmlFilePath), classtoLoad, false);
    }

    @Override
    public void saveJacobXMLNE(String filePathName, Object beanObject) throws SaveXMLException {
        saveJacobXML(filePathName, beanObject, false);
    }
   
   /**
    * 
    * @param fileInputStream
    * @param classtoLoad
    * @return
    * @throws Exception 
    *//**
   public  Object loadJacobXML(URL fileInputStream, Class classtoLoad) throws Exception{

         Object resultBean;
        try {

            JAXBContext ctx = JAXBContext.newInstance(classtoLoad);
            Unmarshaller u = ctx.createUnmarshaller(); 
            resultBean =  u.unmarshal(fileInputStream);
             
             

        } catch (Exception ex) {
            throw new  Exception(ex.getMessage());
        }

        return resultBean;

    }   */

    
	
}
