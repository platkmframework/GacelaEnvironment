/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.gacelaenvironment.graphics.ui.action;

import com.gacelaenvironment.undoredo.tree.EditEventManager;
import com.gacelaenvironment.utils.file.RecentFileManager;
import com.gacelaenvironment.utils.reflection.ReflectionUtil;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 *
 * @author Eduardo IT
 */
public abstract class BasicTreeActionListener implements ActionListener {

    
    protected BasicDiagramHelper basicDiagramHelper;
    
    public BasicTreeActionListener(BasicDiagramHelper basicDiagramHelper) {
        this.basicDiagramHelper = basicDiagramHelper;
    }

    
    
    @Override
    public void actionPerformed(ActionEvent e) 
    {
        
        if (e.getActionCommand().equals("newPackage")) {

            createPackage();
 
        } else if (e.getActionCommand().equals("updatePackage")) {

            updatePackage();
                
        }else if (e.getActionCommand().startsWith("commonAction_")){

            String methodName = e.getActionCommand().substring("commonAction_".length());

            ReflectionUtil.invoqueMethdod(this, methodName);

        }else if (e.getActionCommand().equals("copiar")) {

            EditEventManager.instance().setCopy();

        } else if (e.getActionCommand().equals("pegar")) {

            EditEventManager.instance().processPaste();

        } else if (e.getActionCommand().equals("cortar")) {

            EditEventManager.instance().cortar();

        } else if (e.getActionCommand().equals("eliminar")) {

           processRemove();

        } else if (e.getActionCommand().contains("RECENTFILES-")) {

            int indexRect = e.getActionCommand().indexOf("-");
            String strIndex = e.getActionCommand().substring(indexRect + 1);
            String fileNameRecent = RecentFileManager.instance().gacela().getFileNameAt(Integer.parseInt(strIndex));
            
            openProject(strIndex, fileNameRecent); 
            
        }else{
            
            _actionPerformed(e);
        
        }
        
    }
    
    private void processRemove() {
        basicDiagramHelper.processRemove();
    }
    
    public void createPackage() {
        basicDiagramHelper.createPackage(); 
    }  
    
    private void updatePackage() {
        basicDiagramHelper.updatePackage();
    }  
    
    private void openProject(String strIndex, String fileNameRecent) {
        basicDiagramHelper.openProject(strIndex,fileNameRecent);
    }
    

    /**
     * 
     * @param e 
     */
    protected abstract void _actionPerformed(ActionEvent e);







 

}
