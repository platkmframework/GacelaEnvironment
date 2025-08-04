/*
 * Copyright 2015 Gacela Environment, Inc. All rights reserved.
 * Gacela Environment PROPRIETARY/CONFIDENTIAL. Use is subject to license terms.
 */

package com.gacelaenvironment.utils.exceptions;

public class FileNoGacelaModelFormatException extends Exception {


    public FileNoGacelaModelFormatException(Exception e) {
            super(e);
    }

    public FileNoGacelaModelFormatException(String e) {
            super(e);
    }
	
}
