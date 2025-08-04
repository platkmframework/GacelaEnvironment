/*
 * Copyright 2015 Gacela Environment, Inc. All rights reserved.
 * Gacela Environment PROPRIETARY/CONFIDENTIAL. Use is subject to license terms.
 */


package com.gacelaenvironment.utils.file;

import com.gacelaenvironment.utils.conexion.InternetConfigurationBean;
import com.gacelaenvironment.utils.webservice.NewsBean;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Properties;

/**
 *
 * @author Eduardo IT
 */
public class ConfigurationFilesManager {
    
    public static final String clave = "ADFDFDFF-C'C''EENRUSA;PEE. *.dlder3434348*df88#)@()@)!_$($3ap.eere";
    
    public static final String C_CONF_REPOSITORY_FILE_NAME   = "projects.conf";
    public static final String C_I_CONF_FILE_NAME = "ic.conf";
    public static final String C_NEWS_FILE_NAME   = "news.conf";
    public static final String C_GLOBAL_PROPERTIES_FILE_NAME   = "properties.conf";
     
    
    public static final String C_KEY_GLOBAL_PROPERTIES_AUTOTATIC_UPDATE_NEWS = "KEY_GLOBAL_PROPERTIES_AUTOTATIC_UPDATE_NEWS";
    public static final String C_KEY_GLOBAL_PROPERTIES_SHOW_NEWS_LABEL = "KEY_GLOBAL_PROPERTIES_SHOW_NEWS_LABEL";
    public static final String C_KEY_GLOBAL_PROPERTIES_CONNECTION_ERROR = "KEY_GLOBAL_PROPERTIES_CONNECTION_ERROR";
    
    private InternetConfigurationBean internetConfigurationBean = null;
    private List<NewsBean> listNewsBean = null;
    Properties globalProperties = null;
    
    private ConfigurationFilesManager() {
        
        //REGISTROS POR DEFECTO
        RegisterFileManager.getInstance().register(C_CONF_REPOSITORY_FILE_NAME);
        RegisterFileManager.getInstance().register(C_I_CONF_FILE_NAME);
        RegisterFileManager.getInstance().register(C_NEWS_FILE_NAME);
        RegisterFileManager.getInstance().register(C_GLOBAL_PROPERTIES_FILE_NAME);
    
    }
    
       
    
    /**
     * 
     * @param key
     * @return 
     */
    public String getGlobalProperty(String key){
         
        String value = RegisterFileManager.getInstance().getInformation(C_GLOBAL_PROPERTIES_FILE_NAME, key);
        return value;
        
    }
    
    
    
    public void saveGlobalProperties(Map<Object, Object> mapProperties) {

        RegisterFileManager.getInstance().addInformation(C_GLOBAL_PROPERTIES_FILE_NAME, mapProperties);
        
    }
    
    /**
     * 
     * @param key
     * @param value 
     */
    public void saveGlobalProperty(String key, String value){
        
        RegisterFileManager.getInstance().addInformation(C_GLOBAL_PROPERTIES_FILE_NAME, key,value);
             
    }
    
    public String getReportPath(){
         
        String reportPath = RegisterFileManager.getInstance().getInformation(C_CONF_REPOSITORY_FILE_NAME, "repositoryPath");
        return reportPath;
        
    }
    
    public synchronized  List<NewsBean> getNewsBean(){
         
        if(listNewsBean == null){
            
            Properties properties = RegisterFileManager.getInstance().getInformation(C_NEWS_FILE_NAME);
            //ver si hay informacion de proxy
            if(properties!=null){
                
                listNewsBean = new ArrayList<>(); 
                for (Iterator<Object> it = properties.keySet().iterator(); it.hasNext();) {
                    String title = (String)it.next();
                    NewsBean  newsBean = new NewsBean();
                    newsBean.setTitle((String)title);
                    newsBean.setUrl(properties.getProperty(title));

                    listNewsBean.add(newsBean);
                    
                }
                
            }
        }
         
        return listNewsBean;
        
    }
    
    /**
     * 
     * @param plistNews 
     */
    public void saveNews(List<NewsBean> plistNews){
         
        if(plistNews!=null && plistNews.size()>0){
            
            Map<Object,Object> listStrNews = new HashMap<>();
            for (int i = 0; i < plistNews.size(); i++) {
                NewsBean newsBean = plistNews.get(i);
                listStrNews.put(newsBean.getTitle(), newsBean.getUrl());
            }
            RegisterFileManager.getInstance().addInformation(C_NEWS_FILE_NAME, listStrNews);
            
        }
        
    }
        
    
    public void saveRepositoryPath(String repoPath){ 
        RegisterFileManager.getInstance().addInformation(C_CONF_REPOSITORY_FILE_NAME, "repositoryPath",repoPath);
    }
    
    public InternetConfigurationBean getInternetConfiguration(){
         
        
        if(internetConfigurationBean==null){
            
            Properties properties = RegisterFileManager.getInstance().getInformation(C_I_CONF_FILE_NAME);
            //ver si hay informacion de proxy
            if(properties!=null ){
                
                internetConfigurationBean = new InternetConfigurationBean();
                internetConfigurationBean.setNoProxy(true);
                internetConfigurationBean.setNoProxy("true".equals(properties.get("noProxy")));
                internetConfigurationBean.setSystemProxy("true".equals(properties.get("systemProxy")));
                internetConfigurationBean.setCustomProxy("true".equals(properties.get("customProxy")));
                internetConfigurationBean.setProxyUrl((String)properties.get("proxyUrl"));
                internetConfigurationBean.setProxyPort((String)properties.get("proxyPort"));
                internetConfigurationBean.setUserName((String)properties.get("userName"));
                internetConfigurationBean.setPassword(StringEncript.unencript(clave, (String)properties.get("password")));
                internetConfigurationBean.setAuthenticationRequired("true".equals((String)properties.get("authenticationRequired")));
            
                }
            
            }else{
                //si no hay se crea
                RegisterFileManager.getInstance().addInformation(C_I_CONF_FILE_NAME, "noProxy","true");
                internetConfigurationBean = new InternetConfigurationBean();
                internetConfigurationBean.setNoProxy(true);
            }
          
        return internetConfigurationBean;
    }    
    
    public void saveInternetConfigurationBean(InternetConfigurationBean pInternetConfigurationBean){
         
        
        this.internetConfigurationBean = pInternetConfigurationBean;
        
        if(this.internetConfigurationBean!=null){
            Map<Object,Object> mapInternet = new HashMap<>();
            mapInternet.put("noProxy=", internetConfigurationBean.isNoProxy());
            mapInternet.put("systemProxy=", internetConfigurationBean.isSystemProxy());
            mapInternet.put("customProxy=", internetConfigurationBean.isCustomProxy());
            mapInternet.put("proxyUrl=", internetConfigurationBean.getProxyUrl());
            mapInternet.put("proxyPort=", internetConfigurationBean.getProxyPort());
            mapInternet.put("userName=", internetConfigurationBean.getProxyPort());
            mapInternet.put("password=", StringEncript.encript(clave, internetConfigurationBean.getPassword()));
              
            RegisterFileManager.getInstance().addInformation(C_I_CONF_FILE_NAME,mapInternet);
            
            
        }else{
            RegisterFileManager.getInstance().addInformation(C_I_CONF_FILE_NAME, "noProxy","true");
            //salvar por defecto
            internetConfigurationBean = new InternetConfigurationBean();
            internetConfigurationBean.setNoProxy(true);
        }
        
        
    }
    
    public static ConfigurationFilesManager getInstance() {
        return ConfigurationManagerHolder.INSTANCE;
    }
 

   
    
    


    
    private static class ConfigurationManagerHolder {

        private static final ConfigurationFilesManager INSTANCE = new ConfigurationFilesManager();
    }
}
