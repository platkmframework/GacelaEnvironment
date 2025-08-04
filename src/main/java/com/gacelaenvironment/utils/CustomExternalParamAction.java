/*
 * Copyright 2015 Gacela Environment, Inc. All rights reserved.
 * Gacela Environment PROPRIETARY/CONFIDENTIAL. Use is subject to license terms.
 */


package com.gacelaenvironment.utils;

/**
 *
 * @author Eduardo IT
 * @param <E>
 * @param <O>
 */
public interface CustomExternalParamAction<E, O> {

    void execute(E object, O object1);

}
