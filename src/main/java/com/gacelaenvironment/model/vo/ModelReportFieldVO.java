
package com.gacelaenvironment.model.vo;

import com.gacelaenvironment.model.vo.utils.RectangleVO;
import com.gacelaenvironment.utils.list.NameVO;
import com.gacelaenvironment.utils.list.ObjectMethodToProcess;

 
public class ModelReportFieldVO extends NameVO {

      
    protected RectangleVO rectangle;
    protected String parentId; 
    protected String modelSqlFieldId; 
     
     
    public ModelReportFieldVO() {
        
        super();
        addObjectMethodToProcess("rectangle",ObjectMethodToProcess.C_RETURN_OBJECT, false,true,false);
       
        getListAttributesName().add("parentId");  
        getListAttributesName().add("modelSqlFieldId");  
       
    }

    public String getModelSqlFieldId() {
        return modelSqlFieldId;
    }

    public void setModelSqlFieldId(String modelSqlFieldId) {
        this.modelSqlFieldId = modelSqlFieldId;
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
