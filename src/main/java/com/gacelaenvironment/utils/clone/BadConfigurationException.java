/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.gacelaenvironment.utils.clone;

/**
 *
 * @author Eduardo IT <eduardo@gacelaenvironment.com>
 */
public class BadConfigurationException extends Exception {

    /**
     * Creates a new instance of <code>BadConfigurationException</code> without detail message.
     */
    public BadConfigurationException() {
    }

    /**
     * Constructs an instance of <code>BadConfigurationException</code> with the specified detail message.
     * @param msg the detail message.
     */
    public BadConfigurationException(String msg) {
        super(msg);
    }
}
