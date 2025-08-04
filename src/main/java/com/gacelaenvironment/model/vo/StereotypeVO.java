package com.gacelaenvironment.model.vo;

import com.gacelaenvironment.utils.list.LogicRemoveList;
import com.gacelaenvironment.utils.list.NameVO;
import com.gacelaenvironment.utils.list.ObjectMethodToProcess; 
 
public class StereotypeVO extends NameVO{
   
    protected String description; 
    protected LogicRemoveList<TaggedValueVO> taggedValue;
  
    
    public StereotypeVO() {
        super(); 
        getListAttributesName().add("description");
        addObjectMethodToProcess("taggedValue",ObjectMethodToProcess.C_RETURN_LIST, true,false,false);
    }
    
    /**
     * Obtiene el valor de la propiedad description.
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
     * Define el valor de la propiedad description.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDescription(String value) {
        this.description = value;
    }
 
    public LogicRemoveList<TaggedValueVO> getTaggedValue() {
        if (taggedValue == null) {
            taggedValue = new LogicRemoveList<>();
        }
        return this.taggedValue;
    }

}
