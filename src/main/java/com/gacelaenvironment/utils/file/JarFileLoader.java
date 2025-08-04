/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.gacelaenvironment.utils.file;

import com.gacelaenvironment.utils.exceptions.JarNotFoundException;
import java.io.File;
import java.net.URL;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.URLClassLoader;
import java.net.MalformedURLException;
 
public class JarFileLoader   {
    
    private static JarFileLoader jarFileLoader; 
    private static final Class[] parameters = new Class[] { URL.class };
    
    private JarFileLoader ( ){  
        
    }
 
    public static JarFileLoader getInstance(){ 
        if(jarFileLoader==null){
            jarFileLoader = new JarFileLoader();
        }
        return jarFileLoader;
    }
    
//    public void addFile (String path) throws MalformedURLException{
//        String urlPath = "jar:file:/" + path + "!/";
//        uRLClassLoader.addURL (new URL (urlPath));
//    }
 
    public void load (String  jarPathName, String className) throws JarNotFoundException{
        try { 
            
            Class.forName (className);
        
        }catch (ClassNotFoundException ex){ 
            System.out.print(ex.getMessage());
            
            File f = new File(jarPathName);
            if(!f.exists() || !f.isFile()){
                throw new JarNotFoundException("Jar File not found in reposoitory");
            }
            try { 
                URLClassLoader uRLClassLoader = (URLClassLoader) ClassLoader.getSystemClassLoader();
                Class sysclass = URLClassLoader.class;
                 
                try {
                  Method method = sysclass.getDeclaredMethod("addURL", parameters);
                  method.setAccessible(true);
                  method.invoke(uRLClassLoader, new Object[] {   f.toURI().toURL() });
            } catch (IllegalAccessException | IllegalArgumentException | NoSuchMethodException | SecurityException | InvocationTargetException | MalformedURLException t) {
                  throw new IOException("Error, could not add URL to system classloader");
            }
                
                
            }catch (IOException ex1) { 
              System.out.print(ex1.getMessage());
            }
        }
   }
} 
