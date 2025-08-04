/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.gacelaenvironment.utils;

import com.gacelaenvironment.utils.desktop.ProcessObserverStoppedException;

/**
 *
 * @author Eduardo IT
 */
public abstract class  ProcessThread extends Thread {

    ProcessObserver processObserver = null;
    
    public ProcessThread(ProcessObserver pprocessObserver) {
        this.processObserver = pprocessObserver;
    }

    
    public abstract void customRun()throws ProcessObserverStoppedException;
    
    @Override
    public void run() {

        try {

            customRun(); 
//            if(processObserver!=null){
//                processObserver.setProcessCanceled(false);
//                processObserver.setInformation( "Process already done");
//                processObserver.setVisible(false);
//            }
            
        } catch (ProcessObserverStoppedException ex) {
            if(processObserver!=null){
                processObserver.setProcessCanceled(true);
                processObserver.setVisible(false);
            }
        }
  

    }



    } 
