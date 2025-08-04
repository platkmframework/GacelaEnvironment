/*
 * Copyright 2015 Gacela Environment, Inc. All rights reserved.
 * Gacela Environment PROPRIETARY/CONFIDENTIAL. Use is subject to license terms.
 */


package com.gacelaenvironment.utils;

import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author Eduardo IT
 */
public class CollectionUtil {

    public static Map<Object, Object> transformListToMap(String getMethodKey, List listObjects) {
        Map<Object, Object> map = new HashMap<>();
        for (Object object : listObjects) {
            try {
                map.put(object.getClass().getMethod(getMethodKey).invoke(object), object);
            } catch (NoSuchMethodException | SecurityException | IllegalAccessException | IllegalArgumentException | InvocationTargetException ex) {
                Logger.getLogger("gacelaEnvironmentCaseToolErrors").log(Level.SEVERE, null, ex);
            }
        }
        return map;
    }
}
