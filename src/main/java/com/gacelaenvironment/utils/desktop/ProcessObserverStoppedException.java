/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.gacelaenvironment.utils.desktop;

/**
 *
 * @author Eduado IT
 */
public class ProcessObserverStoppedException extends Exception {

    /**
     * Creates a new instance of <code>ProcessObserverStoppedException</code>
     * without detail message.
     */
    public ProcessObserverStoppedException() {
    }

    /**
     * Constructs an instance of <code>ProcessObserverStoppedException</code>
     * with the specified detail message.
     *
     * @param msg the detail message.
     */
    public ProcessObserverStoppedException(String msg) {
        super(msg);
    }
}
