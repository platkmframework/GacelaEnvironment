 

package com.gacelaenvironment.repository.basictemplate.vo;

import com.gacelaenvironment.utils.list.NameVO;

 
public class TemplateInfoVO extends NameVO {
 
    protected String id; 
    protected String name;
    protected String description; 
    protected String resultFileName; 
    protected String resultFilePath;
    protected boolean override;
 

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

    /**
     * Gets the value of the resultFileName property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getResultFileName() {
        return resultFileName;
    }

    /**
     * Sets the value of the resultFileName property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setResultFileName(String value) {
        this.resultFileName = value;
    }

    /**
     * Gets the value of the resultFilePath property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getResultFilePath() {
        return resultFilePath;
    }

    /**
     * Sets the value of the resultFilePath property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setResultFilePath(String value) {
        this.resultFilePath = value;
    }

    /**
     * Gets the value of the override property.
     * 
     */
    public boolean isOverride() {
        return override;
    }

    /**
     * Sets the value of the override property.
     * 
     */
    public void setOverride(boolean value) {
        this.override = value;
    }

}
