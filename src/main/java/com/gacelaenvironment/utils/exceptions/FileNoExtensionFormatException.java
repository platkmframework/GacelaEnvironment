/*
 * Copyright 2015 Gacela Environment, Inc. All rights reserved.
 * Gacela Environment PROPRIETARY/CONFIDENTIAL. Use is subject to license terms.
 */

package com.gacelaenvironment.utils.exceptions;

public class FileNoExtensionFormatException extends Exception {


    public FileNoExtensionFormatException(Exception e) {
            super(e);
    }

	
    public FileNoExtensionFormatException(String e) {
            super(e);
    }
}
