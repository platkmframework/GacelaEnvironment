package com.gacelaenvironment.model.vo;
  
import com.gacelaenvironment.utils.list.LogicRemoveList;
import com.gacelaenvironment.utils.list.NameVO;
import com.gacelaenvironment.utils.list.ObjectMethodToProcess;

public class NavegableActionVO extends NameVO{
  
    protected String layoutId; 
    protected LogicRemoveList<OutParameterVO> outParameter;

    public NavegableActionVO() {
        

        getListAttributesName().add("layoutId"); 
        
        addObjectMethodToProcess("outParameter",ObjectMethodToProcess.C_RETURN_LIST, false,true,false);         
    }
 

    /**
     * Gets the value of the layoutId property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLayoutId() {
        return layoutId;
    }

    /**
     * Sets the value of the layoutId property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLayoutId(String value) {
        this.layoutId = value;
    }

    /**
     * Gets the value of the outParameter property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the outParameter property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getOutParameter().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link OutParameter }
     * 
     * 
     * @return 
     */
    public LogicRemoveList<OutParameterVO> getOutParameter() {
        if (outParameter == null) {
            outParameter = new LogicRemoveList<>();
        }
        return this.outParameter;
    }

}
