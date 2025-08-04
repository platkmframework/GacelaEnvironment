/*
 * Copyright 2015 Gacela Environment, Inc. All rights reserved.
 * Gacela Environment PROPRIETARY/CONFIDENTIAL. Use is subject to license terms.
 */

package com.gacelaenvironment.utils.exceptions;

public class ProjectNotFoundException extends Exception {


    public ProjectNotFoundException(Exception e) {
            super(e);
    }

    public ProjectNotFoundException(String e) {
            super(e);
    }
	
	
}
