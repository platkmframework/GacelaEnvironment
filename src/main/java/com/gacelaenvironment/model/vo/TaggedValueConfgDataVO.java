package com.gacelaenvironment.model.vo;
   
import com.gacelaenvironment.model.vo.utils.GlobalVO;

public class TaggedValueConfgDataVO  extends GlobalVO{
   
    protected String value;
    protected boolean defaultValue;
    protected boolean textValue;
    protected boolean multiple;
  
    public TaggedValueConfgDataVO() {
        super();      
        
        getListAttributesName().add("value");
        getListAttributesName().add("defaultValue");
        getListAttributesName().add("textValue");
        getListAttributesName().add("multiple"); 
        
    }    

    /**
     * Obtiene el valor de la propiedad value.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getValue() {
        return value;
    }

    /**
     * Define el valor de la propiedad value.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setValue(String value) {
        this.value = value;
    }

    /**
     * Obtiene el valor de la propiedad defaultValue.
     * 
     */
    public boolean isDefaultValue() {
        return defaultValue;
    }

    /**
     * Define el valor de la propiedad defaultValue.
     * 
     */
    public void setDefaultValue(boolean value) {
        this.defaultValue = value;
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

}
