 

package com.gacelaenvironment.repository.database.vo;

import com.gacelaenvironment.repository.database.ConnectionInfo;
import com.gacelaenvironment.repository.language.Mapping;
import com.gacelaenvironment.utils.list.LogicRemoveList;
import com.gacelaenvironment.utils.list.NameVO; 
import com.gacelaenvironment.utils.list.ObjectMethodToProcess;
import java.util.ArrayList;
import java.util.List;


public class DataBaseConfigVO extends NameVO {
   
    protected String description; 
    protected LogicRemoveList<DbMappingVO> dbMapping;  
    protected LogicRemoveList<ConnectionInfoVO> connectionInfo;
    protected List<DatabaseLanguageMappingVO> databaseLanguageMapping;
    
    protected String jarFileName;
    protected boolean relativeJarPath;
    protected String solutionServerURL; 
    protected String solutionDatabaseURL;    
    protected String solutionDriver;    
    protected String solutionDefaultPort;
    protected String solutionScriptClassName;
    
    public DataBaseConfigVO() 
    {
        
        addObjectMethodToProcess("dbMapping",ObjectMethodToProcess.C_RETURN_LIST, false,true,false);
        addObjectMethodToProcess("connectionInfo",ObjectMethodToProcess.C_RETURN_LIST, false,true,false);
        addObjectMethodToProcess("databaseLanguageMapping",ObjectMethodToProcess.C_RETURN_LIST, false,true,false);
        
        this.listAttributesName.add("solutionDatabaseURL");
        this.listAttributesName.add("solutionDriver");
        this.listAttributesName.add("solutionServerURL");
        this.listAttributesName.add("solutionDefaultPort");
        this.listAttributesName.add("solutionScriptClassName"); 
    }
 

    /**
     * Gets the value of the description property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDescription() {
        return description;
    }

    /**
     * Sets the value of the description property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDescription(String value) {
        this.description = value;
    }

    /**
     * Gets the value of the mapping property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the mapping property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getMapping().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link Mapping }
     * 
     * 
     * @return 
     */
    public List<DbMappingVO> getDbMapping() {
        if (dbMapping == null) {
            dbMapping = new LogicRemoveList<>();
        }
        return this.dbMapping;
    }

     

    /**
     * Gets the value of the connectionInfo property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the connectionInfo property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getConnectionInfo().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ConnectionInfo }
     * 
     * 
     * @return 
     */
    public LogicRemoveList<ConnectionInfoVO> getConnectionInfo () {
        if (connectionInfo == null) {
            connectionInfo  = new LogicRemoveList<>();
        }
        return this.connectionInfo ;
    }
    
    
 public List<DatabaseLanguageMappingVO> getDatabaseLanguageMapping() {
        if (databaseLanguageMapping == null) {
            databaseLanguageMapping = new ArrayList<>();
        }
        return this.databaseLanguageMapping;
    }

    public String getJarFileName() {
        return jarFileName;
    }

    public void setJarFileName(String jarFileName) {
        this.jarFileName = jarFileName;
    }

    public boolean isRelativeJarPath() {
        return relativeJarPath;
    }

    public void setRelativeJarPath(boolean relativeJarPath) {
        this.relativeJarPath = relativeJarPath;
    }

    public String getSolutionServerURL() {
        return solutionServerURL;
    }

    public void setSolutionServerURL(String solutionServerURL) {
        this.solutionServerURL = solutionServerURL;
    }

    public String getSolutionDatabaseURL() {
        return solutionDatabaseURL;
    }

    public void setSolutionDatabaseURL(String solutionDatabaseURL) {
        this.solutionDatabaseURL = solutionDatabaseURL;
    }

    public String getSolutionDriver() {
        return solutionDriver;
    }

    public void setSolutionDriver(String solutionDriver) {
        this.solutionDriver = solutionDriver;
    }

    public String getSolutionDefaultPort() {
        return solutionDefaultPort;
    }

    public void setSolutionDefaultPort(String solutionDefaultPort) {
        this.solutionDefaultPort = solutionDefaultPort;
    }

    public String getSolutionScriptClassName() {
        return solutionScriptClassName;
    }

    public void setSolutionScriptClassName(String solutionScriptClassName) {
        this.solutionScriptClassName = solutionScriptClassName;
    }
 
 
 
 
 
}

