package com.gacelaenvironment.model.vo;
 
import com.gacelaenvironment.utils.list.LogicRemoveList;
import com.gacelaenvironment.utils.list.NameVO;
import com.gacelaenvironment.utils.list.ObjectMethodToProcess;

 
public class LayoutMainObjectVO extends NameVO{
   
    protected String comment; 
    protected String parentId; 
    protected String objectId;
    protected int columCount; 
    protected LogicRemoveList<LayoutFieldVO> layoutField;
    protected LogicRemoveList<LayoutConditionVO> layoutCondition;

    public LayoutMainObjectVO() {
        
        getListAttributesName().add("comment"); 
        getListAttributesName().add("parentId"); 
        getListAttributesName().add("objectId"); 
        getListAttributesName().add("columCount"); 
        
        addObjectMethodToProcess("layoutField",ObjectMethodToProcess.C_RETURN_LIST, false,true,false);  
        addObjectMethodToProcess("layoutCondition",ObjectMethodToProcess.C_RETURN_LIST, false,true,false);  
        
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

    /**
     * Gets the value of the columCount property.
     * 
     */
    public int getColumCount() {
        return columCount;
    }

    /**
     * Sets the value of the columCount property.
     * 
     */
    public void setColumCount(int value) {
        this.columCount = value;
    }

    /**
     * Gets the value of the layoutField property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the layoutField property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getLayoutField().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link LayoutField }
     * 
     * 
     * @return 
     */
    public LogicRemoveList<LayoutFieldVO> getLayoutField() {
        if (layoutField == null) {
            layoutField = new LogicRemoveList<>();
        }
        return this.layoutField;
    }
    public LogicRemoveList<LayoutConditionVO> getLayoutCondition() {
        if (layoutCondition == null) {
            layoutCondition = new LogicRemoveList<>();
        }
        return this.layoutCondition;
    }

}
