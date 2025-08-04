package com.gacelaenvironment.model.vo;

import com.gacelaenvironment.model.vo.utils.GlobalVO; 
import com.gacelaenvironment.utils.list.LogicRemoveList;
import com.gacelaenvironment.utils.list.ObjectMethodToProcess;


public class ModelClassVO extends GlobalVO {
 
    protected String comment;
    protected boolean _abstract;
    protected boolean leaf;
    protected boolean root;
    protected String parentId;
    protected LogicRemoveList<AttributesVO> attributes;
    protected LogicRemoveList<OperationVO> operation;

    public ModelClassVO() {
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

    /**
     * Gets the value of the abstract property.
     * 
     */
    public boolean isAbstract() {
        return _abstract;
    }

    /**
     * Sets the value of the abstract property.
     * 
     */
    public void setAbstract(boolean value) {
        this._abstract = value;
    }

    /**
     * Gets the value of the leaf property.
     * 
     */
    public boolean isLeaf() {
        return leaf;
    }

    /**
     * Sets the value of the leaf property.
     * 
     */
    public void setLeaf(boolean value) {
        this.leaf = value;
    }

    /**
     * Gets the value of the root property.
     * 
     */
    public boolean isRoot() {
        return root;
    }

    /**
     * Sets the value of the root property.
     * 
     */
    public void setRoot(boolean value) {
        this.root = value;
    }

 
    public String getParentId() {
        return parentId;
    }

  
    public void setParentId(String value) {
        this.parentId = value;
    }
 
  
    public LogicRemoveList<AttributesVO> getAttributes() {
        if (attributes == null) {
            attributes = new LogicRemoveList<AttributesVO>();
        }
        return this.attributes;
    }
 
    public LogicRemoveList<OperationVO> getOperation() {
        if (operation == null) {
            operation = new LogicRemoveList<OperationVO>();
        }
        return this.operation;
    }

   
 

}
