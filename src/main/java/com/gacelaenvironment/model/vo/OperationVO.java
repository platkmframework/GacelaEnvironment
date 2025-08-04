package com.gacelaenvironment.model.vo;

import com.gacelaenvironment.model.vo.utils.GlobalVO;
import com.gacelaenvironment.utils.list.LogicRemoveList;
import com.gacelaenvironment.utils.list.ObjectMethodToProcess;

 
public class OperationVO extends GlobalVO {
 
    
    protected String comment;
    
    protected String visibility; 
    protected boolean _abstract;
    
    protected String concurrency;
    
    protected String ownerScope;
    protected boolean query;
    
    protected String typeModifier;
    
    protected String returnType;
    
    protected boolean returnTypeReferenced;  
     
    protected boolean typeManual;
    
    protected LogicRemoveList<ParametersVO> parameters;

    public OperationVO() {
        super();
        addObjectMethodToProcess("parameters",ObjectMethodToProcess.C_RETURN_LIST, true,false,false);
        
        getListAttributesName().add("comment" );
        getListAttributesName().add("visibility" );
        getListAttributesName().add("_abstract" );
        getListAttributesName().add("concurrency" );
        getListAttributesName().add("ownerScope" );
        getListAttributesName().add("query" );
        getListAttributesName().add("typeModifier" );
        getListAttributesName().add("returnType" );
        getListAttributesName().add("returnTypeReferenced" );
        getListAttributesName().add("typeManual" );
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
     * Gets the value of the abstract property.
     * 
     */
    public boolean isAbstract() {
        return _abstract;
    }

    /**
     * Sets the value of the abstract property.
     * 
     */
    public void setAbstract(boolean value) {
        this._abstract = value;
    }

    /**
     * Gets the value of the concurrency property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getConcurrency() {
        return concurrency;
    }

    /**
     * Sets the value of the concurrency property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setConcurrency(String value) {
        this.concurrency = value;
    }

    /**
     * Gets the value of the ownerScope property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getOwnerScope() {
        return ownerScope;
    }

    /**
     * Sets the value of the ownerScope property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setOwnerScope(String value) {
        this.ownerScope = value;
    }

    /**
     * Gets the value of the query property.
     * 
     */
    public boolean isQuery() {
        return query;
    }

    /**
     * Sets the value of the query property.
     * 
     */
    public void setQuery(boolean value) {
        this.query = value;
    }

    /**
     * Gets the value of the typeModifier property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTypeModifier() {
        return typeModifier;
    }

    /**
     * Sets the value of the typeModifier property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTypeModifier(String value) {
        this.typeModifier = value;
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

    public boolean isReturnTypeReferenced() {
        return returnTypeReferenced;
    }

    public void setReturnTypeReferenced(boolean returnTypeReferenced) {
        this.returnTypeReferenced = returnTypeReferenced;
    }



 

    /**
     * Gets the value of the parameters property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the parameters property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getParameters().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link Parameters }
     * 
     * 
     */
    public LogicRemoveList<ParametersVO> getParameters() {
        if (parameters == null) {
            parameters = new LogicRemoveList<ParametersVO>();
        }
        return this.parameters;
    }

    public boolean isTypeManual() {
        return typeManual;
    }

    public void setTypeManual(boolean typeManual) {
        this.typeManual = typeManual;
    }
    
    

}
