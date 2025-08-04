package com.gacelaenvironment.model.vo;

import com.gacelaenvironment.model.vo.utils.GlobalVO;
import com.gacelaenvironment.model.FinalEndPart;
import com.gacelaenvironment.model.InitEndPart;
import com.gacelaenvironment.model.vo.utils.RelationVOI;
import com.gacelaenvironment.utils.list.ObjectMethodToProcess;

 
public class ModelAssociationVO extends GlobalVO implements RelationVOI{
  
    protected String type;
    protected String comment;  
    protected InitEndPartVO initEndPart;
    protected FinalEndPartVO finalEndPart; 

    public ModelAssociationVO() {
        super();
        addObjectMethodToProcess("initEndPart",ObjectMethodToProcess.C_RETURN_OBJECT, false,true,false);
        addObjectMethodToProcess("finalEndPart",ObjectMethodToProcess.C_RETURN_OBJECT, false,true,false);
        
        getListAttributesName().add("type"); 
        getListAttributesName().add("comment"); 
    } 

   
    /**
     * Gets the value of the type property.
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
     * Sets the value of the type property.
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
     * Gets the value of the initEndPart property.
     * 
     * @return
     *     possible object is
     *     {@link InitEndPart }
     *     
     */
    public InitEndPartVO getInitEndPart() {
        return initEndPart;
    }

    /**
     * Sets the value of the initEndPart property.
     * 
     * @param value
     *     allowed object is
     *     {@link InitEndPart }
     *     
     */
    public void setInitEndPart(InitEndPartVO value) {
        this.initEndPart = value;
    }

    /**
     * Gets the value of the finalEndPart property.
     * 
     * @return
     *     possible object is
     *     {@link FinalEndPart }
     *     
     */
    public FinalEndPartVO getFinalEndPart() {
        return finalEndPart;
    }

    /**
     * Sets the value of the finalEndPart property.
     * 
     * @param value
     *     allowed object is
     *     {@link FinalEndPart }
     *     
     */
    public void setFinalEndPart(FinalEndPartVO value) {
        this.finalEndPart = value;
    } 
    
  @Override
    public String getRelationName() {
        return getName();
    }

    @Override
    public String getRelationClientId() {
        return initEndPart.getModelClassId();
    }

    @Override
    public String getRelationSupplierId() {
        return finalEndPart.getModelClassId();
    }
     
    @Override
    public String getRelationType() {
        return "Association";
    }
    
}
