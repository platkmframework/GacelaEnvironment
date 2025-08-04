/*
 * Copyright 2015 Gacela Environment, Inc. All rights reserved.
 * Gacela Environment PROPRIETARY/CONFIDENTIAL. Use is subject to license terms.
 */
package com.gacelaenvironment.project.vo;
  
import com.gacelaenvironment.utils.list.LogicRemoveList;
import com.gacelaenvironment.utils.list.NameVO; 
import com.gacelaenvironment.utils.list.ObjectMethodToProcess;
import java.util.ArrayList;
import java.util.List;

 
public class GacelaEnvironmentVO extends NameVO {
   
    protected String author; 
    protected String createdDate; 
    protected String description; 
    protected DatabaseConnectionVO databaseConnection; 
    protected LogicRemoveList<PropertyDataVO> propertyData;
    protected String arquitectureId;
    protected List<String> unSelectedGenerationIds;
    protected List<String> openedDiagramsOrder;
    protected String activetedDiagram;
    protected boolean activatedDiagramSimulation;
    protected List<String> inverseEngineUnselectedTables;
    protected String solutionId;
    
    
    public GacelaEnvironmentVO() {
        super();
        
        this.listAttributesName.add("activatedDiagramSimulation");
        this.listAttributesName.add("solutionId");
        
        
        addObjectMethodToProcess("databaseConnection",ObjectMethodToProcess.C_RETURN_OBJECT, false,true,false);
        addObjectMethodToProcess("propertyData",ObjectMethodToProcess.C_RETURN_LIST, false,true,false);
        addObjectMethodToProcess("unSelectedGenerationIds",ObjectMethodToProcess.C_RETURN_LIST, false,false,true);       
        addObjectMethodToProcess("openedDiagramsOrder",ObjectMethodToProcess.C_RETURN_LIST, false,false,true);       
        addObjectMethodToProcess("inverseEngineUnselectedTables",ObjectMethodToProcess.C_RETURN_LIST, false,false,true);       
    }
  

    /**
     * Gets the value of the author property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAuthor() {
        return author;
    }

    /**
     * Sets the value of the author property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAuthor(String value) {
        this.author = value;
    }

    /**
     * Gets the value of the createdDate property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCreatedDate() {
        return createdDate;
    }

    /**
     * Sets the value of the createdDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCreatedDate(String value) {
        this.createdDate = value;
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
     * Gets the value of the databaseConnection property.
     * 
     * @return
     *     possible object is
     *     {@link DatabaseConnection }
     *     
     */
    public DatabaseConnectionVO getDatabaseConnection() {
        return databaseConnection;
    }

    /**
     * Sets the value of the databaseConnection property.
     * 
     * @param value
     *     allowed object is
     *     {@link DatabaseConnection }
     *     
     */
    public void setDatabaseConnection(DatabaseConnectionVO value) {
        this.databaseConnection = value;
    }

    /**
     * Gets the value of the propertyData property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the propertyData property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getPropertyData().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link PropertyData }
     * 
     * 
     * @return 
     */
    public LogicRemoveList<PropertyDataVO> getPropertyData() {
        if (propertyData == null) {
            propertyData = new LogicRemoveList<>();
        }
        return this.propertyData;
    }

    public String getArquitectureId() {
        return arquitectureId;
    }

    public void setArquitectureId(String arquitectureId) {
        this.arquitectureId = arquitectureId;
    }
    
    public List<String> getUnSelectedGenerationIds() {
        if (unSelectedGenerationIds == null) {
            unSelectedGenerationIds = new ArrayList<>();
        }
        return this.unSelectedGenerationIds;
    }
    
    public List<String> getOpenedDiagramsOrder() {
        if (openedDiagramsOrder == null) {
            openedDiagramsOrder = new ArrayList<>();
        }
        return this.openedDiagramsOrder;
    }

    public String getActivetedDiagram() {
        return activetedDiagram;
    }

    public void setActivetedDiagram(String activetedDiagram) {
        this.activetedDiagram = activetedDiagram;
    }

    public boolean isActivatedDiagramSimulation() {
        return activatedDiagramSimulation;
    }

    public void setActivatedDiagramSimulation(boolean activatedDiagramSimulation) {
        this.activatedDiagramSimulation = activatedDiagramSimulation;
    }

    
    public List<String> getInverseEngineUnselectedTables() {
        if (inverseEngineUnselectedTables == null) {
            inverseEngineUnselectedTables = new ArrayList<>();
        }
        return this.inverseEngineUnselectedTables;
    } 

    public String getSolutionId() {
        return solutionId;
    }

    public void setSolutionId(String solutionId) {
        this.solutionId = solutionId;
    }
    
    
    
}
