package com.gacelaenvironment.model.vo;

import com.gacelaenvironment.model.vo.utils.ComponentVO; 
import com.gacelaenvironment.utils.list.LogicRemoveList;
import com.gacelaenvironment.utils.list.ObjectMethodToProcess;


public class ModelVisualEntityVO extends ComponentVO {
 
    protected String comment;  
    protected String parentId;
    protected LogicRemoveList<ModelVisualAttributeVO> attributes;
    protected LogicRemoveList<ModelVisualOperationVO> operation;

    public ModelVisualEntityVO() {
        super();
         addObjectMethodToProcess("attributes",ObjectMethodToProcess.C_RETURN_LIST, true,false,false);
         addObjectMethodToProcess("operation",ObjectMethodToProcess.C_RETURN_LIST, true,false,false);  
          
         getListAttributesName().add("comment" );
         getListAttributesName().add("_abstract"); 
         getListAttributesName().add("leaf"); 
         getListAttributesName().add("root");
        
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
 
 
    public String getParentId() {
        return parentId;
    }

  
    public void setParentId(String value) {
        this.parentId = value;
    }
 
  
    public LogicRemoveList<ModelVisualAttributeVO> getAttributes() {
        if (attributes == null) {
            attributes = new LogicRemoveList<>();
        }
        return this.attributes;
    }
 
    public LogicRemoveList<ModelVisualOperationVO> getOperation() {
        if (operation == null) {
            operation = new LogicRemoveList<>();
        }
        return this.operation;
    }

   
 

}
