
package com.gacelaenvironment.model.vo;
 
import com.gacelaenvironment.utils.list.NameVO;
import com.gacelaenvironment.utils.list.ObjectMethodToProcess;
import java.util.ArrayList;
import java.util.List;

 
public class DiagramElementVO extends NameVO{
   
    protected String description; 
    protected List<String> taggedValueIds;  
    protected List<String> stereotypeIds;
  
    public DiagramElementVO(){
        
        
        addObjectMethodToProcess("taggedValueIds",ObjectMethodToProcess.C_RETURN_LIST, false,false,true);
         addObjectMethodToProcess("stereotypeIds",ObjectMethodToProcess.C_RETURN_LIST, false,false,true);
    }
    
    /**
     * Obtiene el valor de la propiedad description.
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
     * Define el valor de la propiedad description.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDescription(String value) {
        this.description = value;
    }

    /**
     * Gets the value of the taggedValueIds property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the taggedValueIds property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getTaggedValueIds().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link String }
     * 
     * 
     * @return 
     */
    public List<String> getTaggedValueIds() {
        if (taggedValueIds == null) {
            taggedValueIds = new ArrayList<>();
        }
        return this.taggedValueIds;
    }

    public List<String> getStereotypeIds() {
        if (stereotypeIds == null) {
            stereotypeIds = new ArrayList<>();
        }
        return this.stereotypeIds;
    }

    public void setStereotypeIds(List<String> stereotypeIds) {
        this.stereotypeIds = stereotypeIds;
    }
 

}
