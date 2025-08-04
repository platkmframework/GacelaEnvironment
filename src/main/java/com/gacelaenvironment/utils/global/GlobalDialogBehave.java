/*
 * Copyright 2015 Gacela Environment, Inc. All rights reserved.
 * Gacela Environment PROPRIETARY/CONFIDENTIAL. Use is subject to license terms.
 */


package com.gacelaenvironment.utils.global;

import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import javax.swing.AbstractAction;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JDialog;
import javax.swing.KeyStroke;

/**
 *
 * @author Eduardo IT
 */
public class GlobalDialogBehave {
     
    
    public static void setEscapeAndDefaultButtonAction(final JDialog jdialog, JButton closeButton  ){
        
        setEscapeAndDefaultButtonAction(jdialog,false);
        
        jdialog.getRootPane().setDefaultButton(closeButton);
        
    }
    
    public static void setEscapeAndDefaultButtonAction(final JDialog jdialog  ){
        
        setEscapeAndDefaultButtonAction(jdialog,true);
         
        
    }    
    
    
    
    /**
     * 
     * @param jdialog
     * @param abractionActionClose 
     */
    public static void setEscapeAndDefaultButtonAction(final JDialog jdialog, boolean includeColse ){
    
        jdialog.getRootPane().getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(
        KeyStroke.getKeyStroke(KeyEvent.VK_ESCAPE , 0), "close");
        
        jdialog.getRootPane().getActionMap().put("close", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                jdialog.setVisible(false);
            }
        });               
        
        if(includeColse){
            jdialog.getRootPane().getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(
            KeyStroke.getKeyStroke(KeyEvent.VK_ENTER, 0), "close");
        

        }
        
    }
    
}
