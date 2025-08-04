/*
 * Copyright 2015 Gacela Environment, Inc. All rights reserved.
 * Gacela Environment PROPRIETARY/CONFIDENTIAL. Use is subject to license terms.
 */

package com.gacelaenvironment.repository.export.util;
 
import com.gacelaenvironment.repository.basictemplate.vo.BasicTemplateGroupVO;
import com.gacelaenvironment.repository.basictemplate.vo.TemplateGroupVO;
import com.gacelaenvironment.repository.database.DataBaseConfig;
import com.gacelaenvironment.repository.database.vo.ConnectionInfoVO;
import com.gacelaenvironment.repository.database.vo.DataBaseConfigVO;
import com.gacelaenvironment.repository.database.vo.DatabaseLanguageAsociationVO;
import com.gacelaenvironment.repository.database.vo.DatabaseLanguageMappingVO;
import com.gacelaenvironment.repository.extension.vo.DiagramElementVO;
import com.gacelaenvironment.repository.extension.vo.ExtensionVO;
import com.gacelaenvironment.repository.extension.vo.StereotypeVO;
import com.gacelaenvironment.repository.extension.vo.TaggedValueVO;
import com.gacelaenvironment.repository.language.vo.LanguageMappingVO;
import com.gacelaenvironment.repository.language.vo.MappingVO;
import com.gacelaenvironment.utils.clone.CloneUtil;
import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.collections.Predicate;
import org.apache.commons.io.FileUtils;

/**
 *
 * @author Eduardo IT
 */
public class ExportImportProcess {
    
    public static String C_EXPORT_ARCHITECTURE = "3";
    
    /**
     * Deben tener el mismo id de lenguaje
     * @param languageSource
     * @param languageTarget 
     */
    public void mergeMappingLanguage(LanguageMappingVO languageSource, LanguageMappingVO languageTarget){
    
        if(languageSource!=null && languageTarget!=null){
        
            languageTarget.setDescription(languageSource.getDescription());
            languageTarget.setName(languageSource.getName());
            
            CustomPredicate predicate = new CustomPredicate() {
  
                @Override
                public boolean evaluate(Object o) {
                     return ((MappingVO)o).getId().equals(id);
                }
                
            };
            
            
            for (int i = 0; i < languageSource.getMapping().size(); i++) {
                
                MappingVO mapping = languageSource.getMapping().get(i);
                predicate.id = mapping.getId();
                
                //buscar el mapeo en el target
                MappingVO mappingFound = (MappingVO)CollectionUtils.find(languageTarget.getMapping(), predicate);
                
                if(mappingFound==null){
                   mappingFound =  (MappingVO)CloneUtil.clone(mapping);
                   mappingFound.setNewAction();
                    languageTarget.getMapping().add(mappingFound);
                }else{
                    mappingFound.setArray(mapping.isArray());
                    mappingFound.setName(mapping.getName());
                    mappingFound.setPrimitive(mapping.isPrimitive());
                    mappingFound.setUpdateAction();
                    
                }
                
            }
        
        }
     
    }
    
    /**
     * deben tener el mismo id de extension
     * @param extensionSource
     * @param extensionTarget 
     */
    public void mergeMappingExtension(ExtensionVO extensionSource, ExtensionVO extensionTarget){
    
        if(extensionSource!=null && extensionTarget != null){
        
            extensionTarget.setDescription(extensionSource.getDescription());
            extensionTarget.setName(extensionSource.getName());
            extensionTarget.setUpdateAction();
            
            
            //TAGGED VALUES
            CustomPredicate predicateTV = new CustomPredicate() {
  
                @Override
                public boolean evaluate(Object o) {
                     return ((TaggedValueVO)o).getId().equals(id);
                }
                
            };
            
            for (int i = 0; i < extensionSource.getTaggedValue().size(); i++) {
                
                TaggedValueVO taggedValue = extensionSource.getTaggedValue().get(i);
                predicateTV.id = taggedValue.getId();
                
                //buscar el mapeo en el target
                TaggedValueVO taggedValueFound = (TaggedValueVO)CollectionUtils.find(extensionTarget.getTaggedValue(), predicateTV);
                
                if(taggedValueFound==null){
                    taggedValueFound=(TaggedValueVO)CloneUtil.clone(taggedValue);
                    taggedValueFound.setNewAction();
                    extensionTarget.getTaggedValue().add(taggedValueFound);
                }else{
                    taggedValueFound.setDescription(taggedValue.getDescription());
                    taggedValueFound.setMultiple(taggedValue.isMultiple());
                    taggedValueFound.setName(taggedValue.getName()); 
                    taggedValueFound.setUpdateAction();
                }
                
            }
            
            
            
            //STEREOTYPES
            CustomPredicate predicateST = new CustomPredicate() {
  
                @Override
                public boolean evaluate(Object o) {
                     return ((StereotypeVO)o).getId().equals(id);
                }
                
            };
            
            for (int i = 0; i < extensionSource.getStereotype().size(); i++) {
                
                StereotypeVO stereotype = extensionSource.getStereotype().get(i);
                predicateST.id = stereotype.getId();
                
                //buscar el mapeo en el target
                StereotypeVO stereotypeFound = (StereotypeVO)CollectionUtils.find(extensionTarget.getStereotype(), predicateST);
                
                if(stereotypeFound==null){
                    stereotypeFound = (StereotypeVO)CloneUtil.clone(stereotype);
                    stereotypeFound.setNewAction();
                    extensionTarget.getStereotype().add(stereotypeFound);
                }else{
                    stereotypeFound.setDescription(stereotype.getDescription()); 
                    stereotypeFound.setName(stereotype.getName()); 
                    
                    stereotypeFound.setUpdateAction();
                }
                
                
                for (int j = 0; j < stereotype.getTaggedValue().size(); j++) {

                    TaggedValueVO taggedValue = stereotype.getTaggedValue().get(j);
                    predicateTV.id = taggedValue.getId();

                    //buscar el mapeo en el target
                    TaggedValueVO taggedValueFound = (TaggedValueVO)CollectionUtils.find(extensionTarget.getTaggedValue(), predicateTV);

                    if(taggedValueFound==null){
                        taggedValueFound=(TaggedValueVO)CloneUtil.clone(taggedValue);
                        taggedValueFound.setNewAction();
                        stereotypeFound.getTaggedValue().add(taggedValueFound);
                    }else{
                        taggedValueFound.setDescription(taggedValue.getDescription());
                        taggedValueFound.setMultiple(taggedValue.isMultiple());
                        taggedValueFound.setName(taggedValue.getName()); 
                        taggedValueFound.setUpdateAction();
                    }

                }                
                
            } 
            
            
            
            //DIAGRAM Elements
            CustomPredicate predicateDE = new CustomPredicate() {
  
                @Override
                public boolean evaluate(Object o) {
                     return ((DiagramElementVO)o).getId().equals(id);
                }
                
            };
            
            for (int i = 0; i < extensionSource.getDiagramElement().size(); i++) {
                
                DiagramElementVO diagramElement = extensionSource.getDiagramElement().get(i);
                predicateDE.id = diagramElement.getId();
                
                //buscar el mapeo en el target
                DiagramElementVO diagramElementFound = (DiagramElementVO)CollectionUtils.find(extensionTarget.getDiagramElement(), predicateDE);
                
                if(diagramElementFound==null){
                    
                    DiagramElementVO diagramElementVO = (DiagramElementVO)CloneUtil.clone(diagramElement);
                    diagramElementVO.setNewAction(); 
                    extensionTarget.getDiagramElement().add(diagramElementVO);
                    
                }else{
                    diagramElementFound.setDescription(diagramElement.getDescription()); 
                    diagramElementFound.setName(diagramElement.getName()); 
                    diagramElementFound.getTaggedValueIds().addAll(diagramElement.getTaggedValueIds());
                    diagramElementFound.getStereotypeIds().addAll(diagramElement.getStereotypeIds());
                    diagramElementFound.setUpdateAction();
                }
                
            }            
            
        
        }
     
    }    
    
    
    /**
     * 
     * @param basicTemplateGroupSource
     * @param basicTemplateGroupTarget 
     */
    public void mergeMappingBasicTemplate(BasicTemplateGroupVO basicTemplateGroupSource, 
                                                    BasicTemplateGroupVO basicTemplateGroupTarget){
    
        if(basicTemplateGroupSource!=null && basicTemplateGroupTarget!=null){
         
            basicTemplateGroupTarget.setUpdateAction();
            
            CustomPredicate predicate = new CustomPredicate() {
  
                @Override
                public boolean evaluate(Object o) {
                     return ((TemplateGroupVO)o).getGroupId().equals(id);
                }
                
            };
            
            
            for (int i = 0; i < basicTemplateGroupSource.getTemplateGroup().size(); i++) {
                
                TemplateGroupVO templateGroup = basicTemplateGroupSource.getTemplateGroup().get(i);
                predicate.id = templateGroup.getGroupId();
                
                //buscar el mapeo en el target
                TemplateGroupVO templateGroupFound = (TemplateGroupVO)CollectionUtils.find(basicTemplateGroupTarget.getTemplateGroup(), predicate);
                
                if(templateGroupFound == null){
                    templateGroupFound = (TemplateGroupVO)CloneUtil.clone(templateGroup);
                    templateGroupFound.setNewAction(); 
                    basicTemplateGroupTarget.getTemplateGroup().add(templateGroupFound);
                    
                }else{
                    templateGroupFound.setGroupName(templateGroup.getGroupName());
                    templateGroupFound.getBasicTemplateInfo().addAll(templateGroup.getBasicTemplateInfo());
                    templateGroupFound.setUpdateAction();
                }
                
            }
        
        }
     
    }    
    
    
    /**
     * Deben tener el mismo id de base de datos
     * @param dataBaseConfigSource
     * @param databaseLanguageMappingListSource
     * @param dataBaseConfigTarget
     * @param databaseLanguageMappingListTarget 
     */
    public void mergeMappingDataBase(DataBaseConfigVO dataBaseConfigSource, 
                                     DataBaseConfigVO dataBaseConfigTarget){
    
        if(dataBaseConfigSource!=null && dataBaseConfigTarget!=null){
         
            
            dataBaseConfigTarget.setName(dataBaseConfigSource.getName());
            dataBaseConfigTarget.setDescription(dataBaseConfigSource.getDescription());
            dataBaseConfigTarget.setJarFileName(dataBaseConfigSource.getJarFileName());
            dataBaseConfigTarget.setUpdateAction();
             
            
            //MAPPING
            CustomPredicate predicate = new CustomPredicate() {
  
                @Override
                public boolean evaluate(Object o) {
                     return ((DataBaseConfig)o).getId().equals(id);
                }
                
            };
            
            
            for (int i = 0; i < dataBaseConfigSource.getDbMapping().size(); i++) {
                
                com.gacelaenvironment.repository.database.vo.DbMappingVO mapping = dataBaseConfigSource.getDbMapping().get(i);
                predicate.id = mapping.getId();
                
                //buscar el mapeo en el target
                com.gacelaenvironment.repository.database.vo.DbMappingVO mappingFound = (com.gacelaenvironment.repository.database.vo.DbMappingVO)CollectionUtils.find(dataBaseConfigTarget.getDbMapping(), predicate);
                
                if(mappingFound == null){
                    mappingFound = (com.gacelaenvironment.repository.database.vo.DbMappingVO)CloneUtil.clone(mapping);
                    mappingFound.setNewAction();
                    dataBaseConfigTarget.getDbMapping().add(mappingFound);
                }else{
                    mappingFound.setName(mapping.getName());
                    mappingFound.setUpdateAction();
                }
                
            }
            
            
            
            //CONNECTIO INFO
            CustomPredicate predicateCIF = new CustomPredicate() {
  
                @Override
                public boolean evaluate(Object o) {
                     return ((ConnectionInfoVO)o).getId().equals(id);
                }
                
            };
            
            
            for (int i = 0; i < dataBaseConfigSource.getConnectionInfo().size(); i++) {
                
                ConnectionInfoVO connectionInfo = dataBaseConfigSource.getConnectionInfo().get(i);
                predicateCIF.id = connectionInfo.getId();
                
                //buscar el mapeo en el target
                ConnectionInfoVO connectionInfoFound = (ConnectionInfoVO)CollectionUtils.find(dataBaseConfigTarget.getConnectionInfo(), predicateCIF);
                
                if(connectionInfoFound == null){
                    connectionInfoFound = (ConnectionInfoVO)CloneUtil.clone(connectionInfo);
                    connectionInfoFound.setNewAction();
                    dataBaseConfigTarget.getConnectionInfo().add(connectionInfoFound);
                }else{
                    connectionInfoFound.setDriverClass(connectionInfo.getDriverClass());
                    connectionInfoFound.setUpdateAction();
                }
                
            }            
             
        }
     
    }
    
    /**
     * Deben tener el mismo id de base de datos dataBaseConfigId
     * 
     * Para cada elemento del listado de source buscar el otro en target
     * y luego mapear o insertar uno completameinte nuevo
     * @param databaseLanguageMappingListSource
     * @param databaseLanguageMappingListTarget 
     */
    public void mergeDatabaseLanguageMapping(List<DatabaseLanguageMappingVO> databaseLanguageMappingListSource, 
                                    List<DatabaseLanguageMappingVO> databaseLanguageMappingListTarget){
    
        if(databaseLanguageMappingListSource!=null && databaseLanguageMappingListTarget!=null){
        
          
            CustomPredicate predicateL = new CustomPredicate() {
  
                @Override
                public boolean evaluate(Object o) {
                     return ((DatabaseLanguageMappingVO)o).getId().equals(id);
                }
                
            };
            
            CustomPredicate predicateLA = new CustomPredicate() {
  
                @Override
                public boolean evaluate(Object o) {
                     return ((DatabaseLanguageAsociationVO)o).getDatabaseMappingId().equals(id);
                }
                
            };            
            
            for (int i = 0; i < databaseLanguageMappingListSource.size(); i++) {
                DatabaseLanguageMappingVO databaseLanguageMapping = databaseLanguageMappingListSource.get(i);
                
                //buscar uno con el mismo languageMappingId o el mismo id
                predicateL.id = databaseLanguageMapping.getId(); 
                
                //buscar el mapeo en el target
                DatabaseLanguageMappingVO databaseLanguageMappingFound = (DatabaseLanguageMappingVO)CollectionUtils.find(databaseLanguageMappingListTarget, predicateL);
                
                if(databaseLanguageMappingFound == null){
                    DatabaseLanguageMappingVO databaseLanguageMappingVO = (DatabaseLanguageMappingVO)CloneUtil.clone(databaseLanguageMapping);
                    databaseLanguageMappingVO.setNewAction();
                    databaseLanguageMappingListTarget.add(databaseLanguageMappingVO);
                
                }else{
                    
                    for (int j = 0; j < databaseLanguageMapping.getDatabaseLanguageAsociation().size(); j++) {
                        DatabaseLanguageAsociationVO databaseLanguageAsociation = databaseLanguageMapping.getDatabaseLanguageAsociation().get(j);
                        predicateLA.id = databaseLanguageAsociation.getDatabaseMappingId(); 
                        
                        //buscar el mapeo en el target
                        DatabaseLanguageAsociationVO databaseLanguageAsociationFound = (DatabaseLanguageAsociationVO)CollectionUtils.find(databaseLanguageMappingFound.getDatabaseLanguageAsociation(), predicateLA);
                        if(databaseLanguageAsociationFound==null){
                             databaseLanguageAsociationFound = (DatabaseLanguageAsociationVO)CloneUtil.clone(databaseLanguageAsociation);
                             databaseLanguageAsociationFound.setNewAction();
                             databaseLanguageMappingFound.getDatabaseLanguageAsociation().add(databaseLanguageAsociationFound);
                        }else{
                            databaseLanguageAsociationFound.getLenguageMappingIds().addAll(databaseLanguageAsociationFound.getLenguageMappingIds());
                        }
                        
                    }
                      
                }
                
            }
             
        
        }
     
    }
    
//    
//    /**
//     * 
//     * @param targetFolder: Carpeta raiz antes de la configuracion
//     * @param oldId: carpeta o identificador de la configuracion
//     * @param zipFile fichero compactado con la configuracion a importar
//     * @param mergeLanguage
//     * @param mergeExtension
//     * @param mergeDataBase
//     * @param mergeEngines
//     * @return 
//     */
//    public   String  importConfiguration(File targetFolder,String oldId, File zipFile, boolean mergeLanguage, boolean mergeExtension,
//            boolean mergeDataBase,boolean mergeEngines){
//    
//    
//        String configurationId = null;
//        
//        //descompactar el fichero en una carpeta temp en la raiz del proyecto
//        File tempFolder = new File((new File("")).getAbsolutePath() + File.separator + "tmp");
//
//        if(tempFolder.exists()){
//
//            try {
//                FileUtils.cleanDirectory(tempFolder);
//            } catch (IOException ex) {
//                Logger.getLogger(ExportImportProcess.class.getName()).log(Level.SEVERE, null, ex);
//            }
//            
//        }else{
//            
//            try {
//                FileUtils.forceMkdir(tempFolder);
//            } catch (IOException ex) {
//                Logger.getLogger(ExportImportProcess.class.getName()).log(Level.SEVERE, null, ex);
//            }
//
//        }
//    
//        
//        CompressZipFolder.unzip(zipFile, tempFolder.getAbsolutePath());
//        
//        try {
//        
//            //leer fichero de informacion xml
//            ExportInformation exportInformation = (ExportInformation) JacobXMLoaderFactory.instance().getJacobXMLoader().loadJacobXML(tempFolder.getAbsolutePath(), ExportInformation.class);
//        
//            if(C_EXPORT_ARCHITECTURE.equals(exportInformation.getType())){
//                
//                boolean sameArchitectureFolder = false;
//                //carpeta temporal raiz
//                String architectureId = exportInformation.getId().get(0);
//                File sourceArchFolder = new File(tempFolder.getAbsolutePath() + File.separator + architectureId);
//                
//                //crear nueva carpeta target de arquitectura si no existe(puede ser que el id de arquitectura concida)
//                File targetArchFolder = new File(targetFolder.getAbsolutePath() + File.separator + architectureId);
//                if(!targetArchFolder.exists()){
//                    //crear estructura de arquitectura
//                    String architectureFolder = targetArchFolder.getAbsolutePath();
//                    GacelaFolderUtil.createFolder(architectureFolder);
//                    GacelaFolderUtil.createFolder(architectureFolder + File.separator + DatabaseMappingHandler.C_DATABASE_FOLDER);
//                    GacelaFolderUtil.createFolder(architectureFolder + File.separator + ArchitectureHandler.C_DOCUMENTS_FOLDER);
//                    GacelaFolderUtil.createFolder(architectureFolder + File.separator + ExtensionMappingHandler.C_EXTENSION_FOLDER);
//                    GacelaFolderUtil.createFolder(architectureFolder + File.separator + LanguageMappingHandler.C_LANGUAGE_FOLDER);
//                    GacelaFolderUtil.createFolder(architectureFolder + File.separator + ArchitectureHandler.C_TEMPLATES_FOLDER);
//                    GacelaFolderUtil.createFolder(architectureFolder + File.separator + ArchitectureHandler.C_TEST_FOLDER);                    
//                
//                }else{
//                    //es la misma arquitectura, hay que limpiar siempre primero
//                    sameArchitectureFolder = true;
//                }
//                
//                //por si se desea hacer mege
//                //File oldTargetArchFolder = new File(targetFolder.getAbsolutePath() + File.separator + oldId);
//                
//                //fichero arquitectura source del temporal
//                Architecture sourceArchitecture = (Architecture) JacobXMLoaderFactory.instance().getJacobXMLoader().loadJacobXML(sourceArchFolder.getAbsolutePath() + File.separator + "Architecture.xml", Architecture.class);
//        
//                //LENGUAJE
//                if(mergeLanguage){
//                    //TODO
//                }else{
//                    
//                    File languageSourceFile = new File(sourceArchFolder.getAbsolutePath() + File.separator + LanguageMappingHandler.C_LANGUAGE_FOLDER + File.separator + sourceArchitecture.getLanguageId() + ".xml");
//                    File languageTargetFolder = new File(targetArchFolder.getAbsolutePath() + File.separator + LanguageMappingHandler.C_LANGUAGE_FOLDER);
//                    
//                    if(sameArchitectureFolder){
//                        //se manda a limpiar la carpeta  
//                        FileUtils.cleanDirectory(languageTargetFolder);
//                    }
//                    
//                    //copiando el lenguaje
//                    FileUtils.copyFileToDirectory(languageSourceFile, languageTargetFolder);
//                     
//                }
//                
//                
//                //EXTENSION
//                if(mergeExtension){
//                    //TODO
//                }else{
//                    
//                    File extensionSourceFolder = new File(sourceArchFolder.getAbsolutePath() + File.separator + ExtensionMappingHandler.C_EXTENSION_FOLDER + File.separator + sourceArchitecture.getExtensionId() + ".xml");
//                    File extensionTargetFolder = new File(targetArchFolder.getAbsolutePath() + File.separator + ExtensionMappingHandler.C_EXTENSION_FOLDER);
//                    
//                    if(sameArchitectureFolder){
//                        //se manda a limpiar la carpeta  
//                        FileUtils.cleanDirectory(extensionTargetFolder);
//                    }
//                    
//                    //copiando extension
//                    FileUtils.copyFileToDirectory(extensionSourceFolder, extensionTargetFolder);
//                     
//                }
//                
//                //DATABASE
//                if(mergeDataBase){
//                    //TODO
//                }else{
//                    
//                    File databaseSourceFolder = new File(sourceArchFolder.getAbsolutePath() + File.separator + DatabaseMappingHandler.C_DATABASE_FOLDER);
//                    File databaseTargetFolder = new File(targetArchFolder.getAbsolutePath() + File.separator + DatabaseMappingHandler.C_DATABASE_FOLDER);
//                    
//                    if(sameArchitectureFolder){
//                        //se manda a limpiar la carpeta  
//                        FileUtils.cleanDirectory(databaseTargetFolder);
//                    }
//                    
//                    //copiando database
//                    FileUtils.copyDirectory(databaseSourceFolder, databaseTargetFolder);
//                     
//                }
//                
//                //ENGINES Y PLANTILLAS
//                if(mergeEngines){
//                    //TODO
//                }else{
//                    
//                    File templatesSourceFolder = new File(sourceArchFolder.getAbsolutePath() + File.separator + ArchitectureHandler.C_TEMPLATES_FOLDER);
//                    File templatesTargetFolder = new File(targetArchFolder.getAbsolutePath() + File.separator + ArchitectureHandler.C_TEMPLATES_FOLDER);
//                    
//                    if(sameArchitectureFolder){
//                        //se manda a limpiar la carpeta  
//                        FileUtils.cleanDirectory(templatesTargetFolder);
//                    }
//                    
//                    //copiando database
//                    FileUtils.copyDirectory(templatesSourceFolder, templatesTargetFolder);
//                     
//                }
//                
//                //DOCUMENTACION
//                //-no hay merge
//                File docSourceFolder = new File(sourceArchFolder.getAbsolutePath() + File.separator + ArchitectureHandler.C_DOCUMENTS_FOLDER);
//                File docTargetFolder = new File(targetArchFolder.getAbsolutePath() + File.separator + ArchitectureHandler.C_DOCUMENTS_FOLDER);
//
//                if(sameArchitectureFolder){
//                    //se manda a limpiar la carpeta  
//                    FileUtils.cleanDirectory(docTargetFolder);
//                }
//
//                //copiando documentacion
//                FileUtils.copyDirectory(docSourceFolder, docTargetFolder);
//                
//                
//                //TEST
//                //-no hay merge
//                File testSourceFolder = new File(sourceArchFolder.getAbsolutePath() + File.separator + ArchitectureHandler.C_TEST_FOLDER);
//                File testTargetFolder = new File(targetArchFolder.getAbsolutePath() + File.separator + ArchitectureHandler.C_TEST_FOLDER);
//
//                if(sameArchitectureFolder){
//                    //se manda a limpiar la carpeta  
//                    FileUtils.cleanDirectory(testTargetFolder);
//                }
//
//                //copiando documentacion
//                FileUtils.copyDirectory(testSourceFolder, testTargetFolder);
//                
//                //copiando fichero architecute.xml 
//                JacobXMLoaderFactory.instance().getJacobXMLoader().saveJacobXML(targetArchFolder.getAbsolutePath() + File.separator + "Architecture.xml", sourceArchitecture);
//
//
//                configurationId = sourceArchitecture.getId();
//            }
//            
//            
//        
//        } catch (SaveXMLException ex) {
//            Logger.getLogger(ExportImportProcess.class.getName()).log(Level.SEVERE, null, ex);
//        } catch (IOException ex) {
//            Logger.getLogger(ExportImportProcess.class.getName()).log(Level.SEVERE, null, ex);
//        } catch (LoadXMLException ex) {
//            Logger.getLogger(ExportImportProcess.class.getName()).log(Level.SEVERE, null, ex);
//        }
//    
//    
//        return configurationId;
//    
//    
//    }
    
    
    /**
     * 
     */
    public void cleanTempImportFolder() {
        
        try {
            
            //limpiando carpeta donde se descompacta
            String tempDir = System.getProperty("java.io.tmpdir");
             
            File tempFolder = new File(tempDir + File.separator + ".GacelaEnvironment");
            if(tempFolder.exists()){
                FileUtils.cleanDirectory(tempFolder); 
            }else{ 
                FileUtils.forceMkdir(tempFolder);  
            } 
            
        } catch (IOException ex) {
                Logger.getLogger("gacelaEnvironmentCaseToolErrors").log(Level.SEVERE, null, ex);
        }
        
        
    }
    
    /**
     * 
     * @return 
     */
    public String getGacelaTemporalFolder(){
    
        String gacelaTempFolderPath = null;

        //limpiando carpeta donde se descompacta
        String tempDir = System.getProperty("java.io.tmpdir");

        File tempFolder = new File(tempDir + File.separator + "gacelaEnvironment");
        if(!tempFolder.exists()){
            try {
                FileUtils.forceMkdir(tempFolder);
            } catch (IOException ex) {
                //Logger.getLogger(ExportImportProcess.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        gacelaTempFolderPath = tempFolder.getAbsolutePath(); 
            
        return gacelaTempFolderPath;
    
    }
    

    public abstract class CustomPredicate  implements Predicate  {

                public String id;
                public String id2; 
                
             
    }
}
