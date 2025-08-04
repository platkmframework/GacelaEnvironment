package com.gacelaenvironment.model.vo;

import com.gacelaenvironment.model.vo.utils.GlobalVO;
 
/**
 * 
 * @author Eduardo IT
 */
public class ModelSequenceVerticalLineVO extends GlobalVO{
  
    protected String comment; 
    protected String parentId;
 
    public ModelSequenceVerticalLineVO() {
        super();
        getListAttributesName().add("comment" );
    }    

   

    /**
     * Obtiene el valor de la propiedad comment.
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
     * Define el valor de la propiedad comment.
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
     * Obtiene el valor de la propiedad parentId.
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
     * Define el valor de la propiedad parentId.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setParentId(String value) {
        this.parentId = value;
    }
    
}
