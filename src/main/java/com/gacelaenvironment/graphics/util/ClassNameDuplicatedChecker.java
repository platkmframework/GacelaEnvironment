/*
 * Copyright 2015 Gacela Environment, Inc. All rights reserved.
 * Gacela Environment PROPRIETARY/CONFIDENTIAL. Use is subject to license terms.
 */


package com.gacelaenvironment.graphics.util;

import com.gacelaenvironment.utils.Util;
import java.awt.Component;
import java.util.List;
import javax.swing.JOptionPane;

/**
 *
 * @author Eduardo IT
 * Created on 18-ene-2013, 21:37:36
 */
public abstract class ClassNameDuplicatedChecker<E> {
 

    public void checkDuplicate(List<E> listado,E element ){
        String name = getName(element);
        checkDuplicate(listado, element,name, null);
    }
    
    
    public void checkDuplicate(List<E> listado,E element, String name){
        checkDuplicate(listado, element,name, null);
    }
    
    public void checkDuplicate(List<E> listado,E element,String name, String excludeOldName){
     
        if(isDuplicatedName(listado, name, excludeOldName)){ 
            String newName = changeName(listado, name, excludeOldName);
            setName(element, newName);
        }else{
            setName(element, name);
        }
    }
    public boolean checkDuplicateMsg(List<E> listado,E element,String name, String excludeOldName){
        return checkDuplicateMsg(null, listado, element, name, excludeOldName);
    }
    
    public boolean checkDuplicateMsg(Component c, List<E> listado,E element,String name, String excludeOldName){
        boolean ok = true; 
        if(isDuplicatedName(listado, name, excludeOldName)){ 
            String newName = changeName(listado, name, excludeOldName);
            if(JOptionPane.showConfirmDialog(c, "Ya existe un elemento con el nombre: " + name 
                    + ". Le proponemos este nombre: " + newName 
                    + ". Desea continuar?", "Nombre duplicado", JOptionPane.YES_OPTION) == JOptionPane.YES_OPTION){
                
                setName(element, newName);
            }else{
                ok = false;
            }
        }else{
            setName(element, name);
        }
        
        return ok;
    
    }

    /**
     * Para un listado de elementos busca si existe uno
     * con el nombre pasado como parametro
     * Si existe entonces buscar un nuevo nombre e informar
     * que el nombre real ya exist
     * @param listado
     * @param name
     * @return
     */ 
    
    public boolean isDuplicatedName(List<E> listado, String name, String excludeOldName){
        
        boolean nameFound = false;  
        if(listado!=null){
            for (E obClass : listado) {
                String elementName = getName(obClass);
                
                if(!Util.isEmpty(elementName) && (Util.isEmpty(excludeOldName) || !excludeOldName.equals(elementName))){
                    nameFound = elementName.equals(name);
                    if(nameFound){
                        break;
                    }
                }
            }
       }
       return nameFound;
   }
    
    
    
    
   private String changeName(List<E> listado, String name, String excludeOldName){
 
        //buscar un nuevo nombre
        int i = 0;
        String auxNewName = null;
        boolean newNameFound = false;
        while(!newNameFound){
            auxNewName = name + i;
            if (isDuplicatedName(listado, auxNewName, excludeOldName)){
                i = i + 1;
            }else{ 
                newNameFound = true; 
            }
        }
        return auxNewName;
         
   }
       
   
   

    protected abstract String getName(E obClass);

    protected abstract void setName(E element,String auxNewName);




}
