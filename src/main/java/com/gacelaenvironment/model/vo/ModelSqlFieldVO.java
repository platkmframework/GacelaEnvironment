package com.gacelaenvironment.model.vo;
 
import com.gacelaenvironment.utils.list.NameVO;

public class ModelSqlFieldVO extends NameVO{

    
    protected String id;
    
    protected String name;
    
    protected String comment;
    
    protected String parentId;
    
    protected String alias;
    
    protected String dbFieldId;
    
    protected String dbTableId;
    
    protected String sortType;

    

    /**
     * Gets the value of the comment property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getComment() {
        return comment;
    }

    /**
     * Sets the value of the comment property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setComment(String value) {
        this.comment = value;
    }

    /**
     * Gets the value of the parentId property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getParentId() {
        return parentId;
    }

    /**
     * Sets the value of the parentId property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setParentId(String value) {
        this.parentId = value;
    }

    /**
     * Gets the value of the alias property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAlias() {
        return alias;
    }

    /**
     * Sets the value of the alias property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAlias(String value) {
        this.alias = value;
    }

    /**
     * Gets the value of the dbFieldId property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDbFieldId() {
        return dbFieldId;
    }

    /**
     * Sets the value of the dbFieldId property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDbFieldId(String value) {
        this.dbFieldId = value;
    }

    /**
     * Gets the value of the dbTableId property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDbTableId() {
        return dbTableId;
    }

    /**
     * Sets the value of the dbTableId property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDbTableId(String value) {
        this.dbTableId = value;
    }

    /**
     * Gets the value of the sortType property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSortType() {
        return sortType;
    }

    /**
     * Sets the value of the sortType property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSortType(String value) {
        this.sortType = value;
    }

}
