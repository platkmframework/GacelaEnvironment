/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.gacelaenvironment.utils.file;

import java.io.*;
import java.net.*;
import java.lang.reflect.*;


/**
 *
 * @author Eduardo IT
 */
public class LoadFileClassPath {
    
   private static final Class[] parameters = new Class[] { URL.class };

      public static void addFile(String s) throws IOException {
            File f = new File(s);
            addFile(f);
      }
      
      public static void addFile(File f) throws IOException {
            addURL(f.toURI());
      }

      public static void addURL(URI uri) throws IOException {

          URL  u = uri.toURL();
          
            URLClassLoader sysloader =
                  (URLClassLoader) ClassLoader.getSystemClassLoader();
            Class sysclass = URLClassLoader.class;

            try {
                  Method method = sysclass.getDeclaredMethod("addURL", parameters);
                  method.setAccessible(true);
                  method.invoke(sysloader, new Object[] { u });
                  
               
            } catch (NoSuchMethodException | SecurityException | IllegalAccessException | IllegalArgumentException | InvocationTargetException t) {
                  throw new IOException("Error, could not add URL to system classloader",t);
            }

      }
      
}
