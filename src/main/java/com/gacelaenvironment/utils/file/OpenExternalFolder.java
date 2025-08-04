/*
 * Copyright 2015 Gacela Environment, Inc. All rights reserved.
 * Gacela Environment PROPRIETARY/CONFIDENTIAL. Use is subject to license terms.
 */


package com.gacelaenvironment.utils.file;

import com.gacelaenvironment.utils.internet.BrowserLauncher;
import java.awt.Desktop;
import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author Eduardo IT
 */
public class OpenExternalFolder {
    
    
    public static void openWindowExplorer(File folder){
    
        if(folder!=null && folder.exists()&& folder.isDirectory()){
        
            try {
                if (Desktop.isDesktopSupported()) { 
                    Desktop.getDesktop().open(folder);
                }
            } catch(IOException e) {
            } 
            
        }
        
        
    }

    public static void openPdf(File file){
        
        try {
            if (Desktop.isDesktopSupported()) { 
                Desktop.getDesktop().open(file);
            }
        } catch(IOException e) {
            Logger.getLogger("customMessageHandler").log(Level.SEVERE, "{0} Error trying open a file", e.getMessage());
            
            try {

                 BrowserLauncher.openURL(file.getAbsolutePath());

            } catch (IOException ex) {
                 Logger.getLogger("customMessageHandler").log(Level.SEVERE, "{0} Error trying open a file", e.getMessage());        

            }            
        }  
        
    }
    /**
     * 
     * @param file
     */  
    public static void openHtmlDocument(File file){
        try {

             BrowserLauncher.openURL(file.getAbsolutePath());

        } catch (IOException ex) {
            Logger.getLogger("gacelaEnvironmentCaseToolErrors").log(Level.SEVERE, null, ex);        

        }        
    }
    
  
    
    public static void openDocument(File file){
     
        try {
            if (Desktop.isDesktopSupported()) { 
                Desktop.getDesktop().open(file);
            }
        } catch(IOException e) {
            Logger.getLogger("customMessageHandler").log(Level.SEVERE, null, "Error trying open a file");
        }        
 
    }  
    
    
    public static void launchURL(String url){
     
        try {
            if (Desktop.isDesktopSupported()) { 
                Desktop.getDesktop().browse(new URI(url));
            }
        } catch(IOException e) {
            Logger.getLogger("customMessageHandler").log(Level.SEVERE, null, "Error trying open a file");
        } catch (URISyntaxException ex) {
            Logger.getLogger(OpenExternalFolder.class.getName()).log(Level.SEVERE, null, ex);
        }        
 
    }     
    
}
