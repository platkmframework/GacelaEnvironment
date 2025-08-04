package com.gacelaenvironment.repository.extension.vo;
 
import com.gacelaenvironment.utils.list.LogicRemoveList;
import com.gacelaenvironment.utils.list.NameVO; 
import com.gacelaenvironment.utils.list.ObjectMethodToProcess;
 
public class StereotypeVO extends NameVO {
  
    protected String description; 
    protected LogicRemoveList<TaggedValueVO> taggedValue; 

    public StereotypeVO() {
        addObjectMethodToProcess("taggedValue",ObjectMethodToProcess.C_RETURN_LIST, false,true,false);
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
 
    public LogicRemoveList<TaggedValueVO> getTaggedValue () {
        if (taggedValue  == null) {
            taggedValue  = new LogicRemoveList<TaggedValueVO>();
        }
        return this.taggedValue ;
    }

}
