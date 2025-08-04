package com.gacelaenvironment.model.vo;
  
import com.gacelaenvironment.utils.list.LogicRemoveList;
import com.gacelaenvironment.utils.list.NameVO;
import com.gacelaenvironment.utils.list.ObjectMethodToProcess; 

public class SearchLayoutVO extends NameVO{
  
    protected String parentId; 
    protected String comment;  
    protected LogicRemoveList<LayoutSearchFieldVO> layoutSearchField; 
    protected LogicRemoveList<LayoutFieldVO> layoutField;
    protected String objectId;
    protected LogicRemoveList<ObjectActionsVO> objectActions;

    public SearchLayoutVO() {
        
        getListAttributesName().add("parentId");
        getListAttributesName().add("comment");
        getListAttributesName().add("objectId");
        
        addObjectMethodToProcess("inParameter",ObjectMethodToProcess.C_RETURN_LIST, false,true,false);
        addObjectMethodToProcess("layoutSearchField",ObjectMethodToProcess.C_RETURN_LIST, false,true,false);
        addObjectMethodToProcess("layoutField",ObjectMethodToProcess.C_RETURN_LIST, false,true,false);
        addObjectMethodToProcess("objectActions",ObjectMethodToProcess.C_RETURN_OBJECT, false,true,false); 
        
        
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
     * Gets the value of the layoutSearchField property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the layoutSearchField property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getLayoutSearchField().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link LayoutSearchField }
     * 
     * 
     * @return 
     */
    public LogicRemoveList<LayoutSearchFieldVO> getLayoutSearchField() {
        if (layoutSearchField == null) {
            layoutSearchField = new LogicRemoveList<>();
        }
        return this.layoutSearchField;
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

    public String getObjectId() {
        return objectId;
    }

    public void setObjectId(String objectId) {
        this.objectId = objectId;
    }
    
    public LogicRemoveList<ObjectActionsVO> getObjectActions() {
        if (objectActions == null) {
            objectActions = new LogicRemoveList<>();
        }
        return this.objectActions;
    }    

}
