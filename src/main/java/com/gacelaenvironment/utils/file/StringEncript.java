/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.gacelaenvironment.utils.file;

import java.util.logging.Level;
import java.util.logging.Logger;
import javax.crypto.*;
import javax.crypto.spec.DESKeySpec; 
import org.apache.commons.lang3.StringUtils;

/**
 *
 * @author Eduardo IT
 */
public class StringEncript {
    
  
    /**
     * 
     * @param clave
     * @param txt
     * @return 
     */
    public static String encript(String clave,   String txt){ 

    //COMANDO 1 o COMANDO 2  
    //leer clave por teclado
    String encriptResult = "";
    String textoDesifrado = "";
    
    if(StringUtils.isNotEmpty(txt)){

        try{ 

                SecretKeyFactory skf = SecretKeyFactory.getInstance("DES");
                DESKeySpec kspec = new DESKeySpec(clave.getBytes());
                SecretKey ks = skf.generateSecret(kspec);

                //Inicializar el cifrado
                Cipher cifrar = Cipher.getInstance("DES");
                cifrar.init(Cipher.ENCRYPT_MODE, ks);
                byte[] bloque_cifrado = cifrar.update(txt.getBytes("ISO-8859-1"));
                encriptResult   = new String(bloque_cifrado,"ISO-8859-1") + new String(cifrar.doFinal(),"ISO-8859-1") ; 


                
            //desifrar 
            Cipher desifrar = Cipher.getInstance("DES");
            desifrar.init(Cipher.DECRYPT_MODE, ks); 
            byte[] bloque_desifrado = desifrar.update(encriptResult.getBytes("ISO-8859-1"));
            textoDesifrado = new String(bloque_desifrado,"ISO-8859-1"); 
            
        }catch( Exception ioex) {
             Logger.getLogger("gacelaEnvironmentCaseToolErrors").log(Level.SEVERE, null, ioex);
        }

    }

    return textoDesifrado;

    }
  
  
  /**
   * 
   * @param clave
   * @param txt
   * @return 
   */
  public static String  unencript(String clave,  String txt){
        

    String textoDesifrado = txt;
    
    if(StringUtils.isNotEmpty(txt)){
         

        try{ 

            //pasar clave a la clase SecretKey

            SecretKeyFactory skf = SecretKeyFactory.getInstance("DES");
            DESKeySpec kspec = new DESKeySpec(clave.getBytes());
            SecretKey ks = skf.generateSecret(kspec);
 
            //desifrar 
            Cipher desifrar = Cipher.getInstance("DES");
            desifrar.init(Cipher.DECRYPT_MODE, ks); 
            byte[] bloque_desifrado = desifrar.update(txt.getBytes("ISO-8859-1"));
            textoDesifrado = new String(bloque_desifrado,"ISO-8859-1"); 
            
             
          
         
         
         }catch( Exception ike) {
            
            Logger.getLogger("gacelaEnvironmentCaseToolErrors").log(Level.SEVERE, null, ike);
         } 
        
    }

    return textoDesifrado;
    
  }
  
       
}    
 
