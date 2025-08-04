 

package com.gacelaenvironment.repository.extension.vo;
 
import com.gacelaenvironment.utils.list.LogicRemoveList;
import com.gacelaenvironment.utils.list.NameVO;
import com.gacelaenvironment.utils.list.ObjectMethodToProcess;
 
public class TaggedValueVO extends NameVO {
  
    protected String description;
    protected boolean multiple; 
    protected boolean textValue;
    protected LogicRemoveList<ValuesVO> values;

    public TaggedValueVO() {
        
         addObjectMethodToProcess("values",ObjectMethodToProcess.C_RETURN_LIST, false,true,false);
    }
 
    /**
     * Gets the value of the description property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDescription() {
        return description;
    }

    /**
     * Sets the value of the description property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDescription(String value) {
        this.description = value;
    }
 public boolean isTextValue() {
        return textValue;
    }

    /**
     * Sets the value of the textValue property.
     * 
     */
    public void setTextValue(boolean value) {
        this.textValue = value;
    }
    /**
     * Gets the value of the multiple property.
     * 
     */
    public boolean isMultiple() {
        return multiple;
    }

    /**
     * Sets the value of the multiple property.
     * 
     */
    public void setMultiple(boolean value) {
        this.multiple = value;
    }
 
    public LogicRemoveList< ValuesVO> getValues() {
        if (values == null) {
            values = new LogicRemoveList<>();
        }
        return this.values;
    }

}
