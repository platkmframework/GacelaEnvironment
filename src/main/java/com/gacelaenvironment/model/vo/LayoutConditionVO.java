package com.gacelaenvironment.model.vo;
 
import com.gacelaenvironment.utils.list.NameVO;

public class LayoutConditionVO extends NameVO{
 
    protected String objectFromId; 
    protected String fieldFromId; 
    protected String fieldToId;
    protected boolean referenced;

    public LayoutConditionVO() {
        getListAttributesName().add("objectFromId"); 
        getListAttributesName().add("fieldFromId"); 
        getListAttributesName().add("fieldToId"); 
        getListAttributesName().add("referenced"); 
    }
 

    /**
     * Gets the value of the objectFromId property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getObjectFromId() {
        return objectFromId;
    }

    /**
     * Sets the value of the objectFromId property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setObjectFromId(String value) {
        this.objectFromId = value;
    }

    /**
     * Gets the value of the fieldFromId property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFieldFromId() {
        return fieldFromId;
    }

    /**
     * Sets the value of the fieldFromId property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFieldFromId(String value) {
        this.fieldFromId = value;
    }

    /**
     * Gets the value of the fieldToId property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFieldToId() {
        return fieldToId;
    }

    /**
     * Sets the value of the fieldToId property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFieldToId(String value) {
        this.fieldToId = value;
    }

    /**
     * Gets the value of the referenced property.
     * 
     * @return 
     */
    public boolean isReferenced() {
        return referenced;
    }

    /**
     * Sets the value of the referenced property.
     * 
     * @param value
     */
    public void setReferenced(boolean value) {
        this.referenced = value;
    }

}
