package com.gacelaenvironment.model.vo;

import com.gacelaenvironment.utils.list.NameVO;
import com.gacelaenvironment.utils.list.ObjectMethodToProcess;
import java.util.ArrayList;
import java.util.List; 

 
public class TaggedValueDataVO extends NameVO{
   
    protected List<String> values;  
    protected String visibility;
    protected String stereotypeId;

    public TaggedValueDataVO() { 
        super();
        modelObject = false;
        addObjectMethodToProcess("values",ObjectMethodToProcess.C_RETURN_LIST, false,false,true);
        
        getListAttributesName().add("visibility" );
    }
 
 
    /**
     * Gets the value of the values property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the values property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getValues().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link String }
     * 
     * 
     */
    public List<String> getValues() {
        if (values == null) {
            values = new ArrayList<String>();
        }
        return this.values;
    }

    

    /**
     * Gets the value of the visibility property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getVisibility() {
        return visibility;
    }

    /**
     * Sets the value of the visibility property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setVisibility(String value) {
        this.visibility = value;
    }

    public String getStereotypeId() {
        return stereotypeId;
    }

    public void setStereotypeId(String stereotypeId) {
        this.stereotypeId = stereotypeId;
    }

 

}
