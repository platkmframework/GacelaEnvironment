 
package com.gacelaenvironment.repository.database.vo;

import com.gacelaenvironment.utils.list.NameVO;
import com.gacelaenvironment.utils.list.ObjectMethodToProcess;
import java.util.ArrayList;
import java.util.List;

 
public class DatabaseLanguageAsociationVO extends NameVO {
  
    protected String databaseMappingId; 
    protected List<String> lenguageMappingIds;
    protected boolean defaultLanguageTranformer;  
    private String databaseMappingName;
    
    //variables auxiliares, NO se utilizan
    //en el mapeo. Se utilizan solamente para mostrar informacion
    //principalmente en los listados donde se ven los mapeos
    //en el dialogo de DataBaseDialog en el editor y en el repositorio
    List<DataBaseLanguageAuxMapping> listDataBaseLanguageAuxMapping;

  

    public DatabaseLanguageAsociationVO() {
        
        super();
    
        listDataBaseLanguageAuxMapping = new ArrayList<>();
        this.listAttributesName.add("defaultLanguageTranformer");
        this.listAttributesName.add("databaseMappingName");
        addObjectMethodToProcess("lenguageMappingIds",ObjectMethodToProcess.C_RETURN_LIST, false,false,true);
        
    }

    public List<DataBaseLanguageAuxMapping> getListDataBaseLanguageAuxMapping() {
        
        if(listDataBaseLanguageAuxMapping == null){
            listDataBaseLanguageAuxMapping = new ArrayList<>();
        }
        return listDataBaseLanguageAuxMapping;
        
    }

    public void setListDataBaseLanguageAuxMapping(List<DataBaseLanguageAuxMapping> listDataBaseLanguageAuxMapping) {
        this.listDataBaseLanguageAuxMapping = listDataBaseLanguageAuxMapping;
    }
   
     
    public String getDatabaseMappingId() {
        return databaseMappingId;
    }

 
    public void setDatabaseMappingId(String value) {
        this.databaseMappingId = value;
    }

     public List<String> getLenguageMappingIds() {
        if (lenguageMappingIds == null) {
            lenguageMappingIds = new ArrayList<>();
        }
        return this.lenguageMappingIds;
    }

   public String getDatabaseMappingName() {
        return databaseMappingName;
    }

    public void setDatabaseMappingName(String databaseMappingName) {
        this.databaseMappingName = databaseMappingName;
    }

    public DataBaseLanguageAuxMapping addAux(String id, String name) {
        DataBaseLanguageAuxMapping dataBaseLanguageAuxMapping = new DataBaseLanguageAuxMapping(id, name);
        getListDataBaseLanguageAuxMapping().add(dataBaseLanguageAuxMapping);
        
        if(!getLenguageMappingIds().contains(id)){
            getLenguageMappingIds().add(id);
        }
        
        return dataBaseLanguageAuxMapping;
    }
    
    public String getLanguageMappingNames(){
        String languagesNames = "";
        String aux ="";
        
        for (int i = 0; i < getListDataBaseLanguageAuxMapping().size(); i++) {
            
            DataBaseLanguageAuxMapping dataBaseLanguageAuxMapping = getListDataBaseLanguageAuxMapping().get(i);
            languagesNames = languagesNames + aux + dataBaseLanguageAuxMapping.getLanguageMappingName();
            aux = aux + ",";
            
        }
        
        return languagesNames;
    
    }
    
    
    public class DataBaseLanguageAuxMapping {

        protected String lenguageMappingId;
        private String languageMappingName;

        
        public DataBaseLanguageAuxMapping() {
        }

        public DataBaseLanguageAuxMapping(String id, String name) {
            this.lenguageMappingId = id;
            this.languageMappingName = name;
        }

        public String getLanguageMappingName() {
            return languageMappingName;
        }

        public void setLanguageMappingName(String languageMappingName) {
            this.languageMappingName = languageMappingName;
        }
        
 
        public String getLenguageMappingId() {
            return lenguageMappingId;
        }

 
        public void setLenguageMappingId(String value) {
            this.lenguageMappingId = value;
        }
        
        
    
    }

    public boolean isDefaultLanguageTranformer() {
        return defaultLanguageTranformer;
    }

    public void setDefaultLanguageTranformer(boolean defaultLanguageTranformer) {
        this.defaultLanguageTranformer = defaultLanguageTranformer;
    }
    
 
}
