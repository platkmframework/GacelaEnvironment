package com.gacelaenvironment.model.vo;
  
import com.gacelaenvironment.model.vo.utils.GlobalVO;
import com.gacelaenvironment.utils.list.LogicRemoveList;
import com.gacelaenvironment.utils.list.ObjectMethodToProcess; 
 
public class ModelReportVO extends GlobalVO {
  
    protected String comment;  
    
    protected String parentId;
    protected String sqlWhere; 
    
    protected LogicRemoveList<ModelSqlFieldVO> modelSqlField;

    public ModelReportVO() {
        super();
        getListAttributesName().add("comment" );
        getListAttributesName().add("parentId" );  
        getListAttributesName().add("sqlWhere" );  
        
        addObjectMethodToProcess("modelSecurityPermission",ObjectMethodToProcess.C_RETURN_LIST, false,true,false);
           
    }

    public LogicRemoveList<ModelSqlFieldVO> getModelSqlField() {
        if (modelSqlField == null) {
            modelSqlField = new LogicRemoveList<>();
        }
        return this.modelSqlField;
    }

    public String getSqlWhere() {
        return sqlWhere;
    }

    public void setSqlWhere(String sqlWhere) {
        this.sqlWhere = sqlWhere;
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
 

    /**
     * Gets the value of the parentId property.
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
     * Sets the value of the parentId property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setParentId(String value) {
        this.parentId = value;
    }
 


}
