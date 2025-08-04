/*
 * Copyright 2015 Gacela Environment, Inc. All rights reserved.
 * Gacela Environment PROPRIETARY/CONFIDENTIAL. Use is subject to license terms.
 */


package com.gacelaenvironment.utils.issue;

import com.gacelaenvironment.utils.conexion.InternetConnectionException;
import com.gacelaenvironment.utils.conexion.InternetConnectionManager;
import com.gacelaenvironment.utils.file.ConfigurationFilesManager; 
import com.gacelaenvironment.utils.internet.GacelaWebSiteInfo;
import com.gacelaenvironment.utils.message.GlobalMessageBundle;
import java.util.HashMap;
import java.util.Map;
import java.util.ResourceBundle;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import org.apache.commons.lang3.StringUtils;

/**
 *
 * @author Eduardo IT
 */
public class IssueReportManager {
    
    
    public static final String C_USER_NAME = "CHECK_USER_NAME"; 
    public static final String C_USER_PASSWORD = "CHECK_USER_PASSWORD";
    
    private String password = null;
    
    
    private IssueReportManager() {
    }
    
    
    public boolean hasUserAndPassword() {
        return StringUtils.isNotEmpty(getUserName()) && StringUtils.isNotEmpty(getPassword());
    }    
    
    public String getUserName(){
        return ConfigurationFilesManager.getInstance().getGlobalProperty(C_USER_NAME);
    }
    
    public String getPassword(){
        return password;
    }
    
 
    
    
    /**
     * 
     * @param userName
     * @param password 
     */
    public void setUserName(String userName){
        ConfigurationFilesManager.getInstance().saveGlobalProperty(C_USER_NAME, userName);
    }

    public void setPassword(String password) {
        this.password = password;
    }
    
    
    
    /**
     * 
     * @param userName
     * @param password
     * @param txt
     * @return
     * @throws InternetConnectionException 
     */
    public boolean sendIssue(  String subject, String issue) throws InternetConnectionException{
         
        
        Map<String,String> parameters = new HashMap<String, String>();
        parameters.put(C_USER_NAME, getUserName());
        parameters.put(C_USER_PASSWORD, getPassword());
        parameters.put("ISSUE_SUBJECT", subject);
        parameters.put("ISSUE_TEXT", issue);
        
        String response = InternetConnectionManager.getInstance().httpCall(GacelaWebSiteInfo.C_ISSUE_PHP_PAGE, parameters);
        
        
        return "0".equals(response);
        
    }
    
    
    public boolean checkUserRegister(String strUser, String strPassword ) throws InternetConnectionException{
         
        
        Map<String,String> parameters = new HashMap<String, String>();
        parameters.put(C_USER_NAME, strUser);
        parameters.put(C_USER_PASSWORD, strPassword);
        
        String response = InternetConnectionManager.getInstance().httpCall(GacelaWebSiteInfo.C_USER_REGISTERED_PHP_PAGE, parameters);
        
        if("0".equals(response)){
            setUserName(strUser);
            setPassword(strPassword);
            return true;
        }else{
        
            return false;
        }
    }    
    
    
    /**
     * 
     * @param userName
     * @param password
     * @param txt
     * @return
     * @throws InternetConnectionException 
     */
    public boolean checkUserRegister( ) throws InternetConnectionException{
         
        
        Map<String,String> parameters = new HashMap<String, String>();
        parameters.put(C_USER_NAME, getUserName());
        parameters.put(C_USER_PASSWORD, getPassword());
        
        String response = InternetConnectionManager.getInstance().httpCall(GacelaWebSiteInfo.C_USER_REGISTERED_PHP_PAGE, parameters);
        
        
        return "0".equals(response);
        
    }    
    
    
    
    public void openIssueDialog(JFrame parent){
     
        //is existe informacion de conexion abrir la ventana de envio
        //sino la ventana de conexion 
        if(!IssueReportManager.getInstance().hasUserAndPassword()){
            
            ConnectDialog connectDialog = new ConnectDialog(parent, true);
            connectDialog.setVisible(true);

            if(connectDialog.ok){
                IssueReportDialog issueReportDialog = new  IssueReportDialog(parent, true); 
                issueReportDialog.setVisible(true);
            }

        }else{
                try {

                    if (IssueReportManager.getInstance().checkUserRegister()){

                        IssueReportDialog issueReportDialog = new  IssueReportDialog(null, true); 
                        issueReportDialog.setVisible(true);

                    }else{

                        // error en usuario password otorgados
                        ConnectDialog connectDialog = new ConnectDialog(parent, true); 
                        connectDialog.setVisible(true);

                        if(connectDialog.ok){
                            IssueReportDialog issueReportDialog = new  IssueReportDialog(parent, true); 
                            issueReportDialog.setVisible(true);
                        }                    

                    }
                } catch (InternetConnectionException ex) {
                     //error en datos de conexion ir a ayuda conexion
                    ResourceBundle resourceBundle = GlobalMessageBundle.instance().getMessageGlobalBundle("gacelaEnvironment");

                    JOptionPane.showMessageDialog(parent,
                                resourceBundle.getString("msgErrorInternetConnection"),resourceBundle.getString("dlgErrorTitle"),
                                    JOptionPane.ERROR_MESSAGE);
                }
        }    
    
    
    
    
    
    }
    
    
    
    public static IssueReportManager getInstance() {
        return IssueReportManagerHolder.INSTANCE;
    }


    
    private static class IssueReportManagerHolder {

        private static final IssueReportManager INSTANCE = new IssueReportManager();
    }
}
