/*
 * Copyright 2015 Gacela Environment, Inc. All rights reserved.
 * Gacela Environment PROPRIETARY/CONFIDENTIAL. Use is subject to license terms.
 */

package com.gacelaenvironment.utils;
 
import com.gacelaenvironment.utils.image.ImageHelper;
import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.ImageIcon;
import javax.swing.JDialog;
import org.apache.commons.io.FileUtils;
import org.apache.commons.lang3.StringUtils;


/**
 * 
 * @author Eduardo IT
 *
 */
public class Util {
    
    public static final String C_GACELAENVIRONMENT_GENERATION_TEMP_FOLDER = ".GacelaEnvironment";
    public static String C_GACELAENVIRONMENT_GENERATION_TEMP_FILE   = "generationTempFolder.vm";    
 
    public static ImageIcon logoImageIcon;
            
    private static Map<String, Integer> mapNexNumber;
    
    public static boolean isEmpty(String value){
            return (value == null || "".equals(value.trim()));
    }

    public static String deleteNoCardinalUpcaseNextLetter(String text){

        String textAux = text.toLowerCase();
        char[] matriz = textAux.toCharArray();
        for ( int i=0;  i <  matriz.length;  i++){
            char caracter = matriz[i];
            String letter = String.valueOf(caracter);
            if(!("abcdefghijklmnopqrstuvwxyz0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ".contains(letter))){
                matriz[i] = " ".charAt(0);
                if( (i + 1) < matriz.length ) {
                    matriz[i + 1] = String.valueOf(matriz[i+ 1]).toUpperCase().charAt(0);
                }
            }
        }


        String textResult = "";
        for ( int i=0;  i <  matriz.length;  i++){
            if( !" ".equals(String.valueOf(matriz[i]))){
                textResult = textResult + String.valueOf(matriz[i]);
                //upper case first character
                if(textResult.length()==1){
                    textResult = textResult.toUpperCase();
                }
            }
        }


        return textResult;
    }
    
    
    public static String converToRealFolderName(String text)
    {

        String textAux = text.toLowerCase();
        char[] matriz = textAux.toCharArray();
        for ( int i=0;  i <  matriz.length;  i++){
            char caracter = matriz[i];
            String letter = String.valueOf(caracter);
            if(!("abcdefghijklmnopqrstuvwxyz0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ".contains(letter))){
                matriz[i] = "_".charAt(0);
                //if( (i + 1) < matriz.length ) {
                //    matriz[i + 1] = String.valueOf(matriz[i+ 1]).toUpperCase().charAt(0);
                //}
            }
        }


        String textResult = String.valueOf(matriz);
//        for ( int i=0;  i <  matriz.length;  i++){
//            if( !" ".equals(String.valueOf(matriz[i]))){
//                textResult = textResult + String.valueOf(matriz[i]);
//                //upper case first character
//                if(textResult.length()==1){
//                    textResult = textResult.toUpperCase();
//                }
//            }
//        }


        return textResult;
    }    

    public  static  String firstLowerCase(String value) {

        if (value == null || "".equals(value)) {
            return value;
        }
        if (value.length() == 1) {
            return value.toUpperCase();
        }
        return (value.substring(0, 1)).toLowerCase() + value.substring(1);
    }
    
    public  static  String firstUpperCase(String value) {

        if (value == null || "".equals(value)) {
            return value;
        }
        if (value.length() == 1) {
            return value.toUpperCase();
        }
        return (value.substring(0, 1)).toUpperCase() + value.substring(1);
    }    
    
    
    public static String generateId() {
        Integer rand = new Random().nextInt();
        if (rand < 0) {
            rand *= -1;
        }
        return String.valueOf(new GregorianCalendar().getTimeInMillis()) + rand;
    }

    /**
     * Al valor del parametro de entrada, se le pone en mayuscula la primera letra y
     * las demas en minuscula.
     * Si existe algun caracter que no sea letra, se elimina y el proximo caracter
     * se pone en mayuscula
     * @param name
     * @return 
     */
    public static String fixToEntityName(String name) {
        return fixName(name, null, true);
    }
    
    public static String fixToEntityFileName(String name) {
        return fixName(name, ".", true);
    }    
    
    public static String fixToAttributeName(String name) {
        return fixName(name, null, false);
    }
    
   
    
    public static String fixName(String name, String extraCharacters,  boolean firstUpperCase) {
       String result = "";
       String pattern ="abcdefghijklmnopqrstuvwxyz";
       String patternNumber ="1234567890";
       
       if(StringUtils.isNotEmpty(extraCharacters)){
           pattern+=extraCharacters;
       }
       
       if(StringUtils.isNotEmpty(name) && !"".equals(name.trim()) ){
          String auxName = name.trim();
          
          //todo en minuscula
          auxName = auxName.toLowerCase();
          boolean primerCaractOk = false;
          boolean nextUpperCase  = false;
          for (int i = 0; i < auxName.length(); i++) {
               char  varChar = auxName.charAt(i);
               if(pattern.contains(String.valueOf(varChar))){
                   //es un caracter alfa numerico
                   if(!primerCaractOk){
                       if(firstUpperCase){
                            varChar = Character.toUpperCase(varChar);
                       }else{
                           varChar = Character.toLowerCase(varChar);
                       }
                       result  = result + String.valueOf(varChar);
                       primerCaractOk = true;
                       nextUpperCase = false;
                   }else{
                       if(nextUpperCase){
                           varChar = Character.toUpperCase(varChar);
                           result  = result + String.valueOf(varChar);
                           nextUpperCase = false;
                       }else{
                           result  = result + String.valueOf(varChar);
                       }
                   }
               }else{
                   if(i>0 && patternNumber.contains(String.valueOf(varChar)))
                   {
                      //es un numero y no es el primer caracter, se deja adicionar
                      result  = result + String.valueOf(varChar);
                   }else
                   {
                      //no es alfa numerico y se marca que el proximo va en mayuscula
                      nextUpperCase = true;
                   }
                   
               } 
           }
           
          if(StringUtils.isEmpty(result)){
              result = "No Name Found";
          }
          
       }
       
       return result;
    }
    
    
  public static boolean isFilenameValid(String file) {
    File f = new File(file);
    try {
       f.getCanonicalPath();
       return true;
    }
    catch (IOException e) {
       return false;
    }
  }    
  
  
    public static String[] customSplit(String source , String strSpliter, String initValue ){
    
        List<String> list = new ArrayList<>();
        String auxSource = source;
        
        if(StringUtils.isNotEmpty(initValue)){
            list.add(initValue);
        }
        
        if(!StringUtils.isEmpty(auxSource)){
        
            int index = auxSource.indexOf(strSpliter);
            if(index>-1){
                
                while(index>-1){ 
                    String value = auxSource.substring(0, index);
                    list.add(value);
                    index++;

                    if(index>auxSource.length()){
                        break;
                    }else{
                        auxSource = auxSource.substring(index);
                        index = auxSource.indexOf(strSpliter);

                        if(index<0  &&  StringUtils.isNotEmpty(auxSource.trim())){
                            list.add(auxSource.trim());
                        }
                    }

                }
                
            }else{
                list.add(auxSource.trim());
            }
        }
        
        
        
        Object[] temp =  list.toArray();
        return Arrays.copyOf(temp, temp.length, String[].class);
      
    }  
    
    

    public static int nextNumber(Class classType){
    
        int nextNumber = 0;
        
        if(classType!=null){
            String name = classType.getSimpleName();
            
            if(mapNexNumber == null){
                mapNexNumber = new HashMap<>();
            }

            if (!mapNexNumber.containsKey(name)){
                mapNexNumber.put(name,0);
            }

            nextNumber = mapNexNumber.get(name);
            
            nextNumber++;
            mapNexNumber.put(name,nextNumber);
        
        }
        
        return nextNumber;
        
    }
    
    public static boolean hasNoCardinalLetter (String text){

        boolean ok = true;
        String textAux = text.toLowerCase();
        char[] matriz = textAux.toCharArray();
        for ( int i=0;  i <  matriz.length;  i++){
            char caracter = matriz[i];
            String letter = String.valueOf(caracter);
            if(!("abcdefghijklmnopqrstuvwxyz0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ ".contains(letter))){
                ok = false;
                break;
            }
        }
 
        return ok;
    } 
    
    public static boolean hasNoCardinalLetterDBName (String text){

        boolean ok = false;
        String textAux = text.toLowerCase();
        char[] matriz = textAux.toCharArray();
        for ( int i=0;  i <  matriz.length;  i++){
            char caracter = matriz[i];
            String letter = String.valueOf(caracter);
            if(!("abcdefghijklmnopqrstuvwxyz0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ_-".contains(letter))){
                ok = true;
                break;
            }
        }
 
        return ok;
    }     
    
    
    
    public static String stringToHex(String base)
    {
     StringBuilder buffer = new StringBuilder();
     int intValue;
     for(int x = 0; x < base.length(); x++)
         {
         int cursor = 0;
         intValue = base.charAt(x);
         String binaryChar = Integer.toBinaryString(base.charAt(x));
         for(int i = 0; i < binaryChar.length(); i++)
             {
             if(binaryChar.charAt(i) == '1')
                 {
                 cursor += 1;
             }
         }
         if((cursor % 2) > 0)
             {
             intValue += 128;
         }
         buffer.append(Integer.toHexString(intValue)).append(" ");
     }
     return buffer.toString();
    }
    
    
    /**
     * 
     * @param array
     * @param myNumber
     * @return 
     */
    public static int findNearestNumber(List<Integer>  array,int myNumber)
    {

        int min=0,max=0,nearestNumber;

        for(int i=0;i<array.size();i++)
        {
            if(array.get(i)<myNumber)
            {
                if(min==0)
                {
                    min=array.get(i);
                }
                else if(array.get(i)>min)
                {
                    min=array.get(i);
                }
            }
            else if(array.get(i)>myNumber)
            {
                if(max==0)
                {
                    max=array.get(i);
                }
                else if(array.get(i)<max)
                {
                    max=array.get(i);
                }
            }
            else
            {
                return array.get(i);
            }
        }

        if(Math.abs(myNumber-min)<Math.abs(myNumber-max))
        {
            nearestNumber=min;
        }
        else
        {
            nearestNumber=max;
        }

        return nearestNumber;
    }    

    /**
     * 
     * @param interceptionList
     * @param index
     * @return 
     */
    public static List<Integer> findLowerestNumber(List<Integer> interceptionList, int index) {
        
        List<Integer> list = new ArrayList<>(); 
        if(interceptionList!=null){
            for (int i = 0; i < interceptionList.size(); i++) {
                Integer indexAux = interceptionList.get(i);
                if(index>indexAux){
                    list.add(i);
                }
            }
        } 
        return list;
        
    }

  
    /**
     * 
     * @param interceptionList
     * @param index
     * @return 
     */
    public static List<Integer> findBiggestNumber(List<Integer> interceptionList, int index) {
        List<Integer> list = new ArrayList<>(); 
        if(interceptionList!=null){
            for (int i = 0; i < interceptionList.size(); i++) {
                Integer indexAux = interceptionList.get(i);
                if(index<indexAux){
                    list.add(i);
                }
            }
        } 
        return list;
    }

    
    public static String getFileExtension(String fileName) {
       
        String ext = "";
        if(StringUtils.isNotEmpty(fileName)){
            int pos = fileName.lastIndexOf(".");
            if(pos>-1){
                ext = fileName.substring(pos+1);
            }
        } 
        
        return ext;
    }
    

    public  static String chequearCarpetaTemp() 
    { 
        String tempFileGen = "";
        try 
        {
        
            String pcTemporalFolder = System.getProperty("java.io.tmpdir");
            File tempFolder = new File(pcTemporalFolder + File.separator + C_GACELAENVIRONMENT_GENERATION_TEMP_FOLDER);

            if(tempFolder.exists()){ 
                FileUtils.cleanDirectory(tempFolder); 
            }else{ 
                FileUtils.forceMkdir(tempFolder);  
            }   

            tempFileGen = tempFolder.getAbsolutePath();

            File file = new File(tempFileGen + File.separator + C_GACELAENVIRONMENT_GENERATION_TEMP_FILE); 
            FileUtils.writeStringToFile(file, "##", "UTF-8");
        
        } catch ( IOException ex) 
        {
                Logger.getLogger("gacelaEnvironmentCaseToolErrors").log(Level.SEVERE, null, ex);
        }    
        
        return tempFileGen;
        
    } 
    
    public static ImageIcon getDialogImage(){
        
        if(logoImageIcon==null){
            logoImageIcon = ImageHelper.loadImage("/com/gacelaenvironment/desktop/resources/favicon.png");
        }
        return logoImageIcon;
    }

    public static void setDialogImage(JDialog jdialog) {
       jdialog.setIconImage(getDialogImage().getImage()); 
    }

    /**
     * 
     * @param fileName
     * @return 
     */
    public static String removeExtension(String fileName) {
        
        if(fileName != null)
        {
            int index = fileName.lastIndexOf(".");
            if(index >- 1)
            {
                fileName = fileName.substring(0,index);
            }
        }
        
        return fileName;
    }

    public static String formatDate(String format) 
    {
        LocalDateTime ldt = LocalDateTime.now();
        return DateTimeFormatter.ofPattern(format, Locale.ENGLISH).format(ldt); 
    }

}
