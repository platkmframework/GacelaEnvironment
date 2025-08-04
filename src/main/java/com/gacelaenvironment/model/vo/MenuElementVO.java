package com.gacelaenvironment.model.vo;
 
import com.gacelaenvironment.model.vo.utils.GlobalVO;
import com.gacelaenvironment.utils.list.LogicRemoveList;
import com.gacelaenvironment.utils.list.ObjectMethodToProcess;

 
public class MenuElementVO extends GlobalVO{
   
    protected String parentId; 
    protected String comment;
    protected LogicRemoveList<MenuElementVO> menuElement; 
    protected LogicRemoveList<ModelSecurityPermissionVO> modelSecurityPermission;  

    public MenuElementVO() {
        super();
        
        getListAttributesName().add("parentId"); 
        getListAttributesName().add("comment"); 
        addObjectMethodToProcess("menuElement",ObjectMethodToProcess.C_RETURN_LIST, true,false,false);         
        addObjectMethodToProcess("modelSecurityPermission",ObjectMethodToProcess.C_RETURN_LIST, false,true,false);         
  
    }
 
    
    public LogicRemoveList<ModelSecurityPermissionVO> getModelSecurityPermission() {
        if (modelSecurityPermission == null) {
            modelSecurityPermission = new LogicRemoveList<>();
        }
        return this.modelSecurityPermission;
    }

    public LogicRemoveList<MenuElementVO> getMenuElement() {
        if (menuElement == null) {
            menuElement = new LogicRemoveList<>();
        }
        return this.menuElement;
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

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }
 

}
