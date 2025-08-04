package com.gacelaenvironment.model.vo;
 
import com.gacelaenvironment.model.vo.utils.ComponentVO;

public class ModelVisualAttributeVO extends ComponentVO{
 
    protected String entityId;
     
    protected String comment;
    
    protected String componentType;
    
    protected String sqlSentence;
    
    protected String visibility;
    
    protected String defaultValue; 

    public ModelVisualAttributeVO() {
        super();
         getListAttributesName().add("entityId" );
         getListAttributesName().add("comment"); 
         getListAttributesName().add("componentType"); 
         getListAttributesName().add("sqlSentence");        
         getListAttributesName().add("visibility");        
         getListAttributesName().add("defaultValue");        
    }

   

    /**
     * Gets the value of the entityId property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getEntityId() {
        return entityId;
    }

    /**
     * Sets the value of the entityId property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setEntityId(String value) {
        this.entityId = value;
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
     * Gets the value of the componentType property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getComponentType() {
        return componentType;
    }

    /**
     * Sets the value of the componentType property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setComponentType(String value) {
        this.componentType = value;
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
     * Gets the value of the visibility property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getVisibility() {
        return visibility;
    }

    /**
     * Sets the value of the visibility property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setVisibility(String value) {
        this.visibility = value;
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

   

}
