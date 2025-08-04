package com.gacelaenvironment.model.vo;

import com.gacelaenvironment.model.vo.utils.GlobalVO;

 
public class ModelActorVO extends GlobalVO {
   
    protected String comment;
    protected boolean leaf;
    protected boolean _abstract;
    protected boolean root;
    protected String parentId;
    protected String imagePathName;  

    public ModelActorVO() {
        super();
        getListAttributesName().add("comment");        
        getListAttributesName().add("leaf");        
        getListAttributesName().add("_abstract");        
        getListAttributesName().add("root");        
        getListAttributesName().add("imagePathName");        
        
        
        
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

    /**
     * Gets the value of the imagePathName property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getImagePathName() {
        return imagePathName;
    }

    /**
     * Sets the value of the imagePathName property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setImagePathName(String value) {
        this.imagePathName = value;
    }
 
}
