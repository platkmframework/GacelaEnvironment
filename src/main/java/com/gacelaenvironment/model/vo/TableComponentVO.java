package com.gacelaenvironment.model.vo;
 
import com.gacelaenvironment.model.vo.utils.ComponentVO; 
import com.gacelaenvironment.utils.list.LogicRemoveList;
import com.gacelaenvironment.utils.list.ObjectMethodToProcess;
 

/**
 * 
 * @author Eduardo IT
 */
public class TableComponentVO extends ComponentVO {
  
    protected String comment;   
    protected boolean parentId;
     
    protected LogicRemoveList<RowComponentVO> rowComponent;
    
    public TableComponentVO() 
    {
        super();
        getListAttributesName().add("comment" ); 
        getListAttributesName().add("parentId" ); 
        addObjectMethodToProcess("rowComponent",ObjectMethodToProcess.C_RETURN_LIST, true,false,false);
    }
      
 
    public LogicRemoveList<RowComponentVO> getRowComponent() 
    {
        if (rowComponent == null) 
        {
            rowComponent = new LogicRemoveList<>();
        }
        return this.rowComponent;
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

    public boolean isParentId() {
        return parentId;
    }
 


}
