 

package com.gacelaenvironment.repository.database.vo;

import com.gacelaenvironment.utils.list.NameVO; 


public class DataBaseConfigBasicVO extends NameVO {
   
    protected String description;  
    protected String connectionJarPathName;  

    public DataBaseConfigBasicVO() {
         
        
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
    
    
    public void setDescription(String value) {
        this.description = value;
    } 
    /**
     * Gets the value of the connectionJarPathName property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getConnectionJarPathName() {
        return connectionJarPathName;
    }

    /**
     * Sets the value of the connectionJarPathName property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setConnectionJarPathName(String value) {
        this.connectionJarPathName = value;
    }
 

}
