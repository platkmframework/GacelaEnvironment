package com.gacelaenvironment.model.vo;
 
import com.gacelaenvironment.model.vo.utils.ComponentVO; 
import com.gacelaenvironment.utils.list.LogicRemoveList; 

 
public class TabComponentVO extends ComponentVO {
  
    protected String comment;  
    protected boolean activeTabId;
    protected boolean parentId;
     
    protected LogicRemoveList<TabComponentNodeVO> tabComponentNode;

    public TabComponentVO() {
        super();
        getListAttributesName().add("comment" );
        getListAttributesName().add("activeTabId" );
        getListAttributesName().add("parentId" );
        getListAttributesName().add("root" ); 
    }

    public LogicRemoveList<TabComponentNodeVO> getTabComponentNode() {
        if (tabComponentNode == null) {
            tabComponentNode = new LogicRemoveList<>();
        }
        return this.tabComponentNode;
    }
    
    public boolean isActiveTabId() {
        return activeTabId;
    }

    public void setActiveTabId(boolean activeTabId) {
        this.activeTabId = activeTabId;
    }

    public boolean isParentId() {
        return parentId;
    }

    public void setParentId(boolean parentId) {
        this.parentId = parentId;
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
 


}
