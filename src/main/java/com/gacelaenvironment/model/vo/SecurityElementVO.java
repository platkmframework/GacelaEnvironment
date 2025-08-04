package com.gacelaenvironment.model.vo;

import com.gacelaenvironment.model.vo.utils.ObjectVO;
import com.gacelaenvironment.utils.list.LogicRemoveList;
import com.gacelaenvironment.utils.list.ObjectMethodToProcess;

 
public class SecurityElementVO   extends ObjectVO{
  
    protected String comment; 
    protected String parentId;       
    protected LogicRemoveList<ModelSecurityPermissionVO> modelSecurityPermission; 
    protected LogicRemoveList<SecurityElementVO> securityElement;
    protected String type;

    public SecurityElementVO() {
        
        getListAttributesName().add("comment"); 
        getListAttributesName().add("parentId");  
        getListAttributesName().add("type");  
        addObjectMethodToProcess("modelSecurityPermission",ObjectMethodToProcess.C_RETURN_LIST, false,true,false);                 
        addObjectMethodToProcess("securityElement",ObjectMethodToProcess.C_RETURN_LIST, true,false,false);                 
    }

    
      
    /**
     * Obtiene el valor de la propiedad comment.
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
     * Define el valor de la propiedad comment.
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
     * Obtiene el valor de la propiedad parentId.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getParentId() {
        return parentId;
    }

    /**
     * Define el valor de la propiedad parentId.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setParentId(String value) {
        this.parentId = value;
    }
   
    public LogicRemoveList<ModelSecurityPermissionVO> getModelSecurityPermission() {
        if (modelSecurityPermission == null) {
            modelSecurityPermission = new LogicRemoveList<>();
        }
        return this.modelSecurityPermission;
    }

    /**
     * Gets the value of the securityElement property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the securityElement property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getSecurityElement().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link SecurityElement }
     * 
     * 
     */
    public LogicRemoveList<SecurityElementVO> getSecurityElement() {
        if (securityElement == null) {
            securityElement = new LogicRemoveList<>();
        }
        return this.securityElement;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

}
