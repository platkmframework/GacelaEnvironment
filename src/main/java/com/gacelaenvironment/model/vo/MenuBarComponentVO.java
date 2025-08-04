package com.gacelaenvironment.model.vo;

import com.gacelaenvironment.model.vo.utils.ComponentVO;
import com.gacelaenvironment.utils.list.LogicRemoveList;
import com.gacelaenvironment.utils.list.ObjectMethodToProcess;


public class MenuBarComponentVO extends ComponentVO {
 
    protected String comment; 
    protected String parentId;
    protected LogicRemoveList<MenuComponentVO> menuComponent; 

    public MenuBarComponentVO() {
        super();
         addObjectMethodToProcess("menuComponent",ObjectMethodToProcess.C_RETURN_LIST, true,false,false);
          
         getListAttributesName().add("comment" );
         getListAttributesName().add("parentId");  
        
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

  
 
    public String getParentId() {
        return parentId;
    }

  
    public void setParentId(String value) {
        this.parentId = value;
    }
 
  
    public LogicRemoveList<MenuComponentVO> getMenuComponent() {
        if (menuComponent == null) {
            menuComponent = new LogicRemoveList<>();
        }
        return this.menuComponent;
    }
 
 
   
 

}
