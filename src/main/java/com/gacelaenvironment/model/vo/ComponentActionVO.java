package com.gacelaenvironment.model.vo;
  
import com.gacelaenvironment.utils.list.LogicRemoveList;
import com.gacelaenvironment.utils.list.NameVO;



public class ComponentActionVO  extends NameVO{
  
    protected String type; 
    protected String pageComponentId; 
    protected LogicRemoveList<MethodActionVO> methodAction;

    
    public ComponentActionVO() {
    }

    
     

    /**
     * Obtiene el valor de la propiedad type.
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
     * Define el valor de la propiedad type.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setType(String value) {
        this.type = value;
    }

    /**
     * Obtiene el valor de la propiedad pageComponentId.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPageComponentId() {
        return pageComponentId;
    }

    /**
     * Define el valor de la propiedad pageComponentId.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPageComponentId(String value) {
        this.pageComponentId = value;
    }
 
    public LogicRemoveList<MethodActionVO> getMethodAction() {
        if (methodAction == null) {
            methodAction = new LogicRemoveList<>();
        }
        return this.methodAction;
    }

}
