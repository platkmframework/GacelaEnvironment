/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.gacelaenvironment.utils.file;

/**
 *
 * @author Eduardo IT
 */
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException; 
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import java.util.zip.ZipOutputStream;


/**
 * 
 * @author lostuti
 */
public class CompressZipFolder {


    /** 
     * 
     * @param sourceFolderPath
     * @param destZipName
     * @throws FileNotFoundException 
     */
    public static void zipFolder(String sourceFolderPath, String destZipName) throws FileNotFoundException, IOException  {
 
            FileOutputStream fos = new FileOutputStream(destZipName);
            ZipOutputStream zos = new ZipOutputStream(fos);
            //level - the compression level (0-9)
            zos.setLevel(9);

            System.out.println("Begin to compress folder : " + sourceFolderPath + " to " + destZipName);
            addFolder(zos, sourceFolderPath, sourceFolderPath);

            zos.close();
            System.out.println("Program ended successfully!");
    }
        
    
    private static void addFolder(ZipOutputStream zos,String folderName,String baseFolderName) throws IOException {
        
        File f = new File(folderName);
        if(f.exists()){
            if(f.isDirectory()){
                File f2[] = f.listFiles();
                for(int i=0;i<f2.length;i++){
                        addFolder(zos,f2[i].getAbsolutePath(),baseFolderName);	
                }
            }else{
                
                //add file
                //extract the relative name for entry purpose
                String entryName =  folderName.substring(baseFolderName.length()+1,folderName.length());
                System.out.print("Adding entry " + entryName + "...");
                ZipEntry ze= new ZipEntry(entryName);
                zos.putNextEntry(ze);
                FileInputStream in = new FileInputStream(folderName);
                int len;
                byte buffer[] = new byte[1024];
                while ((len = in.read(buffer)) > 0) {
                        zos.write(buffer, 0, len);
                }
                
                in.close();
                zos.closeEntry();
                System.out.println("OK!");
           }
        }else{
                System.out.println("File or directory not found " + folderName);
        }
    }
    
    
    public static void unzip(File zipFile, String targerFolder) throws FileNotFoundException, IOException{
        
        
        ZipInputStream zipInputStream = new ZipInputStream(new FileInputStream(zipFile.getAbsolutePath()));


        ZipEntry entry = null;
        while ((entry = zipInputStream.getNextEntry()) != null) {

            // Write the entry to the output
            File file = new File(targerFolder + File.separator + entry.getName());
            checkParentExist(file);

            FileOutputStream fileOutputStream = new FileOutputStream(file);
            int len;
            byte buffer[] = new byte[1024];
            while ((len = zipInputStream.read(buffer)) > 0) {
                    fileOutputStream.write(buffer, 0, len);
            }
            fileOutputStream.flush();
            fileOutputStream.close();


        }

    }
     

    private static void checkParentExist(File file) {
        
        File parentFile = file.getParentFile();
        if(parentFile!=null && 
                    !parentFile.exists()){
             
            checkParentExist(parentFile);
         
            GacelaFolderUtil.createFolder(parentFile.getAbsolutePath());
        }
        
         
        
    }
    
}