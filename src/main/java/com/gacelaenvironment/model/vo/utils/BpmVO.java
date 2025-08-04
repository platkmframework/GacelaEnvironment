/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.gacelaenvironment.model.vo.utils;
  
import java.util.List;

/**
 *
 * @author Eduardo IT
 */
public class BpmVO extends GlobalVO{
     
    protected String bpmnBackingClassName;
    protected boolean customClass;    
       
    
     private List listSelectedRoles;
    
    public BpmVO() 
    {
        super();
        getListAttributesName().add("bpmnBackingClassName"); 
        getListAttributesName().add("customClass");  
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
    
   public List getListSelectedRoles() {
        if (listSelectedRoles == null) {
            listSelectedRoles = new java.util.ArrayList<>();
        }       
        return listSelectedRoles;
    }        
    
}
