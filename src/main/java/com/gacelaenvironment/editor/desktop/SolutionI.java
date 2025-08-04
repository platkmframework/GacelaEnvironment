/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.gacelaenvironment.editor.desktop;

import com.gacelaenvironment.utils.Element;
import java.util.List;

/**
 *
 * @author Eduardo IT
 */
public interface SolutionI {
    
    public List<Element> fastSearch(String text, String objectClassName);
    
     public Object getModelObjectById(String modelObjectId);
     
     public Object getGacelModel();
    
}
