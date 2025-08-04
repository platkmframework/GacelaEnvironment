package com.gacelaenvironment.model.vo;
 
import com.gacelaenvironment.model.vo.utils.ObjectVO; 
import com.gacelaenvironment.utils.clone.CloneUtil;
import com.gacelaenvironment.utils.list.LogicRemoveList;
import com.gacelaenvironment.utils.list.ObjectMethodToProcess;  
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

 
public class DbTableVO  extends ObjectVO{
  
    protected String comment; 
    protected String parentId; 
    protected String className;
    protected LogicRemoveList<DbFieldVO> dbField;
    
    private List listSelectedRoles;
     
    protected boolean bodyHidden;
    protected long order;
    
    protected Map<String, DbFieldVO> mapDfield;
    private String pkContraintName;

    public DbTableVO() {
        
        super();
        
        addObjectMethodToProcess("dbField",ObjectMethodToProcess.C_RETURN_LIST, true,false,false);  
        
        getListAttributesName().add("comment" );
        getListAttributesName().add("parentId");   
        getListAttributesName().add("bodyHidden");  
        getListAttributesName().add("order");  
        getListAttributesName().add("className");  
        getListAttributesName().add("pkContraintName");
        
         mapDfield = new HashMap<>();
         
    }

      
 
    public String getComment() {
        return comment;
    }
 
    public void setComment(String value) {
        this.comment = value;
    }
 
    public String getParentId() {
        return parentId;
    }
 
    public void setParentId(String value) {
        this.parentId = value;
    }
 
    public LogicRemoveList<DbFieldVO> getDbField() {
        if (dbField == null) {
            dbField = new LogicRemoveList<>();
        }
        return this.dbField;
    }
     
    public boolean isBodyHidden() {
        return bodyHidden;
    }

    /**
     * 
     * @param value 
     */
    public void setBodyHidden(boolean value) {
        this.bodyHidden = value;
    }    
    
    public long getOrder() {
        return order;
    }

    /**
     * Sets the value of the order property.
     * 
     */
    public void setOrder(long value) {
        this.order = value;
    }  

    public String getClassName() {
        return className;
    }

    public void setClassName(String className) {
        this.className = className;
    }

    public String getPkContraintName() {
        return pkContraintName;
    }

    public void setPkContraintName(String pkContraintName) {
        this.pkContraintName = pkContraintName;
    }


   public List getListSelectedRoles() {
        if (listSelectedRoles == null) {
            listSelectedRoles = new java.util.ArrayList<>();
        }       
        return listSelectedRoles;
    }    
    
   
   public void cloneFields(){
       for (int i = 0; i < getDbField().size(); i++) {
           DbFieldVO dbFieldVO = dbField.get(i);
           mapDfield.put(dbFieldVO.getId(), (DbFieldVO)CloneUtil.clone(dbFieldVO));
       }
   }
   
   public DbFieldVO getCloneField(String fieldId){
       return mapDfield.get(fieldId);
   }

    public List<DbFieldVO> getFieldByName(List<String> list) {
        
        List<DbFieldVO> listResult = new ArrayList<>();
        
        for (int i = 0; i < getDbField().size(); i++) {
            DbFieldVO dbFieldVO = getDbField().get(i);
            if(list.contains(dbFieldVO.getName())){
                listResult.add(dbFieldVO);
            }
        }
        
        return listResult;
    }

}
