 

package com.gacelaenvironment.repository.database.vo;

import com.gacelaenvironment.utils.list.NameVO;

 
public class DbMappingVO extends NameVO {
    
    protected String componentTagId;
    
    

    public DbMappingVO() {
        super();
        
        this.listAttributesName.add("componentTagId");
    }

    public String getComponentTagId() {
        return componentTagId;
    }

    public void setComponentTagId(String componentTagId) {
        this.componentTagId = componentTagId;
    }
  
 

}
