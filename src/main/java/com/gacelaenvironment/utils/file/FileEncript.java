/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.gacelaenvironment.utils.file;

import java.io.*;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.apache.commons.io.FileUtils;

/**
 *
 * @author Eduardo IT
 */
public class FileEncript {
    
    public static void encript(String content, String filePathName )
    {
        try {
            
            content = FileContentEncript.encrypt(content);
            File file1 = new File(filePathName);   
            FileUtils.writeStringToFile(file1, content, "UTF-8");
        
        } catch (IOException ex) {
            Logger.getLogger(FileEncript.class.getName()).log(Level.SEVERE, null, ex);
        } catch (Exception ex) {
            Logger.getLogger(FileEncript.class.getName()).log(Level.SEVERE, null, ex);
        }
    
    }
    
     public static String unencript(File file1)
    {
        String unValue = "";
        try {
            String content = FileUtils.readFileToString(file1, "UTF-8");
            try {
                unValue =  FileContentEncript.decrypt(content);
            
            } catch (Exception ex) {
                Logger.getLogger(FileEncript.class.getName()).log(Level.SEVERE, null, ex);
            }
        
        } catch (IOException ex) {
            Logger.getLogger(FileEncript.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        return unValue;
        
    }
//    
//  public static void encript(String clave,  byte[] xmlByte, String outFile)
//   { 
//      
//        boolean encriptar = true;
//      //COMANDO 1 o COMANDO 2  
//    //leer clave por teclado
//    try{ 
//      
//         //pasar clave a la clase SecretKey
//      try{
//       SecretKeyFactory skf = SecretKeyFactory.getInstance("DES");
//       DESKeySpec kspec = new DESKeySpec(clave.getBytes());
//       SecretKey ks = skf.generateSecret(kspec);
//      
//      //Inicializar el cifrado
//         
//            Cipher cifrado = Cipher.getInstance("DES");
//         
//            //Escojo modo cifrado o descifrado segun sea el caso
//         
//            if (encriptar){
//               cifrado.init(Cipher.ENCRYPT_MODE, ks);}//MODO CIFRAR
//            else{
//               cifrado.init(Cipher.DECRYPT_MODE, ks);}//MODO DESCIFRAR
//
//                
//            OutputStream fich_out = new FileOutputStream ( outFile );
//          
//            byte[] bloque_cifrado = cifrado.update(xmlByte);
//           // bloque_cifrado = cifrado.doFinal();
//            String textoCifrado   = new String(bloque_cifrado,"ISO-8859-1") + new String(cifrado.doFinal(),"ISO-8859-1") ; 
//             
//            //ISO-8859-1 es ISO-Latin-1
//         
//            fich_out.write(textoCifrado.getBytes("ISO-8859-1"));//escribir fichero
//            fich_out.flush();
//            fich_out.close();
//           
//         }
//         //pasar clave a la clase SecretKey
//         catch(java.security.InvalidKeyException | java.security.spec.InvalidKeySpecException | java.security.NoSuchAlgorithmException ike) {}
//         }
//         //leer del teclado la clave como String
//         catch( IOException | BadPaddingException | IllegalBlockSizeException | NoSuchPaddingException ioex) {
//             Logger.getLogger("gacelaEnvironmentCaseToolErrors").log(Level.SEVERE, null, ioex);
//         }
//      }
//  
//  
//  public static String   unencript(String clave,  FileInputStream  archivo)
//   {
//   String textoCifrado = new String();
//        boolean encriptar = false;
//      String comando1 = "-c";
//      String comando2 = "-d";
//      
//      //COMANDO 1 o COMANDO 2  
//    //leer clave por teclado
//    try{ 
//      
//         //pasar clave a la clase SecretKey
//     
//       SecretKeyFactory skf = SecretKeyFactory.getInstance("DES");
//       DESKeySpec kspec = new DESKeySpec(clave.getBytes());
//       SecretKey ks = skf.generateSecret(kspec);
//      
//      //Inicializar el cifrado
//          
//            Cipher cifrado = Cipher.getInstance("DES");
//         
//            //Escojo modo cifrado o descifrado segun sea el caso
//         
//            if (encriptar){
//               cifrado.init(Cipher.ENCRYPT_MODE, ks);}//MODO CIFRAR
//            else{
//               cifrado.init(Cipher.DECRYPT_MODE, ks);}//MODO DESCIFRAR
//
//               
//            //Leer fichero   
//         
//            byte[] buffer = new byte[1024];
//            byte[] bloque_cifrado;
//            
//            int fin_archivo = -1;
//            int leidos;//numero de bytes leidos
//         
//            leidos = archivo.read(buffer);
//         
//            while( leidos != fin_archivo ) {
//               bloque_cifrado = cifrado.update(buffer,0,leidos);
//               textoCifrado = textoCifrado + new String(bloque_cifrado,"ISO-8859-1");
//               leidos = archivo.read(buffer);         
//            }
//         
//            archivo.close();
//         
//            bloque_cifrado = cifrado.doFinal();
//            textoCifrado = textoCifrado + new String(bloque_cifrado,"ISO-8859-1");
//            //ISO-8859-1 es ISO-Latin-1
//          
//         
//         
//         }
//         //pasar clave a la clase SecretKey
//         catch( IOException | InvalidKeyException | NoSuchAlgorithmException | InvalidKeySpecException | BadPaddingException | IllegalBlockSizeException | NoSuchPaddingException ike) {
//          Logger.getLogger("gacelaEnvironmentCaseToolErrors").log(Level.SEVERE, null, ike);
//         } 
//    
//    
//        return textoCifrado;
//    }  
//       
//  
//  
//public static String   unencript(String clave,  byte[]  archivo)
//   {
//   String textoCifrado = new String();
//        boolean encriptar = false;
//      String comando1 = "-c";
//      String comando2 = "-d";
//      
//      //COMANDO 1 o COMANDO 2  
//    //leer clave por teclado
//    try{ 
//      
//         //pasar clave a la clase SecretKey
//     
//       SecretKeyFactory skf = SecretKeyFactory.getInstance("DES");
//       DESKeySpec kspec = new DESKeySpec(clave.getBytes());
//       SecretKey ks = skf.generateSecret(kspec);
//      
//      //Inicializar el cifrado
//          
//            Cipher cifrado = Cipher.getInstance("DES");
//         
//            //Escojo modo cifrado o descifrado segun sea el caso
//         
//            if (encriptar){
//               cifrado.init(Cipher.ENCRYPT_MODE, ks);}//MODO CIFRAR
//            else{
//               cifrado.init(Cipher.DECRYPT_MODE, ks);}//MODO DESCIFRAR
//
//               
//            byte[] bloque_cifrado = cifrado.update(archivo);
//            textoCifrado =  new String(bloque_cifrado,"ISO-8859-1")+ new String(cifrado.doFinal(),"ISO-8859-1");
//          
//                 
//         }
//         //pasar clave a la clase SecretKey
//         catch( NoSuchAlgorithmException | InvalidKeyException | InvalidKeySpecException | NoSuchPaddingException | UnsupportedEncodingException | IllegalBlockSizeException | BadPaddingException ike) {
//          Logger.getLogger("gacelaEnvironmentCaseToolErrors").log(Level.SEVERE, null, ike);
//         } 
//    
//    
//        return textoCifrado;
//    }  
  
  
    
}
