/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.gacelaenvironment.utils.desktop;
    
import com.gacelaenvironment.utils.desktop.treenode.BaseMutableTreeNode;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import javax.swing.JPopupMenu;

/**
 *
 * @author Eduardo IT
 */
public interface TreeContextMenuI {
    
    public JPopupMenu getPopupMenu(ActionListener actionListener, BaseMutableTreeNode gacelaMutableTreeNode, 
                            EditEventManagerI eventManager,MouseEvent e);
    
    
}
