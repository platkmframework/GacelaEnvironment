package com.gacelaenvironment.model.vo;

import com.gacelaenvironment.model.vo.utils.GlobalVO;
import com.gacelaenvironment.model.vo.utils.RelationVOI;

 
public class ProcessTransactionVO extends GlobalVO implements RelationVOI{

     
    
    protected String comment;
    
    protected String clientId;
    
    protected String supplierId;
    
    protected boolean customClass;
    
    protected String bpmnBackingClassName;

    public ProcessTransactionVO() {
        super();
        getListAttributesName().add("comment" );
        getListAttributesName().add("clientId" );
        getListAttributesName().add("supplierId" );
        getListAttributesName().add("customClass" );
        getListAttributesName().add("bpmnBackingClassName" );
    }

    public boolean isCustomClass() {
        return customClass;
    }

    public void setCustomClass(boolean customClass) {
        this.customClass = customClass;
    }

    public String getBpmnBackingClassName() {
        return bpmnBackingClassName;
    }

    public void setBpmnBackingClassName(String bpmnBackingClassName) {
        this.bpmnBackingClassName = bpmnBackingClassName;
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
     * Gets the value of the clientId property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getClientId() {
        return clientId;
    }

    /**
     * Sets the value of the clientId property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setClientId(String value) {
        this.clientId = value;
    }

    /**
     * Gets the value of the supplierId property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSupplierId() {
        return supplierId;
    }

    /**
     * Sets the value of the supplierId property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSupplierId(String value) {
        this.supplierId = value;
    }


    @Override
    public String getRelationName() {
        return getName();
    }

    @Override
    public String getRelationClientId() {
        return getClientId();
    }

    @Override
    public String getRelationSupplierId() {
        return getSupplierId();
    }
    
    @Override
    public String getRelationType() {
        return "Dependency";
    }    
}
