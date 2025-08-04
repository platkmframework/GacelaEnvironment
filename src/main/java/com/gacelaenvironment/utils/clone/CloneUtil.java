/*
 * Copyright 2015 Gacela Environment, Inc. All rights reserved.
 * Gacela Environment PROPRIETARY/CONFIDENTIAL. Use is subject to license terms.
 */


package com.gacelaenvironment.utils.clone;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.dozer.DozerBeanMapper;
import org.dozer.Mapper;

/**
 *
 * @author Eduardo IT
 */
public class CloneUtil {

    public static Mapper mapper;

    static {
 
        mapper = new DozerBeanMapper();
    }

    public static Object clone(Object source, boolean cloneListsWithoutSet) {
        //mapper = new DozerBeanMapper();
        if (source != null) {
            Object object = mapper.map(source, source.getClass());

            Method[] methods = source.getClass().getMethods();
            String setMethodName;
            for (Method method : methods) {

                if (method.getName().startsWith("get") && method.getReturnType().isAssignableFrom(List.class)) {
                    if (cloneListsWithoutSet) {
                        List listObjects = null;
                        List listSources = null;
                        try {
                            listObjects = (List) method.invoke(object);
                            listSources = (List) method.invoke(source);
                        } catch (Exception ex) {
                            Logger.getLogger("gacelaEnvironmentCaseToolErrors").log(Level.SEVERE, null, ex);
                        }
                        if (listObjects != null && listSources != null && listObjects.size() != listSources.size()) {
                            try {

                                for (Object objectSourceFromList : listSources) {
                                    if (objectSourceFromList.getClass().getPackage().getName().equals("java.lang")) {
                                        listObjects.add(objectSourceFromList);
                                    } else {
                                        listObjects.add(clone(objectSourceFromList));
                                    }
                                }
                            } catch (Exception ex) {
                                Logger.getLogger("gacelaEnvironmentCaseToolErrors").log(Level.SEVERE, null, ex);
                            }
                        }
                    }
                }
                if (method.getName().startsWith("is") && method.getReturnType().isAssignableFrom(Boolean.class)) {
                    setMethodName = "set" + method.getName().substring(2, method.getName().length());
                    try {
                        object.getClass().getMethod(setMethodName, Boolean.class).invoke(object, method.invoke(source));
                    } catch (Exception ex) {
                        Logger.getLogger("gacelaEnvironmentCaseToolErrors").log(Level.SEVERE, null, ex);
                    }
                }
            }
            return object;

        }
        return null;
    }

    public static Object clone(Object source) {
        return clone(source, true);
    }

    public static List cloneList(Collection collectionSource, boolean cloneCollectionWithoutSet) {
        List listDestiny = new ArrayList();
        if (collectionSource != null) {
            for (Object object : collectionSource) {
                listDestiny.add(clone(object, cloneCollectionWithoutSet));
            }
        }
        return listDestiny;
    }
 
    
    public static List cloneList(Collection listSource) {
        return cloneList(listSource, true);
 
    }
    
    public static Object mapTo(Object o, Class type){
        return mapper.map(o, type);
    }
    
    
}   
