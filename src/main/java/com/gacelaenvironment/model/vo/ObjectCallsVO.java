package com.gacelaenvironment.model.vo;
 
import com.gacelaenvironment.utils.list.LogicRemoveList;
import com.gacelaenvironment.utils.list.NameVO;
import com.gacelaenvironment.utils.list.ObjectMethodToProcess;

public class ObjectCallsVO extends NameVO{
 
    protected String objectId; 
    protected String objectActionId; 
    protected LogicRemoveList<CallParameterMapVO> callParameterMap;

    public ObjectCallsVO() {
        getListAttributesName().add("objectId"); 
        getListAttributesName().add("objectActionId"); 
        
        addObjectMethodToProcess("callParameterMap",ObjectMethodToProcess.C_RETURN_LIST, false,true,false);
        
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
     * Gets the value of the objectActionId property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getObjectActionId() {
        return objectActionId;
    }

    /**
     * Sets the value of the objectActionId property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setObjectActionId(String value) {
        this.objectActionId = value;
    }

    /**
     * Gets the value of the callParameterMap property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the callParameterMap property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getCallParameterMap().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link CallParameterMap }
     * 
     * 
     */
    public LogicRemoveList<CallParameterMapVO> getCallParameterMap() {
        if (callParameterMap == null) {
            callParameterMap = new LogicRemoveList<>();
        }
        return this.callParameterMap;
    }

}
