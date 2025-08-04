package com.gacelaenvironment.model.vo;

import com.gacelaenvironment.model.vo.utils.ComponentVO;
import com.gacelaenvironment.utils.list.LogicRemoveList;
import com.gacelaenvironment.utils.list.ObjectMethodToProcess; 

 
public class ColumnComponentVO  extends ComponentVO{
   
    protected String parentId; 
    protected String comment;
    protected int columCount;         
    protected LogicRemoveList<NodeComponentVO> nodeComponent;
 
    
    public ColumnComponentVO() 
    {
        super();
        getListAttributesName().add("columCount");
        getListAttributesName().add("comment");
        getListAttributesName().add("parentId"); 
        
        addObjectMethodToProcess("nodeComponent",ObjectMethodToProcess.C_RETURN_LIST, true,false,false);
        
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
     * Obtiene el valor de la propiedad columCount.
     * 
     */
    public int getColumCount() {
        return columCount;
    }

    /**
     * Define el valor de la propiedad columCount.
     * 
     */
    public void setColumCount(int value) {
        this.columCount = value;
    }
    
 
    public LogicRemoveList<NodeComponentVO> getNodeComponent() {
        if (nodeComponent == null) {
            nodeComponent = new LogicRemoveList<>();
        }
        return this.nodeComponent;
    }

}
