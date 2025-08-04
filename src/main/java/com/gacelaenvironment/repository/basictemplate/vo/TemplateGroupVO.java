 

package com.gacelaenvironment.repository.basictemplate.vo;

import com.gacelaenvironment.utils.list.LogicRemoveList;
import com.gacelaenvironment.utils.list.NameVO; 
import com.gacelaenvironment.utils.list.ObjectMethodToProcess;
 
public class TemplateGroupVO extends NameVO {
 
    protected String groupId; 
    protected String groupName; 
    protected LogicRemoveList<BasicTemplateInfoVO> basicTemplateInfo;

    
    public TemplateGroupVO() {
        addObjectMethodToProcess("basicTemplateInfo",ObjectMethodToProcess.C_RETURN_LIST, false,true,false);
    }

    /**
     * Gets the value of the groupId property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getGroupId() {
        return groupId;
    }

    /**
     * Sets the value of the groupId property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setGroupId(String value) {
        this.groupId = value;
    }

    /**
     * Gets the value of the groupName property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getGroupName() {
        return groupName;
    }

    /**
     * Sets the value of the groupName property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setGroupName(String value) {
        this.groupName = value;
    }

    /**
     * Gets the value of the basicTemplateInfo property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the basicTemplateInfo property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getBasicTemplateInfo().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link BasicTemplateInfo }
     * 
     * 
     */
    public LogicRemoveList<BasicTemplateInfoVO> getBasicTemplateInfo () {
        if (basicTemplateInfo  == null) {
            basicTemplateInfo  = new LogicRemoveList<BasicTemplateInfoVO>();
        }
        return this.basicTemplateInfo ;
    }

}
