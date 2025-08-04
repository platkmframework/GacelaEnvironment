package com.gacelaenvironment.model.vo;

import com.gacelaenvironment.model.vo.utils.ComponentVO; 
import com.gacelaenvironment.utils.list.LogicRemoveList;

 
public class ComboBoxComponentVO extends ComponentVO{

    protected String comment;
    
    protected String parentId;
       
    protected LogicRemoveList<OptionVO> option;

    public ComboBoxComponentVO() {
        super();
        getListAttributesName().add("comment");
        getListAttributesName().add("parentId");
    }
 
    public LogicRemoveList<OptionVO> getOption() {
        if (option == null) {
            option = new LogicRemoveList<>();
        }
        return this.option;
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
