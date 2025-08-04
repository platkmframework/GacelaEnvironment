package com.gacelaenvironment.model.vo;
  
public class RestrictionsVO extends com.gacelaenvironment.model.vo.utils.ObjectVO {

      
    
    protected String comment;

    public RestrictionsVO() {
        super();
        getListAttributesName().add("comment" );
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

}
