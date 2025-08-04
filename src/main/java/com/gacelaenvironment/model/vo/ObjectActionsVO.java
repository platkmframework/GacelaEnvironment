package com.gacelaenvironment.model.vo;
   
import com.gacelaenvironment.utils.list.LogicRemoveList;
import com.gacelaenvironment.utils.list.NameVO; 
import com.gacelaenvironment.utils.list.ObjectMethodToProcess;

public class ObjectActionsVO extends NameVO{
  
    protected String type; 
    protected LogicRemoveList<InParameterVO> inParameter;
    protected String sqlSentence; 
    protected LogicRemoveList<ObjectCallsVO> objectCalls;

    public ObjectActionsVO() {
        
        getListAttributesName().add("type"); 
        getListAttributesName().add("sqlSentence"); 
        
        addObjectMethodToProcess("inParameter",ObjectMethodToProcess.C_RETURN_LIST, false,true,false);        
        addObjectMethodToProcess("objectCalls",ObjectMethodToProcess.C_RETURN_LIST, false,true,false);        
    }
 
    /**
     * Gets the value of the type property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getType() {
        return type;
    }

    /**
     * Sets the value of the type property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setType(String value) {
        this.type = value;
    }

    public LogicRemoveList<InParameterVO> getInParameter() {
        if (inParameter == null) {
            inParameter = new LogicRemoveList<>();
        }
        return this.inParameter;
    }    

    /**
     * Gets the value of the sqlSentence property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSqlSentence() {
        return sqlSentence;
    }

    /**
     * Sets the value of the sqlSentence property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSqlSentence(String value) {
        this.sqlSentence = value;
    }

    /**
     * Gets the value of the objectCalls property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the objectCalls property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getObjectCalls().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ObjectCalls }
     * 
     * 
     */
    public LogicRemoveList<ObjectCallsVO> getObjectCalls() {
        if (objectCalls == null) {
            objectCalls = new LogicRemoveList<>();
        }
        return this.objectCalls;
    }

}
