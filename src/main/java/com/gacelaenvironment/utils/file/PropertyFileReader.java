/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.gacelaenvironment.utils.file;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import org.apache.commons.io.FileUtils;

/**
 *
 * @author Eduardo IT
 */
public class PropertyFileReader 
{
	
    public Properties readAsProperties(File file) throws IOException
    {
            Map<String, String> map = readAsMap(file);
            Properties p = new Properties();
            p.putAll(map);
            return p;
    }
	
	public Map<String,String > readAsMap(File file) throws IOException
	{
            Map<String, String> map = new HashMap<>();
		
            if(file.exists() && file.isFile())
            {
                List fileContent = FileUtils.readLines(file, "UTF-8");
                for (int i = 0; i < fileContent.size(); i++) 
                {
                        String line  = (String)fileContent.get(i);
                        String[] keyvalue = line.split("=",2);
                        map.put(keyvalue[0], keyvalue[1]);
                }
            }	

            return map;
		
	}
        

}
