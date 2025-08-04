package com.gacelaenvironment.model.vo;

import com.gacelaenvironment.utils.list.LogicRemoveList;
import com.gacelaenvironment.utils.list.NameVO;
import com.gacelaenvironment.utils.list.ObjectMethodToProcess;
import java.util.ArrayList;
import java.util.List;

  
public class ComboScriptVO extends NameVO{
  
    protected String columnId; 
    protected String objectId; 
    protected List<String> descriptionColumnIds; 
    protected String sqlSentence; 
    protected LogicRemoveList<SqlParameterVO> sqlParameter;

    public ComboScriptVO() {
        
        getListAttributesName().add("columnId"); 
        getListAttributesName().add("objectId"); 
        getListAttributesName().add("sqlSentence"); 
        
        addObjectMethodToProcess("layoutField",ObjectMethodToProcess.C_RETURN_LIST, false,true,false);  
        addObjectMethodToProcess("descriptionColumnIds",ObjectMethodToProcess.C_RETURN_LIST, false,false,true);  
        
    }

     

    /**
     * Gets the value of the columnId property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getColumnId() {
        return columnId;
    }

    /**
     * Sets the value of the columnId property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setColumnId(String value) {
        this.columnId = value;
    }

    /**
     * Gets the value of the objectId property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getObjectId() {
        return objectId;
    }

    /**
     * Sets the value of the objectId property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setObjectId(String value) {
        this.objectId = value;
    }

    /**
     * Gets the value of the descriptionColumnIds property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the descriptionColumnIds property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getDescriptionColumnIds().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link String }
     * 
     * 
     * @return 
     */
    public List<String> getDescriptionColumnIds() {
        if (descriptionColumnIds == null) {
            descriptionColumnIds = new ArrayList<>();
        }
        return this.descriptionColumnIds;
    }

    /**
     * Gets the value of the sqlSentence property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSqlSentence() {
        return sqlSentence;
    }

    /**
     * Sets the value of the sqlSentence property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSqlSentence(String value) {
        this.sqlSentence = value;
    }

    /**
     * Gets the value of the sqlParameter property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the sqlParameter property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getSqlParameter().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link SqlParameter }
     * 
     * 
     * @return 
     */
    public LogicRemoveList<SqlParameterVO> getSqlParameter() {
        if (sqlParameter == null) {
            sqlParameter = new LogicRemoveList<>();
        }
        return this.sqlParameter;
    }

}
