package com.gacelaenvironment.model.vo;

import com.gacelaenvironment.utils.list.LogicRemoveList;
import com.gacelaenvironment.utils.list.NameVO;
import com.gacelaenvironment.utils.list.ObjectMethodToProcess;

 
public class OnChangeActionVO extends NameVO{
 
    protected NavegableActionVO navegableAction; 
    protected UpdateActionVO updateAction;
    protected LogicRemoveList<MasterDetailActionVO> masterDetailAction; 

    public OnChangeActionVO() {
        
        addObjectMethodToProcess("navegableAction",ObjectMethodToProcess.C_RETURN_OBJECT, false,true,false); 
        addObjectMethodToProcess("updateAction",ObjectMethodToProcess.C_RETURN_OBJECT, false,true,false); 
        addObjectMethodToProcess("masterDetailAction",ObjectMethodToProcess.C_RETURN_LIST, false,true,false); 
    }
    
    

    /**
     * Gets the value of the navegableAction property.
     * 
     * @return
     *     possible object is
     *     {@link NavegableAction }
     *     
     */
    public NavegableActionVO getNavegableAction() {
        return navegableAction;
    }

    /**
     * Sets the value of the navegableAction property.
     * 
     * @param value
     *     allowed object is
     *     {@link NavegableAction }
     *     
     */
    public void setNavegableAction(NavegableActionVO value) {
        this.navegableAction = value;
    }

    /**
     * Gets the value of the masterDetailAction property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the masterDetailAction property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getMasterDetailAction().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link MasterDetailAction }
     * 
     * 
     * @return 
     */
    public LogicRemoveList<MasterDetailActionVO> getMasterDetailAction() {
        if (masterDetailAction == null) {
            masterDetailAction = new LogicRemoveList<>();
        }
        return this.masterDetailAction;
    }

    /**
     * Gets the value of the updateAction property.
     * 
     * @return
     *     possible object is
     *     {@link UpdateAction }
     *     
     */
    public UpdateActionVO getUpdateAction() {
        return updateAction;
    }

    /**
     * Sets the value of the updateAction property.
     * 
     * @param value
     *     allowed object is
     *     {@link UpdateAction }
     *     
     */
    public void setUpdateAction(UpdateActionVO value) {
        this.updateAction = value;
    }

}
