package com.gacelaenvironment.model.vo;

import com.gacelaenvironment.model.vo.utils.GlobalVO;
import com.gacelaenvironment.model.Actions;
import com.gacelaenvironment.model.Variables;
import com.gacelaenvironment.utils.list.LogicRemoveList;
import com.gacelaenvironment.utils.list.ObjectMethodToProcess;

 
public class ModelActivityVO extends GlobalVO {
 
    protected String comment;
    protected String parentId;
    protected LogicRemoveList<VariablesVO> variables ;
    protected LogicRemoveList<ActionsVO> actions ; 

    public ModelActivityVO() {
        super();
        addObjectMethodToProcess("variables",ObjectMethodToProcess.C_RETURN_LIST, true,false,false); 
        addObjectMethodToProcess("actions",ObjectMethodToProcess.C_RETURN_LIST, true,false,false); 
        
        getListAttributesName().add("comment");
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
     * Gets the value of the variables property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the variables property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getVariables().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link Variables }
     * 
     * 
     */
    public LogicRemoveList<VariablesVO> getVariables() {
        if (variables == null) {
            variables = new LogicRemoveList<VariablesVO>();
        }
        return this.variables;
    }

    /**
     * Gets the value of the actions property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the actions property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getActions().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link Actions }
     * 
     * 
     */
    public LogicRemoveList<ActionsVO> getActions() {
        if (actions == null) {
            actions = new LogicRemoveList<ActionsVO>();
        }
        return this.actions;
    }
 

}
