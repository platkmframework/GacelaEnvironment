package com.gacelaenvironment.model.vo;

import com.gacelaenvironment.model.vo.utils.BpmVO; 
 
public class SubProcessDefinitionVO extends BpmVO {
  
    protected String comment;  
    
    protected String parentId;
    
  
         

    public SubProcessDefinitionVO() {
        super();
        getListAttributesName().add("comment" );
        getListAttributesName().add("parentId" );   ;       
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
 


}
