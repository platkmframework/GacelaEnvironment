
package com.gacelaenvironment.model.vo;

import com.gacelaenvironment.model.vo.utils.RectangleVO;
import com.gacelaenvironment.utils.list.NameVO;
import com.gacelaenvironment.utils.list.ObjectMethodToProcess;

 
public class ModelReportLabelVO extends NameVO {

     
    protected String label; 
    protected String parentId; 
    protected RectangleVO rectangle;

    public ModelReportLabelVO() {
        
        super();
        addObjectMethodToProcess("rectangle",ObjectMethodToProcess.C_RETURN_OBJECT, false,true,false);
        getListAttributesName().add("label");  
        getListAttributesName().add("parentId");  
       
    }

    public String getParentId() {
        return parentId;
    }

    public void setParentId(String parentId) {
        this.parentId = parentId;
    }
 
    /**
     * Gets the value of the label property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLabel() {
        return label;
    }

    /**
     * Sets the value of the label property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLabel(String value) {
        this.label = value;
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
