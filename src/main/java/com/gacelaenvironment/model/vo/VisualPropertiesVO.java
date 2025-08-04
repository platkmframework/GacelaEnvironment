package com.gacelaenvironment.model.vo;
 
import com.gacelaenvironment.utils.list.NameVO; 

 
public class VisualPropertiesVO extends NameVO{
  
  
    protected String value;

    public VisualPropertiesVO() {
        
        getListAttributesName().add("value");   
          
        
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

}
