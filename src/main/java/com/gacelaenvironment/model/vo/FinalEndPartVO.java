package com.gacelaenvironment.model.vo;

import com.gacelaenvironment.model.vo.utils.GlobalVO;

 
public class FinalEndPartVO extends GlobalVO{
 
    protected String modelClassId;  
    protected boolean navegable;
    protected boolean owner; 
    protected String modifier; 
    protected String lower; 
    protected String upper; 
    protected String comment;
    protected String visibility; 

    public FinalEndPartVO() {
        super();    
        
        getListAttributesName().add("navegable");
        getListAttributesName().add("owner");
        getListAttributesName().add("modifier");
        getListAttributesName().add("lower");
        getListAttributesName().add("upper");
        getListAttributesName().add("comment");
        getListAttributesName().add("visibility");
    }

    
    /**
     * Gets the value of the modelClassId property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getModelClassId() {
        return modelClassId;
    }

    /**
     * Sets the value of the modelClassId property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setModelClassId(String value) {
        this.modelClassId = value;
    }

 

    /**
     * Gets the value of the navegable property.
     * 
     */
    public boolean isNavegable() {
        return navegable;
    }

    /**
     * Sets the value of the navegable property.
     * 
     */
    public void setNavegable(boolean value) {
        this.navegable = value;
    }

    /**
     * Gets the value of the owner property.
     * 
     */
    public boolean isOwner() {
        return owner;
    }

    /**
     * Sets the value of the owner property.
     * 
     */
    public void setOwner(boolean value) {
        this.owner = value;
    }

    /**
     * Gets the value of the modifier property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getModifier() {
        return modifier;
    }

    /**
     * Sets the value of the modifier property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setModifier(String value) {
        this.modifier = value;
    }

    /**
     * Gets the value of the lower property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLower() {
        return lower;
    }

    /**
     * Sets the value of the lower property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLower(String value) {
        this.lower = value;
    }

    /**
     * Gets the value of the upper property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getUpper() {
        return upper;
    }

    /**
     * Sets the value of the upper property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setUpper(String value) {
        this.upper = value;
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
  
    
}
