package com.gacelaenvironment.model.vo;
 
import com.gacelaenvironment.utils.list.LogicRemoveList;
import com.gacelaenvironment.utils.list.NameVO;
import com.gacelaenvironment.utils.list.ObjectMethodToProcess;
import java.util.ArrayList;
import java.util.List;

public class PageLayoutVO extends NameVO{
  
    protected String parentId; 
    protected String comment;  
    protected List<String> layoutTabOrder; 
    protected LogicRemoveList<LayoutTabViewVO> layoutTabView; 
    protected LogicRemoveList<LayoutValidationVO> layoutValidation;
    protected LogicRemoveList<ObjectActionsVO> objectActions;
    protected LayoutMainObjectVO layoutMainObject;

    public PageLayoutVO() {
        
        super();
        
        getListAttributesName().add("parentId"); 
        getListAttributesName().add("comment"); 
        
        addObjectMethodToProcess("inParameter",ObjectMethodToProcess.C_RETURN_LIST, false,true,false);
        addObjectMethodToProcess("layoutTabOrder",ObjectMethodToProcess.C_RETURN_LIST, false,false,true);   
        addObjectMethodToProcess("layoutTabView",ObjectMethodToProcess.C_RETURN_LIST, false,true,false);  
        addObjectMethodToProcess("layoutValidation",ObjectMethodToProcess.C_RETURN_LIST, false,true,false);  
        addObjectMethodToProcess("layoutMainObject",ObjectMethodToProcess.C_RETURN_OBJECT, false,true,false);  
        addObjectMethodToProcess("objectActions",ObjectMethodToProcess.C_RETURN_OBJECT, false,true,false);  
          
    }
    
    public LogicRemoveList<ObjectActionsVO> getObjectActions() {
        if (objectActions == null) {
            objectActions = new LogicRemoveList<>();
        }
        return this.objectActions;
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
     * Gets the value of the layoutTabOrder property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the layoutTabOrder property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getLayoutTabOrder().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link String }
     * 
     * 
     * @return 
     */
    public List<String> getLayoutTabOrder() {
        if (layoutTabOrder == null) {
            layoutTabOrder = new ArrayList<>();
        }
        return this.layoutTabOrder;
    }

    
    /**
     * Gets the value of the layoutTabView property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the layoutTabView property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getLayoutTabView().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link LayoutTabView }
     * 
     * 
     * @return 
     */
    public LogicRemoveList<LayoutTabViewVO> getLayoutTabView() {
        if (layoutTabView == null) {
            layoutTabView = new LogicRemoveList<>();
        }
        return this.layoutTabView;
    }

    /**
     * Gets the value of the layoutValidation property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the layoutValidation property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getLayoutValidation().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link LayoutValidation }
     * 
     * 
     * @return 
     */
    public LogicRemoveList<LayoutValidationVO> getLayoutValidation() {
        if (layoutValidation == null) {
            layoutValidation = new LogicRemoveList<>();
        }
        return this.layoutValidation;
    }

    public LayoutMainObjectVO getLayoutMainObject() {
        return layoutMainObject;
    }

    public void setLayoutMainObject(LayoutMainObjectVO layoutMainObject) {
        this.layoutMainObject = layoutMainObject;
    }

}
