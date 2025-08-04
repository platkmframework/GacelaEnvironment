/*
 * Copyright 2015 Gacela Environment, Inc. All rights reserved.
 * Gacela Environment PROPRIETARY/CONFIDENTIAL. Use is subject to license terms.
 */

package com.gacelaenvironment.utils.file;


 
import java.io.IOException;
import java.util.ArrayList; 
import java.util.Iterator;
import java.io.InputStream;
import java.net.URL;
import java.util.Enumeration;
import java.util.logging.Level;
import java.util.logging.Logger;

 
public class ResourceManager {
	protected static ArrayList classloaders = null;
 
        
    public static void addClassLoader(ClassLoader loader) {
            getInternalClassLoaders().add(loader);
    }

    public static Iterator getClassLoaders() {
            return getInternalClassLoaders().iterator();
    }
    protected static ArrayList getInternalClassLoaders() {
            if ( classloaders == null || classloaders.isEmpty() ) {
                    classloaders = new ArrayList();
                    classloaders.add(ResourceManager.class.getClassLoader());
            }
            return classloaders;
    }

    public static InputStream getResourceAsStream(String name) { 
            InputStream stream = null;
            Iterator loaders = getClassLoaders();
            while (loaders.hasNext()) {
                    ClassLoader loader = (ClassLoader) loaders.next(); 
                    stream = loader.getResourceAsStream(name);
                    if (stream != null) {
                            return stream;
                    }
            } 
            return null;
    }
    
    
    public static URL getResourceAsURl(String name) { 
            URL stream = null;
            Iterator loaders = getClassLoaders();
            while (loaders.hasNext()) {
                    ClassLoader loader = (ClassLoader) loaders.next(); 
                    stream = loader.getResource(name);
                    if (stream != null) {
                            return stream;
                    }
            } 
            return null;
    }
    
    public static  Enumeration<URL> getResourcesAsURl(String name) { 
            Enumeration<URL> stream = null;
            Iterator loaders = getClassLoaders();
            while (loaders.hasNext()) {
            try {
                ClassLoader loader = (ClassLoader) loaders.next(); 
                stream = loader.getResources(name);
                if (stream != null) {
                        return stream;
                }
            } catch (IOException ex) {
                Logger.getLogger(IOException.class.getName()).log(Level.SEVERE, null, ex);
            }
            } 
            return null;
    }
    
    
}

 
