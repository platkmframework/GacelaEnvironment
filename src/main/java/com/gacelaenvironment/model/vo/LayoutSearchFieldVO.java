package com.gacelaenvironment.model.vo;
 
import com.gacelaenvironment.utils.list.NameVO;

public class LayoutSearchFieldVO extends NameVO{
  
    protected String type; 
    protected String layoutFieldId;
    protected String objectId;
    protected boolean visible;

    public LayoutSearchFieldVO() {
        
        getListAttributesName().add("type");
        getListAttributesName().add("layoutFieldId");
        getListAttributesName().add("objectId");
        getListAttributesName().add("visible");
        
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
     * Gets the value of the layoutFieldId property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLayoutFieldId() {
        return layoutFieldId;
    }

    /**
     * Sets the value of the layoutFieldId property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLayoutFieldId(String value) {
        this.layoutFieldId = value;
    }
    
    public String getObjectId() {
        return objectId;
    }

    public void setObjectId(String objectId) {
        this.objectId = objectId;
    }
    
        /**
     * Gets the value of the visible property.
     * 
     */
    public boolean isVisible() {
        return visible;
    }

    /**
     * Sets the value of the visible property.
     * 
     */
    public void setVisible(boolean value) {
        this.visible = value;
    }

}
