/*
 * Copyright 2015 Gacela Environment, Inc. All rights reserved.
 * Gacela Environment PROPRIETARY/CONFIDENTIAL. Use is subject to license terms.
 */


package com.gacelaenvironment.utils.file;

import com.gacelaenvironment.utils.exceptions.FolderIOException;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.apache.commons.io.FileUtils;
import org.apache.commons.lang3.StringUtils;

/**
 *
 * @author Eduardo IT
 */
public class GacelaFolderUtil {

    public static void createGeneratedFile(String projectPath, String fileName, String source) {

        //String path = convertJavaPackageToFolderPath(projectPath);
        String path = createFolder(projectPath);
        saveFile(path + File.separator + fileName, source);

    }

    public static boolean exists(String fileName) {

        boolean bExist = false;
        File file = new File(fileName);
        bExist = file.exists();

        file = null;

        return bExist;


    }

    public static boolean isEmptyFolder(String folder) {
        boolean bEmpty = false;
        File file = new File(folder);
        bEmpty = (file.exists() && file.isDirectory() && ((file.list() == null || file.list().length == 0)));

        return bEmpty;

    }

    public static boolean isEmptyFolder(File file) {
        boolean bEmpty = false;
        bEmpty = (file.exists() && file.isDirectory() && ((file.list() == null || file.list().length == 0)));

        return bEmpty;

    }

    public static String createFolder(String path) {
        File folder = new File(path);
        if (!folder.exists()) {
            folder.mkdirs();
        }
        return folder.getAbsolutePath();
    }

    public static void saveFile(String fileName, String source) {
        File file = new File(fileName);
        try {
            FileWriter fileWriter = new FileWriter(file);
            fileWriter.write(source);
            fileWriter.close();

        } catch (IOException e) {
            e.printStackTrace();
        }

    }

    public static String convertJavaPackageToFolderPath(String javaPackageName) {
        return javaPackageName.replace(".", File.separator);
    }

    /**
     *
     * @param projectPath
     * @param cg
     * @return
     */
    public static String getFileSource(String projectPath) throws FolderIOException {
        // StringBuilder bufferTexto = new StringBuilder();
        String filePath = convertJavaPackageToFolderPath(projectPath);

        File file = new File(filePath);
        String source = "";

        try {
            source = FileUtils.readFileToString(file, "UTF-8");
        } catch (IOException ex) {
            throw new FolderIOException("Error reading file-:" + projectPath + ". Error: " + ex.getMessage());
        }

        return source;

    }

    public static void copyFileToDirectory(String fileSourcePath, String folderTargetPath) throws FolderIOException {
        File fileSource = new File(fileSourcePath);
        File folderTarget = new File(folderTargetPath);

        try {
            FileUtils.copyFileToDirectory(fileSource, folderTarget);

        } catch (Exception ex) {
            throw new FolderIOException(ex.getMessage() + "source->" + fileSourcePath + ", target->" + folderTargetPath);
        }
    }

    public static void copyDirectoryToDirectory(String folderSourcePath, String folderTargetPath) throws FolderIOException {
        File folderSource = new File(folderSourcePath);
        File folderTarget = new File(folderTargetPath);

        try {
            FileUtils.copyDirectory(folderSource, folderTarget, true);
            folderSource = null;
            folderTarget = null;

        } catch (IOException ex) {
            throw new FolderIOException(ex.getMessage() + "source->" + folderSourcePath + ", target->" + folderTargetPath);
        }
    }

    public static void cleanDirectory(String directoryPath) throws FolderIOException {

        File directory = new File(directoryPath);
        try {

            FileUtils.cleanDirectory(directory);
            directory = null;
        } catch (IOException ex) {
            throw new FolderIOException(ex.getMessage() + " cleaning directory ->" + directoryPath);
        }

    }

    public static void removeDirectory(String directoryPath) throws FolderIOException {
        File directory = new File(directoryPath);
        try {
            FileUtils.deleteDirectory(directory);
            directory = null;
        } catch (IOException ex) {
            throw new FolderIOException(ex.getMessage() + " deleting directory ->" + directoryPath);
        }
    }

    public static void removeDirectory(File directory) throws FolderIOException {
        try {
            FileUtils.deleteDirectory(directory);
            directory = null;
        } catch (IOException ex) {
            throw new FolderIOException(ex.getMessage() + " deleting directory ->" + directory.getAbsolutePath());
        }
    }

    public static String getFileNameFromPath(String filePath) {

        String auxFileName = filePath;
        if(StringUtils.isNotEmpty(filePath)){
            auxFileName = auxFileName.substring(auxFileName.lastIndexOf(File.separator) + 1);
            int lastIndex = auxFileName.lastIndexOf(".");
            if(lastIndex>-1){
                auxFileName = auxFileName.substring(0, lastIndex);
            }
        }
        return auxFileName;
    }

    /***
     * Retorna todos los ficheros que hay dentro de esta carpeta o dentro de las subcarpetas que contiene
     * @param folder carpeta contenedora
     * @param listFiles lista que se retorna con todos los ficheros y que debe haberse pasado por parámetro previamente inicializada
     * @return 
     */
    public static List<File> getListFilesInsideFolder(File folder, List<File> listFiles) {
        if (folder.isFile()) {
            listFiles.add(folder);
        } else {
            for (File oFile : folder.listFiles()) {
                getListFilesInsideFolder(oFile, listFiles);
            }
        }
        return listFiles;
    }

    public static void removeEmptyFolders(File folder) {
        if (folder.isDirectory()) {
            for (File oFolder : folder.listFiles()) {
                removeEmptyFolders(oFolder);
            }
            if (isEmptyFolder(folder)) {
                try {
                    removeDirectory(folder);
                } catch (FolderIOException ex) {
                    Logger.getLogger("gacelaEnvironmentCaseToolErrors").log(Level.SEVERE, null, ex);
                }
            }
        }
    }

    public static void removeEmptyFolders(String folderPath) {
        removeEmptyFolders(new File(folderPath));
    }
    
   
    
    public static String getSystemTempFolder()
    {
        return System.getProperty("java.io.tmpdir");
    }
}
