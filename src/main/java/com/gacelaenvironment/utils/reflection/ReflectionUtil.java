/*
 * Copyright 2015 Gacela Environment, Inc. All rights reserved.
 * Gacela Environment PROPRIETARY/CONFIDENTIAL. Use is subject to license terms.
 */

package com.gacelaenvironment.utils.reflection;

import com.gacelaenvironment.utils.Util;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.logging.Level;
import java.util.logging.Logger;

public class ReflectionUtil {

    /**
     * This method allow to create an intance of object whoose class was
     * specific in the className atribute
     * @param className
     * @return 
     */
    public static Object createInstance(String className)  {
       Object instance = null;
        try {
            Constructor<?> constructor = Class.forName(className).getConstructor();
            instance = constructor.newInstance();
            
        } catch (ClassNotFoundException | IllegalAccessException | IllegalArgumentException | InstantiationException | NoSuchMethodException | SecurityException | InvocationTargetException ex) {
            Logger.getLogger("gacelaEnvironmentCaseToolErrors").log(Level.SEVERE, null, ex);
        } 
        return instance;
    }
    
    public static Object createInstance(String className, Class[] parameterTypes, Object[] initargs)
                                                        throws SecurityException, NoSuchMethodException,
                                                        ClassNotFoundException, IllegalArgumentException,
                                                        InstantiationException, IllegalAccessException,
                                                        InvocationTargetException {
   
        return createInstance(Class.forName(className), parameterTypes, initargs);
    }    

    public static Object createInstance(Class<?> clazz, Class[] parameterTypes, Object[] initargs)
                                                        throws SecurityException, NoSuchMethodException,
                                                        ClassNotFoundException, IllegalArgumentException,
                                                        InstantiationException, IllegalAccessException,
                                                        InvocationTargetException {
        Constructor<?> constructor = clazz.getConstructor(parameterTypes);
        Object instance = constructor.newInstance(initargs);
        return instance;
    }
    
    public static Object createInstance(Class classType){
        Object object = null;
        try {
            object=  classType.newInstance();
        } catch (InstantiationException | IllegalAccessException ex) {
            Logger.getLogger("gacelaEnvironmentCaseToolErrors").log(Level.SEVERE, null, ex);
        }
        return object;
    }
 
    
    /**
     * 
     * @param object
     * @param method
     * @return 
     */
    public static Object invoqueMethdod(Object object, String method) { 
        return invoqueMethdod(object, method, null);
    }
    
    /**
     * 
     * @param object
     * @param methodName
     * @param args
     * @return 
     */
    public static Object invoqueMethdod(Object object, String methodName, Object[] args) {
        try {
            //buscando el metodo\
            Method method = null;
            for (Method method1 : object.getClass().getMethods()) {
                if (method1.getName().equals(methodName)) {
                    method = method1;
                    break;
                }
            } 
            if(method!=null){
                if(args!=null){
                    return method.invoke(object, args); 
                }else{
                     return method.invoke(object);
                }
            }
        } catch (SecurityException | IllegalAccessException | IllegalArgumentException | InvocationTargetException ex) {
            //Logger.getLogger("gacelaEnvironmentCaseToolErrors").log(Level.SEVERE, null, ex);
        }
        return null;
    }
    
    
    /**
     * 
     * @param object objeto a ejecutar a ejecutar el metodo
     * @param methodName metodo
     * @param value  valor como parametro al metodo
     */
    public static void setValue(Object object, String methodName, Object value) { 
        try {
            
            //buscar el metodo
            Method methodExec = null;
            for (Method method : object.getClass().getMethods()) {
                if(method.getName().equals(methodName)){
                    methodExec = method;
                    break;
                }
            }
            if(methodExec!=null){
                methodExec.invoke(object,value);
            }
        } catch ( SecurityException | IllegalAccessException | IllegalArgumentException | InvocationTargetException ex) {
            Logger.getLogger("gacelaEnvironmentCaseToolErrors").log(Level.SEVERE, null, ex);
        }   
   }     
    
    /**
     * 
     * @param object
     * @param methodName
     * @return 
     */
    public static boolean exsitsMethod(Object object, String methodName ) { 
        
        boolean exists = false;
        try {
            
            //buscar el metodo 
            for (Method method : object.getClass().getMethods()) {
                if(method.getName().equals(methodName)){
                    exists = true;
                    break;
                }
            } 
        } catch ( SecurityException ex) {
            Logger.getLogger("gacelaEnvironmentCaseToolErrors").log(Level.SEVERE, null, ex);
        }  
        
        return exists;
   }     
     
    
    public static Object   getAttributeValue(Object object, String attributeName ) { 
        Object returnValue = null;
        try {
            
            //buscar el metodo
            Field fieldFound = null;
            for (Field field : object.getClass().getDeclaredFields()) {
                if(field.getName().equals(attributeName)){
                    fieldFound = field;
                    break;
                }
            }
            if(fieldFound!=null){
                if(fieldFound.getType().isAssignableFrom(Boolean.TYPE)){
                    returnValue = invoqueMethdod(object, "is" + Util.firstUpperCase(attributeName));
                }else{
                    returnValue = invoqueMethdod(object, "get" + Util.firstUpperCase(attributeName));
                }
            }
        } catch ( SecurityException ex) {
            Logger.getLogger("gacelaEnvironmentCaseToolErrors").log(Level.SEVERE, null, ex);
        }   
        
        return returnValue;
   }

    /**
     * 
     * @param object
     * @param attributeName
     * @param value 
     */
    public static void setAttributeValue(Object object, String attributeName, Object value) {
        try {
            
            //buscar el metodo
            Field fieldFound = null;
            for (Field field : object.getClass().getDeclaredFields()) {
                if(field.getName().equals(attributeName)){
                    fieldFound = field;
                    break;
                }
            }
            if(fieldFound!=null){

                setValue(object, "set" + Util.firstUpperCase(attributeName), 
                        getRealValueFromField(object, fieldFound, value));
                
            }
        } catch ( SecurityException ex) {
            Logger.getLogger("gacelaEnvironmentCaseToolErrors").log(Level.SEVERE, null, ex);
        } 
    }
    
    public static Object getRealValueFromField(Object object, Field field, Object value){
    
        Object returnValue = value;
        if(field != null){
            if(field.getType().isPrimitive() && value==null){
                if(field.getType().isAssignableFrom(Boolean.TYPE)){
                    returnValue = Boolean.FALSE;
                }else if(field.getType().isAssignableFrom(Byte.TYPE) ||
                        field.getType().isAssignableFrom(Character.TYPE) ||
                        field.getType().isAssignableFrom(Short.TYPE) ||
                        field.getType().isAssignableFrom(Integer.TYPE) ||
                        field.getType().isAssignableFrom(Long.TYPE) ||
                        field.getType().isAssignableFrom(Float.TYPE) ||
                        field.getType().isAssignableFrom(Double.TYPE) 
                        
                        ){
                    returnValue = 0;
                }
                
            }//byte, char, short, int, long, float, and double.
        }
        
    
        return returnValue;
    }
    
}
