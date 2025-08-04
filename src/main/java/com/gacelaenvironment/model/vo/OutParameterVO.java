package com.gacelaenvironment.model.vo;
 
import com.gacelaenvironment.utils.list.NameVO;

public class OutParameterVO extends NameVO{
  
    protected String type;
    protected boolean referenced; 
    protected String layoutInParameterId;

    public OutParameterVO() {
        
        getListAttributesName().add("type"); 
        getListAttributesName().add("referenced"); 
        getListAttributesName().add("layoutInParameterId"); 
        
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
     * Gets the value of the referenced property.
     * 
     */
    public boolean isReferenced() {
        return referenced;
    }

    /**
     * Sets the value of the referenced property.
     * 
     */
    public void setReferenced(boolean value) {
        this.referenced = value;
    }

    /**
     * Gets the value of the layoutInParameterId property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLayoutInParameterId() {
        return layoutInParameterId;
    }

    /**
     * Sets the value of the layoutInParameterId property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLayoutInParameterId(String value) {
        this.layoutInParameterId = value;
    }

}
