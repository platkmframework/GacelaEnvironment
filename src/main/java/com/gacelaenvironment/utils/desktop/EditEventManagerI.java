/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.gacelaenvironment.utils.desktop;

import java.util.List;

/**
 *
 * @author Eduardo IT <eduardo@gacelaenvironment.com>
 */
public interface EditEventManagerI {
    
    
    public void setDiagramSelected();
    public void setTreeSelected(String treeId);
    public boolean isDiagramContainerSelected();
    public boolean isTreeSelected();
    public boolean isEnabledPaste();
    public boolean setCopy();
    public void releaseCute();
    public boolean processPaste();
    public void processNewModelObjectPaste();
    public List<String> delete();
    public boolean cortar();
    public boolean isCortarPegarHabilitado();
    public void setCortarPegarHabilitado(boolean cortarPegarHabilitado);
    public boolean isAnyDiagramElementSelected();
    public void reset();
    public boolean isEnabledCut();
    public boolean isEnabledCopy();
    public boolean isEnabledRemove();
    public boolean isEnabledRemoveFromDiagram();
    public boolean isEnableDiagramPaste() ;
    public void deleteInDiagramFromModel();
     
    
    
    
    
    
    
    
    
    
}
