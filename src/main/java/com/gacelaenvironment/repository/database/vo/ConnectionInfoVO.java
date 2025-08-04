 

package com.gacelaenvironment.repository.database.vo;

import com.gacelaenvironment.utils.list.NameVO;
import com.gacelaenvironment.utils.list.ObjectMethodToProcess;
import java.util.ArrayList;
import java.util.List; 

  
public class ConnectionInfoVO extends NameVO {
  
    protected String driverClass; 
    protected List<String> url;

    public ConnectionInfoVO() {
          addObjectMethodToProcess("url",ObjectMethodToProcess.C_RETURN_LIST, false,false,true);
    }
 

    /**
     * Gets the value of the driverClass property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDriverClass() {
        return driverClass;
    }

    /**
     * Sets the value of the driverClass property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDriverClass(String value) {
        this.driverClass = value;
    }

    /**
     * Gets the value of the url property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the url property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getUrl().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link String }
     * 
     * 
     */
    public List<String> getUrl() {
        if (url == null) {
            url = new ArrayList<String>();
        }
        return this.url;
    }

}
