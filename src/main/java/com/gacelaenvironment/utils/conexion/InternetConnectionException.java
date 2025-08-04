/*
 * Copyright 2015 Gacela Environment, Inc. All rights reserved.
 * Gacela Environment PROPRIETARY/CONFIDENTIAL. Use is subject to license terms.
 */


package com.gacelaenvironment.utils.conexion;

/**
 *
 * @author Eduardo IT
 */
public class InternetConnectionException extends Exception {

    /**
     * Creates a new instance of <code>InternetConnectionException</code> without detail message.
     */
    public InternetConnectionException() {
    }

    /**
     * Constructs an instance of <code>InternetConnectionException</code> with the specified detail message.
     * @param msg the detail message.
     */
    public InternetConnectionException(String msg) {
        super(msg);
    }
}
