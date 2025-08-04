package com.gacelaenvironment.model.vo;

import com.gacelaenvironment.utils.list.NameVO;

 
public class ModelSecurityPermissionVO extends NameVO {
  
    protected String permissionId; 
    protected String permissionType;

    public ModelSecurityPermissionVO() {
    }
 

    /**
     * Gets the value of the permissionId property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPermissionId() {
        return permissionId;
    }

    /**
     * Sets the value of the permissionId property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPermissionId(String value) {
        this.permissionId = value;
    }

    /**
     * Gets the value of the permissionType property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPermissionType() {
        return permissionType;
    }

    /**
     * Sets the value of the permissionType property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPermissionType(String value) {
        this.permissionType = value;
    }

}
