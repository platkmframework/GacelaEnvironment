package com.gacelaenvironment.model.vo;
 
import com.gacelaenvironment.model.vo.utils.ComponentVO;

public class ModelVisualOperationVO extends ComponentVO{
 
    
    protected String comment;
    
    protected String visibility;
    
    protected String sqlSentence;
    
    protected String componentType;
    
    protected String returnType;
    protected boolean typeManual;
    protected boolean returnTypeReferenced; 

    public ModelVisualOperationVO() {
        super();
         getListAttributesName().add("comment" );
         getListAttributesName().add("visibility"); 
         getListAttributesName().add("sqlSentence"); 
         getListAttributesName().add("componentType");        
         getListAttributesName().add("returnType");        
         getListAttributesName().add("typeManual");        
         getListAttributesName().add("returnTypeReferenced");       
    }

   
    /**
     * Gets the value of the comment property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getComment() {
        return comment;
    }

    /**
     * Sets the value of the comment property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setComment(String value) {
        this.comment = value;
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

    /**
     * Gets the value of the sqlSentence property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSqlSentence() {
        return sqlSentence;
    }

    /**
     * Sets the value of the sqlSentence property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSqlSentence(String value) {
        this.sqlSentence = value;
    }

    /**
     * Gets the value of the componentType property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getComponentType() {
        return componentType;
    }

    /**
     * Sets the value of the componentType property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setComponentType(String value) {
        this.componentType = value;
    }

    /**
     * Gets the value of the returnType property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getReturnType() {
        return returnType;
    }

    /**
     * Sets the value of the returnType property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setReturnType(String value) {
        this.returnType = value;
    }

    /**
     * Gets the value of the typeManual property.
     * 
     */
    public boolean isTypeManual() {
        return typeManual;
    }

    /**
     * Sets the value of the typeManual property.
     * 
     */
    public void setTypeManual(boolean value) {
        this.typeManual = value;
    }

    /**
     * Gets the value of the returnTypeReferenced property.
     * 
     */
    public boolean isReturnTypeReferenced() {
        return returnTypeReferenced;
    }

    /**
     * Sets the value of the returnTypeReferenced property.
     * 
     */
    public void setReturnTypeReferenced(boolean value) {
        this.returnTypeReferenced = value;
    }

     

}
