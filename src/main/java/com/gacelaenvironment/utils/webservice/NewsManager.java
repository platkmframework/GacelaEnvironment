/*
 * Copyright 2015 Gacela Environment, Inc. All rights reserved.
 * Gacela Environment PROPRIETARY/CONFIDENTIAL. Use is subject to license terms.
 */


package com.gacelaenvironment.utils.webservice;

import com.gacelaenvironment.utils.conexion.InternetConnectionException;
import com.gacelaenvironment.utils.conexion.InternetConnectionManager;
import com.gacelaenvironment.utils.file.ConfigurationFilesManager;
import com.gacelaenvironment.utils.internet.GacelaWebSiteInfo;

/**
 *
 * @author Eduardo IT
 */
public class NewsManager {
    
    private NewsManager() {
    }
    
    public static NewsManager getInstance() {
        return NewsManagerHolder.INSTANCE;
    }
    
    
    /**
     * se guarda si hay nuevas noticias o no
     * si error se guarda que hubo error
     * Util para la informacion de la ventana de welcome
     * @return 
     */
    public boolean checkForNews(){
        
        boolean bnew = false;
        try {
        
            String strNews = InternetConnectionManager.getInstance().httpCall(GacelaWebSiteInfo.C_USER_CHECK_NEWS_PHP_PAGE, null);
        
            bnew = "1".equals(strNews);
            
            ConfigurationFilesManager.getInstance().saveGlobalProperty(ConfigurationFilesManager.C_KEY_GLOBAL_PROPERTIES_SHOW_NEWS_LABEL,String.valueOf(bnew));
            ConfigurationFilesManager.getInstance().saveGlobalProperty(ConfigurationFilesManager.C_KEY_GLOBAL_PROPERTIES_CONNECTION_ERROR,"false");
            
        } catch (InternetConnectionException ex) {
            // Logger.getLogger(NewsManager.class.getName()).log(Level.SEVERE, null, ex);
            ConfigurationFilesManager.getInstance().saveGlobalProperty(ConfigurationFilesManager.C_KEY_GLOBAL_PROPERTIES_CONNECTION_ERROR,"true");
            
        }
        
        
        return bnew;
    
    }
    
    
//    public List<NewsBean> getNewsFromLocal(){
//        //salvar en las configuraciones
//        List<NewsBean> listCurrentNewsBean = ConfigurationFilesManager.getInstance().getNewsBean();
//        return listCurrentNewsBean;
//    }
//    
//    
//    public void setShowNewInfoLabel(boolean auto){
//    
//        ConfigurationFilesManager.getInstance().saveGlobalProperty(ConfigurationFilesManager.C_KEY_GLOBAL_PROPERTIES_SHOW_NEWS_LABEL,String.valueOf(auto));
//        
//    }
//    
//    public boolean isShowNewInfoLabel(){
//    
//        String showNewInfoLabel = ConfigurationFilesManager.getInstance().getGlobalProperty(ConfigurationFilesManager.C_KEY_GLOBAL_PROPERTIES_SHOW_NEWS_LABEL);
//        return (StringUtils.isEmpty(showNewInfoLabel)|| "true".equals(showNewInfoLabel));
//    }    
//    
//    public void setAutomaticUpdate(boolean auto){
//    
//        ConfigurationFilesManager.getInstance().saveGlobalProperty(ConfigurationFilesManager.C_KEY_GLOBAL_PROPERTIES_AUTOTATIC_UPDATE_NEWS,String.valueOf(auto));
//        
//    }
//    
//    public boolean isAutomaticUpdate(){
//    
//        String automaticUpdate = ConfigurationFilesManager.getInstance().getGlobalProperty(ConfigurationFilesManager.C_KEY_GLOBAL_PROPERTIES_AUTOTATIC_UPDATE_NEWS);
//        return (StringUtils.isEmpty(automaticUpdate)|| "true".equals(automaticUpdate));
//    }
//    
//    public List<NewsBean> getNewsFromServer(){
//        
//        List<NewsBean> listNews = new ArrayList<NewsBean>();
//         
//        String strNews = InternetConnectionManager.getInstance().httpCall("http://localhost/index/genv_news.php", null);
//        if(StringUtils.isNotEmpty(strNews)){
//            
//            String[] strList = strNews.split(",");
//            
//            if(strList != null && strList.length>0){
//                
//                for (int i = strList.length; i >0 ; i--) {
//                    String[] strRow  = strList[i-1].split("-");
//                    NewsBean newsBean = new NewsBean();
//                    newsBean.setTitle(strRow[0]);
//                    newsBean.setUrl(strRow[1]);
//                    listNews.add(newsBean);
//                }
//                
//            }
//            
//        }
//        
//        //salvar en las configuraciones
//        List<NewsBean> listCurrentNewsBean = ConfigurationFilesManager.getInstance().getNewsBean();
//        if(listCurrentNewsBean==null){
//            listCurrentNewsBean = new ArrayList<NewsBean>();
//        }
//        //las nuevas al principio
//        listNews.addAll(listCurrentNewsBean);
//
//        ConfigurationFilesManager.getInstance().saveNews(listNews);
//        
//      
//        return listNews;
//        
//    }
    
    private static class NewsManagerHolder {

        private static final NewsManager INSTANCE = new NewsManager();
    }
}
