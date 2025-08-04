package com.gacelaenvironment.model.vo;
 
import com.gacelaenvironment.model.vo.utils.ObjectVO; 
import java.util.List;


 
public class DbFieldVO  extends ObjectVO{
   
    protected String comment; 
    protected String defaultValue;
    protected boolean nullable;
    protected boolean pk;
    protected boolean autoIncrement; 
    protected String autoIncrementType; 
    protected String type;
    protected boolean unique;
    protected boolean fk; 
    protected String fkTableId; 
    protected String precision; 
    protected String scale; 
    protected String modelClassDiscriminatorId; 
    protected boolean createdByRelation;
    protected boolean defaultField;
    private List listSelectedRoles;
    private String languageFieldName;
    
    
    //usado en sesi
    private String oldName;
    
    public DbFieldVO() {
        
        super(); 
        
        getListAttributesName().add("comment");
        getListAttributesName().add("defaultValue");
        getListAttributesName().add("nullable");
        getListAttributesName().add("pk");
        getListAttributesName().add("autoIncrement");
        getListAttributesName().add("autoIncrementType");
        getListAttributesName().add("type");
        getListAttributesName().add("unique");
        getListAttributesName().add("fk");
        getListAttributesName().add("fkTableId");
        getListAttributesName().add("precision");
        getListAttributesName().add("scale");
        getListAttributesName().add("modelClassDiscriminatorId");
        getListAttributesName().add("createdByRelation");
        getListAttributesName().add("defaultField");
        getListAttributesName().add("languageFieldName");
        
        
    }
 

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
     * Gets the value of the defaultValue property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDefaultValue() {
        return defaultValue;
    }

    /**
     * Sets the value of the defaultValue property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDefaultValue(String value) {
        this.defaultValue = value;
    }

    /**
     * Gets the value of the nullable property.
     * 
     */
    public boolean isNullable() {
        return nullable;
    }

    /**
     * Sets the value of the nullable property.
     * 
     */
    public void setNullable(boolean value) {
        this.nullable = value;
    }

    /**
     * Gets the value of the pk property.
     * 
     */
    public boolean isPk() {
        return pk;
    }

    /**
     * Sets the value of the pk property.
     * 
     */
    public void setPk(boolean value) {
        this.pk = value;
    }

    /**
     * Gets the value of the autoIncrement property.
     * 
     */
    public boolean isAutoIncrement() {
        return autoIncrement;
    }

    /**
     * Sets the value of the autoIncrement property.
     * 
     */
    public void setAutoIncrement(boolean value) {
        this.autoIncrement = value;
    }

    /**
     * Gets the value of the autoIncrementType property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAutoIncrementType() {
        return autoIncrementType;
    }

    /**
     * Sets the value of the autoIncrementType property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAutoIncrementType(String value) {
        this.autoIncrementType = value;
    }

    /**
     * Gets the value of the type property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getType() {
        return type;
    }

    /**
     * Sets the value of the type property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setType(String value) {
        this.type = value;
    }

    /**
     * Gets the value of the unique property.
     * 
     */
    public boolean isUnique() {
        return unique;
    }

    /**
     * Sets the value of the unique property.
     * 
     */
    public void setUnique(boolean value) {
        this.unique = value;
    }

    /**
     * Gets the value of the fk property.
     * 
     */
    public boolean isFk() {
        return fk;
    }

    /**
     * Sets the value of the fk property.
     * 
     */
    public void setFk(boolean value) {
        this.fk = value;
    }

    /**
     * Gets the value of the fkTableId property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFkTableId() {
        return fkTableId;
    }

    /**
     * Sets the value of the fkTableId property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFkTableId(String value) {
        this.fkTableId = value;
    }

    /**
     * Gets the value of the precision property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPrecision() {
        if(precision == null )
            return "";
        else
        return precision;
    }

    /**
     * Sets the value of the precision property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPrecision(String value) {
        this.precision = value;
    }

    /**
     * Gets the value of the scale property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getScale() {
        return scale;
    }

    /**
     * Sets the value of the scale property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setScale(String value) {
        this.scale = value;
    }

    /**
     * Gets the value of the modelClassDiscriminatorId property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getModelClassDiscriminatorId() {
        return modelClassDiscriminatorId;
    }

    /**
     * Sets the value of the modelClassDiscriminatorId property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setModelClassDiscriminatorId(String value) {
        this.modelClassDiscriminatorId = value;
    }

    public boolean isCreatedByRelation() {
        return createdByRelation;
    }

    public void setCreatedByRelation(boolean createdByRelation) {
        this.createdByRelation = createdByRelation;
    }

   public List getListSelectedRoles() {
        if (listSelectedRoles == null) {
            listSelectedRoles = new java.util.ArrayList<>();
        }       
        return listSelectedRoles;
    } 

    public boolean isDefaultField() {
        return defaultField;
    }

    public void setDefaultField(boolean defaultField) {
        this.defaultField = defaultField;
    }

    public String getOldName() {
        return oldName;
    }

    public void setOldName(String oldName) {
        this.oldName = oldName;
    }

    public String getLanguageFieldName() {
        return languageFieldName;
    }

    public void setLanguageFieldName(String languageFieldName) {
        this.languageFieldName = languageFieldName;
    }
  

}
