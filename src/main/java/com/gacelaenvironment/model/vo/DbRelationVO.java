package com.gacelaenvironment.model.vo; 
 
import com.gacelaenvironment.model.vo.utils.ObjectVO;
import com.gacelaenvironment.model.vo.utils.RelationVOI; 
import com.gacelaenvironment.utils.list.ObjectMethodToProcess;
import java.util.ArrayList;
import java.util.List; 

/**
 * CHANGED: 2016-05-1
 * @author Eduardo
 */
public class DbRelationVO  extends ObjectVO implements RelationVOI{
 
    
    protected String id; 
    protected String name; 
    protected String type; 
    protected String comment; 
    protected String parentTableId; 
    protected String childTableId; 
    protected List<String> parentPkFieldIds; 
    protected List<String> childPkFiledIds;
    protected boolean cascadeDelete;
    
    protected List<String> parentManyToManyPkFieldNames;
    protected List<String> childManyToManyPkFieldNames;

    public DbRelationVO() {
        super();
        addObjectMethodToProcess("parentPkFieldIds",ObjectMethodToProcess.C_RETURN_LIST, false,false,true);
        addObjectMethodToProcess("childPkFiledIds",ObjectMethodToProcess.C_RETURN_LIST, false,false,true);
        
        addObjectMethodToProcess("parentManyToManyPkFieldNames",ObjectMethodToProcess.C_RETURN_LIST, false,false,true);
        addObjectMethodToProcess("childManyToManyPkFieldNames",ObjectMethodToProcess.C_RETURN_LIST, false,false,true);
        
        getListAttributesName().add("type"); 
        getListAttributesName().add("comment"); 
    } 
    
    

    /**
     * Gets the value of the type property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getType() {
        return type;
    }

    /**
     * Sets the value of the type property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setType(String value) {
        this.type = value;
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
     * Gets the value of the parentTableId property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getParentTableId() {
        return parentTableId;
    }

    /**
     * Sets the value of the parentTableId property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setParentTableId(String value) {
        this.parentTableId = value;
    }

    /**
     * Gets the value of the childTableId property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getChildTableId() {
        return childTableId;
    }

    /**
     * Sets the value of the childTableId property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setChildTableId(String value) {
        this.childTableId = value;
    }

    /**
     * Gets the value of the parentPkFieldIds property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the parentPkFieldIds property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getParentPkFieldIds().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link String }
     * 
     * 
     */
    public List<String> getParentPkFieldIds() {
        if (parentPkFieldIds == null) {
            parentPkFieldIds = new ArrayList<>();
        }
        return this.parentPkFieldIds;
    }

    /**
     * Gets the value of the childPkFiledIds property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the childPkFiledIds property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getChildPkFiledIds().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link String }
     * 
     * 
     */
    public List<String> getChildPkFiledIds() {
        if (childPkFiledIds == null) {
            childPkFiledIds = new ArrayList<>();
        }
        return this.childPkFiledIds;
    }

    @Override
    public String getRelationName() {
      return getName();
    }

    @Override
    public String getRelationClientId() {
        return getChildTableId();
    }

    @Override
    public String getRelationSupplierId() {
        return getParentTableId();
    }

    @Override
    public String getRelationType() {
        return "DbRelation";
    }

    public List<String> getParentManyToManyPkFieldNames() {
        return parentManyToManyPkFieldNames;
    }

    public void setParentManyToManyPkFieldNames(List<String> parentManyToManyPkFieldNames) {
        this.parentManyToManyPkFieldNames = parentManyToManyPkFieldNames;
    }

    public List<String> getChildManyToManyPkFieldNames() {
        return childManyToManyPkFieldNames;
    }

    public void setChildManyToManyPkFieldNames(List<String> childManyToManyPkFieldNames) {
        this.childManyToManyPkFieldNames = childManyToManyPkFieldNames;
    }

    public boolean isCascadeDelete() {
        return cascadeDelete;
    }

    public void setCascadeDelete(boolean cascadeDelete) {
        this.cascadeDelete = cascadeDelete;
    }
    
    
    

}
