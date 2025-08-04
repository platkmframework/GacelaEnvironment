/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.gacelaenvironment.utils.exceptions;

/**
 *
 * @author Eduardo IT <eduardo@gacelaenvironment.com>
 */
public class LimitedEditionException extends Exception {

    /**
     * Creates a new instance of <code>LimitedEditionException</code> without detail message.
     */
    public LimitedEditionException() {
    }

    /**
     * Constructs an instance of <code>LimitedEditionException</code> with the specified detail message.
     * @param msg the detail message.
     */
    public LimitedEditionException(String msg) {
        super(msg);
    }
}
