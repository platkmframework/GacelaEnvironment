/*
 * Copyright 2015 Gacela Environment, Inc. All rights reserved.
 * Gacela Environment PROPRIETARY/CONFIDENTIAL. Use is subject to license terms.
 */


package com.gacelaenvironment.utils.exceptions;

/**
 *
 * @author Eduardo IT
 */
public class JarNotFoundException extends Exception {

    /**
     * Creates a new instance of <code>JarNotFoundException</code> without detail message.
     */
    public JarNotFoundException() {
    }

    /**
     * Constructs an instance of <code>JarNotFoundException</code> with the specified detail message.
     * @param msg the detail message.
     */
    public JarNotFoundException(String msg) {
        super(msg);
    }
}
