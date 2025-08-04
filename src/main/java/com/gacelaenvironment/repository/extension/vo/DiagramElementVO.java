 

package com.gacelaenvironment.repository.extension.vo;
 
import com.gacelaenvironment.utils.list.NameVO; 
import com.gacelaenvironment.utils.list.ObjectMethodToProcess;
import java.util.ArrayList;
import java.util.List;

 
public class DiagramElementVO extends NameVO{
  
    protected String description; 
     protected List<String> taggedValueIds;
    protected List<String> stereotypeIds;

    public DiagramElementVO() {
        
         addObjectMethodToProcess("taggedValueIds",ObjectMethodToProcess.C_RETURN_LIST, false,false,true);
          addObjectMethodToProcess("stereotypeIds",ObjectMethodToProcess.C_RETURN_LIST, false,false,true);
    }
 

    /**
     * Gets the value of the description property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDescription() {
        return description;
    }

    /**
     * Sets the value of the description property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDescription(String value) {
        this.description = value;
    }
 
    public List<String> getTaggedValueIds() {
        if (taggedValueIds == null) {
            taggedValueIds = new ArrayList<String>();
        }
        return this.taggedValueIds;
    }

    
    
    public List<String> getStereotypeIds() {
        if (stereotypeIds == null) {
            stereotypeIds = new ArrayList<String>();
        }
        return this.stereotypeIds;
    }

}
