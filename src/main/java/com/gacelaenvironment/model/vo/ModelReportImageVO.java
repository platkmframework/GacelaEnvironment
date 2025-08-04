
package com.gacelaenvironment.model.vo;

import com.gacelaenvironment.model.vo.utils.RectangleVO;
import com.gacelaenvironment.utils.list.NameVO;
import com.gacelaenvironment.utils.list.ObjectMethodToProcess;

 
public class ModelReportImageVO extends NameVO {

    
    protected String parentId;   
    protected RectangleVO rectangle;

    public ModelReportImageVO() {
        
        super();
        addObjectMethodToProcess("rectangle",ObjectMethodToProcess.C_RETURN_OBJECT, false,true,false);
     
       
getListAttributesName().add("parentId");  
       
    }

    public String getParentId() {
        return parentId;
    }

    public void setParentId(String parentId) {
        this.parentId = parentId;
    }
 
    

    /**
     * Gets the value of the rectangle property.
     * 
     * @return
     *     possible object is
     *     {@link Rectangle }
     *     
     */
    public RectangleVO getRectangle() {
        return rectangle;
    }

    /**
     * Sets the value of the rectangle property.
     * 
     * @param value
     *     allowed object is
     *     {@link Rectangle }
     *     
     */
    public void setRectangle(RectangleVO value) {
        this.rectangle = value;
    }

}
