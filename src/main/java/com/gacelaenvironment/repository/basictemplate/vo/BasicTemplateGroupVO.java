
package com.gacelaenvironment.repository.basictemplate.vo;

import com.gacelaenvironment.utils.list.LogicRemoveList;
import com.gacelaenvironment.utils.list.NameVO; 
import com.gacelaenvironment.utils.list.ObjectMethodToProcess;
 
public class BasicTemplateGroupVO extends NameVO {
 
    protected LogicRemoveList<TemplateGroupVO> templateGroup  ;

    public BasicTemplateGroupVO() {
        addObjectMethodToProcess("templateGroup",ObjectMethodToProcess.C_RETURN_LIST, false,true,false);
        
    }

    
    
    /**
     * Gets the value of the templateGroup property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the templateGroup property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getTemplateGroup().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link TemplateGroup }
     * 
     * 
     */
    public LogicRemoveList<TemplateGroupVO> getTemplateGroup () {
        if (templateGroup  == null) {
            templateGroup  = new LogicRemoveList<TemplateGroupVO>();
        }
        return this.templateGroup ;
    }

}
