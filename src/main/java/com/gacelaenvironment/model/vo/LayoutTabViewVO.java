package com.gacelaenvironment.model.vo;
 
import com.gacelaenvironment.utils.list.LogicRemoveList;
import com.gacelaenvironment.utils.list.NameVO;
import com.gacelaenvironment.utils.list.ObjectMethodToProcess;

public class LayoutTabViewVO  extends NameVO{
  
    protected String comment; 
    protected String parentId; 
    protected String objectId;
    protected String relationType;
    protected String type;
    protected int columCount;
     protected boolean visible;
    protected LogicRemoveList<LayoutFieldVO> layoutField;

    public LayoutTabViewVO() {
        
        getListAttributesName().add("comment"); 
        getListAttributesName().add("parentId"); 
        getListAttributesName().add("objectId"); 
        getListAttributesName().add("relationType"); 
        getListAttributesName().add("type"); 
        getListAttributesName().add("columCount"); 
        getListAttributesName().add("visible"); 
        
        addObjectMethodToProcess("layoutField",ObjectMethodToProcess.C_RETURN_LIST, false,true,false);  
        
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

    /**
     * Gets the value of the objectId property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getObjectId() {
        return objectId;
    }

    /**
     * Sets the value of the objectId property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setObjectId(String value) {
        this.objectId = value;
    }
    
    
    public LogicRemoveList<LayoutFieldVO> getLayoutField() {
        if (layoutField == null) {
            layoutField = new LogicRemoveList<>();
        }
        return this.layoutField;
    }    

    public String getRelationType() {
        return relationType;
    }

    public void setRelationType(String relationType) {
        this.relationType = relationType;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public int getColumCount() {
        return columCount;
    }

    public void setColumCount(int columCount) {
        this.columCount = columCount;
    }

    public boolean isVisible() {
        return visible;
    }

    public void setVisible(boolean visible) {
        this.visible = visible;
    }
    
    
    

}
