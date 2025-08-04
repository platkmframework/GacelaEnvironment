package com.gacelaenvironment.model.vo;
  
import com.gacelaenvironment.utils.list.LogicRemoveList;
import com.gacelaenvironment.utils.list.NameVO;
import com.gacelaenvironment.utils.list.ObjectMethodToProcess; 
import java.util.List; 

 
public class TaggedValueVO extends NameVO{
      
    protected boolean textValue;
    protected boolean multiple; 
    protected LogicRemoveList<TaggedValueConfgDataVO> taggedValueConfgData;
    protected String description;
 
    public TaggedValueVO() {
        super();      
        
        getListAttributesName().add("textValue");
        getListAttributesName().add("multiple");
        getListAttributesName().add("description");  
        
        addObjectMethodToProcess("taggedValueConfgData",ObjectMethodToProcess.C_RETURN_LIST, true,false,false);
        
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

    /**
     * Obtiene el valor de la propiedad textValue.
     * 
     */
    public boolean isTextValue() {
        return textValue;
    }

    /**
     * Define el valor de la propiedad textValue.
     * 
     */
    public void setTextValue(boolean value) {
        this.textValue = value;
    }

    /**
     * Obtiene el valor de la propiedad multiple.
     * 
     */
    public boolean isMultiple() {
        return multiple;
    }

    /**
     * Define el valor de la propiedad multiple.
     * 
     */
    public void setMultiple(boolean value) {
        this.multiple = value;
    }
 
    public List<TaggedValueConfgDataVO> getTaggedValueConfgData() {
        if (taggedValueConfgData == null) {
            taggedValueConfgData = new LogicRemoveList<>();
        }
        return this.taggedValueConfgData;
    }

}
