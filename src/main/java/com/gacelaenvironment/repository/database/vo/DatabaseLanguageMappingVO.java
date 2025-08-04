 


package com.gacelaenvironment.repository.database.vo;

import com.gacelaenvironment.repository.database.DatabaseLanguageAsociation;
import com.gacelaenvironment.utils.list.LogicRemoveList;
import com.gacelaenvironment.utils.list.NameVO;
import com.gacelaenvironment.utils.list.ObjectMethodToProcess;

  
public class DatabaseLanguageMappingVO extends NameVO {
  
    protected String dataBaseConfigId;  
    protected LogicRemoveList<DatabaseLanguageAsociationVO> databaseLanguageAsociation  ;

    public DatabaseLanguageMappingVO() {
        
        addObjectMethodToProcess("databaseLanguageAsociation",ObjectMethodToProcess.C_RETURN_LIST, false,true,false);
    
    
    }

    /** 
    /**
     * Gets the value of the dataBaseConfigId property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDataBaseConfigId() {
        return dataBaseConfigId;
    }

    /**
     * Sets the value of the dataBaseConfigId property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDataBaseConfigId(String value) {
        this.dataBaseConfigId = value;
    }

     
    /**
     * Gets the value of the databaseLanguageAsociation property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the databaseLanguageAsociation property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getDatabaseLanguageAsociation().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link DatabaseLanguageAsociation }
     * 
     * 
     */
    public LogicRemoveList<DatabaseLanguageAsociationVO> getDatabaseLanguageAsociation () {
        if (databaseLanguageAsociation  == null) {
            databaseLanguageAsociation  = new LogicRemoveList<DatabaseLanguageAsociationVO >();
        }
        return this.databaseLanguageAsociation;
    }

}
