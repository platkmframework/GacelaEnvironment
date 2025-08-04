/*
 * Copyright 2015 Gacela Environment, Inc. All rights reserved.
 * Gacela Environment PROPRIETARY/CONFIDENTIAL. Use is subject to license terms.
 */


package com.gacelaenvironment.utils;

/**
 *
 * @author Eduardo IT
 * @param <E>
 * @param <F>
 */
public abstract class CustomReturnAction<E,F> {
    
    
    public abstract F execute(E element);
    
}
