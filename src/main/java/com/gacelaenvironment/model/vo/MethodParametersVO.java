package com.gacelaenvironment.model.vo;
 
import com.gacelaenvironment.utils.list.NameVO;


public class MethodParametersVO  extends NameVO{
  
    protected String fieldFromName; 
    protected String fieldToName;

    public MethodParametersVO() {
    }

     
    /**
     * Obtiene el valor de la propiedad fieldFromName.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFieldFromName() {
        return fieldFromName;
    }

    /**
     * Define el valor de la propiedad fieldFromName.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFieldFromName(String value) {
        this.fieldFromName = value;
    }

    /**
     * Obtiene el valor de la propiedad fieldToName.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFieldToName() {
        return fieldToName;
    }

    /**
     * Define el valor de la propiedad fieldToName.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFieldToName(String value) {
        this.fieldToName = value;
    }

}
