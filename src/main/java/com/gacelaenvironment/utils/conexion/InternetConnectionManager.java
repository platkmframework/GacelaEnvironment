/*
 * Copyright 2015 Gacela Environment, Inc. All rights reserved.
 * Gacela Environment PROPRIETARY/CONFIDENTIAL. Use is subject to license terms.
 */


package com.gacelaenvironment.utils.conexion;

import com.gacelaenvironment.utils.clone.Base64Util;
import com.gacelaenvironment.utils.file.ConfigurationFilesManager;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintStream;
import java.net.HttpURLConnection;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.URI;
import java.net.URL;
import java.net.URLConnection;
import java.util.Iterator;
import java.util.Map;

/**
 *
 * @author Eduardo IT
 */
public class InternetConnectionManager {
    
    private InternetConnectionManager() {
    }
    
    
    public void saveInternetConfiguracion(InternetConfigurationBean internetConfigurationBean){
    
        ConfigurationFilesManager.getInstance().saveInternetConfigurationBean(internetConfigurationBean);
    }
    
    public InternetConfigurationBean getInternetConfiguracion(){
    
       return ConfigurationFilesManager.getInstance().getInternetConfiguration();
    }    
    
    public String httpCall(String url, Map<String,String> parameters)throws InternetConnectionException{
          
        StringBuilder stringBuilder = new StringBuilder();
        
        try {
            
            URLConnection urlConnection =  resolveUrlConnection(url);
            
            if(parameters!=null && parameters.size()>0){
                // activate the output
                urlConnection.setDoOutput(true); 
                PrintStream ps = new PrintStream(urlConnection.getOutputStream());
                // send your parameters to your site
                String amp = "";
                for (Iterator<String> it = parameters.keySet().iterator(); it.hasNext();) {
                    String key = it.next();
                    String value = parameters.get(key);
                    ps.print( amp + key + "=" + value); 
                    amp = "&";
                } 
            }
            
            urlConnection.connect();
                
            // we have to get the input stream in order to actually send the request
            BufferedReader in = new BufferedReader(new InputStreamReader(urlConnection.getInputStream()));
            String line = null;
            while ((line = in.readLine()) != null) {
                stringBuilder.append(line);
            }              
            
            
            
        } catch (Exception ex) {
            throw new InternetConnectionException(ex.getMessage());
        }
        
        
        
        return stringBuilder.toString();
    }
    
    private URLConnection resolveUrlConnection(String strURL) throws InternetConnectionException{
        
        URLConnection urlConnection = null;
        
        try{
            InternetConfigurationBean internetConfigurationBean = ConfigurationFilesManager.getInstance().getInternetConfiguration();

            if(internetConfigurationBean != null){

                if(internetConfigurationBean.isNoProxy()){

                    URL url = new URL(strURL);
                    urlConnection = url.openConnection(Proxy.NO_PROXY);            

                }else if(internetConfigurationBean.isSystemProxy()){

                    System.setProperty("java.net.useSystemProxies", "true");
                    Proxy proxy = (Proxy) ProxySelector.getDefault().
                                        select(new URI(strURL)).iterator().next();                

                    URL url = new URL(strURL);
                    urlConnection = url.openConnection(proxy); 

                }else if(internetConfigurationBean.isCustomProxy()){

                    Proxy proxy = new Proxy(Proxy.Type.HTTP, new InetSocketAddress(internetConfigurationBean.getProxyUrl(), new Integer(internetConfigurationBean.getProxyPort())));
                    URL url = new URL(strURL);
                    urlConnection = url.openConnection(proxy);

                    if(internetConfigurationBean.isAuthenticationRequired()){
                      
                       String encoded = Base64Util.encodeToString(internetConfigurationBean.getUserName() + ":" + internetConfigurationBean.getPassword());
                       ((HttpURLConnection)urlConnection).setRequestProperty("Proxy-Authorization", "Basic " + encoded);               
                    }

                }
  
             }
            
        }catch (Exception ex) {
            throw new InternetConnectionException(ex.getMessage());
        }
        
        return urlConnection;
    }
    
    
    
    
    
    
    
    
    
    
    public static InternetConnectionManager getInstance() {
        return InternetConnectionManagerHolder.INSTANCE;
    }

    
    private static class InternetConnectionManagerHolder {

        private static final InternetConnectionManager INSTANCE = new InternetConnectionManager();
    }
}
