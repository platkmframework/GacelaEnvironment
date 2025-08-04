/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.gacelaenvironment.graphics.ui.action;

import com.gacelaenvironment.model.ModelPackage;
import com.gacelaenvironment.utils.desktop.EditEventManagerI;
import com.gacelaenvironment.utils.desktop.treenode.GacelaMutableTreeNode;
import java.awt.event.ActionListener;
import java.util.List;
import java.util.ResourceBundle;
import javax.swing.ImageIcon;
import javax.swing.JMenuItem;
import javax.swing.JPopupMenu;
import javax.swing.JSeparator;

/**
 *
 * @author Eduardo IT
 */
public abstract class BasicTreeMenuOptions 
{

    public static final ResourceBundle messageGlobalBundle = ResourceBundle.getBundle("com/gacelaenvironment/core/properties/MenuCreator");
    
    public static String TREE_ICONS_PATH = "/com/gacelaenvironment/desktop/resources/treeicons"; 
    
    protected ImageIcon packageImg = new ImageIcon(this.getClass().getResource(TREE_ICONS_PATH + "/paquete_new.png"));
    
    protected JMenuItem mnCopiar   = new JMenuItem(messageGlobalBundle.getString("mnCopiar"));
    protected JMenuItem mnPegar    = new JMenuItem(messageGlobalBundle.getString("mnPegar"));
    protected JMenuItem mnCortar   = new JMenuItem(messageGlobalBundle.getString("mnCortar"));
    protected JMenuItem mnEliminar = new JMenuItem(messageGlobalBundle.getString("mnBorrar"));
     
    protected String C_ACTION_copiar   = "copiar";
    protected String C_ACTION_pegar    = "pegar";
    protected String C_ACTION_cortar   = "cortar";
    protected String C_ACTION_eliminar = "eliminar";
     
     
    protected JPopupMenu popupMenuRelation  = null;
    JPopupMenu popupMenuPackage   = null;
     
    
    protected ActionListener actionListener;
    
    
    public BasicTreeMenuOptions(ActionListener actionListener) 
    { 
        init(actionListener);
         
    }
    
    public BasicTreeMenuOptions(ActionListener actionListener, List<String> classNameList) 
    { 
        this(actionListener); 
    }    
    
    private void init(ActionListener actionListener) 
    { 
        this.actionListener = actionListener;
        _init();
    } 
    
    protected  void _init()
    {
        mnCopiar.addActionListener(actionListener);
        mnCopiar.setActionCommand(C_ACTION_copiar);
        
        mnPegar.addActionListener(actionListener);
        mnPegar.setActionCommand(C_ACTION_pegar);
        
        mnCortar.addActionListener(actionListener);
        mnCortar.setActionCommand(C_ACTION_cortar);
        
        mnEliminar.addActionListener(actionListener);
        mnEliminar.setActionCommand(C_ACTION_eliminar);      
    
    }
    
    /**
     * 
     * @param gacelaMutableTreeNode
     * @param eventManager
     * @return 
     */
    public JPopupMenu getPopuMenu(GacelaMutableTreeNode gacelaMutableTreeNode,EditEventManagerI eventManager)
    {
        
        JPopupMenu jPopupMenu;
        
        if (ModelPackage.class.getSimpleName().equals(gacelaMutableTreeNode.getModelClassName())) 
        { 
            jPopupMenu = getPopupMenuPackage(actionListener, eventManager);
            
        }else
        { 
            jPopupMenu = _getPopuMenu( gacelaMutableTreeNode,eventManager);
        }
        
        return jPopupMenu;
    }
     
    /**
     *  Default Tree Menu, to:
     * -Open
     * -Update
     * -Copiar
     * -Pegar
     * -Cortar
     * -Eliminar
     * 
     * @param actionCommand
     * @param openActionCommand
     * @param eventManager
     * @return 
     */
    protected JPopupMenu getBasicActionToMenuDiagramElement(String actionCommand,String openActionCommand, EditEventManagerI eventManager){
    
        JPopupMenu jPopupMenu = new JPopupMenu();

        javax.swing.JMenuItem mi = new  javax.swing.JMenuItem("Open");
        mi.addActionListener(actionListener);
        mi.setActionCommand(openActionCommand);
  
        jPopupMenu.add(mi);

        mi = new  javax.swing.JMenuItem(messageGlobalBundle.getString("mnUpdate"));
        mi.addActionListener(actionListener);
        mi.setActionCommand(actionCommand);

        jPopupMenu.add(mi);

        JPopupMenu.Separator jSeparator = new JPopupMenu.Separator();
        jPopupMenu.add(jSeparator);

        jPopupMenu.add(mnCopiar);
        mnPegar.setEnabled(eventManager.isEnabledPaste());
        jPopupMenu.add(mnPegar);
        jPopupMenu.add(mnCortar);
        jPopupMenu.add(mnEliminar);

        jPopupMenu.setOpaque(true);
        jPopupMenu.setLightWeightPopupEnabled(true);


        return jPopupMenu;
    
    }    
    
    public JPopupMenu getPopupMenuRelation(ActionListener actionListener,EditEventManagerI  eventManager){
    
            popupMenuRelation = new JPopupMenu();
            javax.swing.JMenuItem mi = new  javax.swing.JMenuItem(messageGlobalBundle.getString("mnUpdate"));
            mi.addActionListener(actionListener);
            mi.setActionCommand("updateRelation");

            popupMenuRelation.add(mi);

            JSeparator jSeparator = new JPopupMenu.Separator();
            popupMenuRelation.add(jSeparator);

            mnPegar.setEnabled(eventManager.isEnabledPaste());
            popupMenuRelation.add(mnEliminar);


            popupMenuRelation.setOpaque(true);
            popupMenuRelation.setLightWeightPopupEnabled(true);
        
        
        return popupMenuRelation;
    
    }      
    
    
    /**
     * 
     * @param actionListener
     * @param eventManager
     * @return 
     */
    public JPopupMenu getPopupMenuPackage(ActionListener actionListener,EditEventManagerI eventManager){
      
        popupMenuPackage = new JPopupMenu();
        javax.swing.JMenu smNew = new  javax.swing.JMenu(messageGlobalBundle.getString("mnNuevo"));

        JMenuItem mi = new JMenuItem(messageGlobalBundle.getString("mnPackage"));
        mi.addActionListener(actionListener);
        mi.setActionCommand("newPackage");
        mi.setIcon(packageImg);
        smNew.add(mi);
 
        popupMenuPackage.add(smNew);

        //update diagram
        mi = new JMenuItem(messageGlobalBundle.getString("mnUpdate"));
        mi.addActionListener(actionListener);
        mi.setActionCommand("updatePackage");
        popupMenuPackage.add(mi);

        JSeparator jSeparator = new JPopupMenu.Separator();
        popupMenuPackage.add(jSeparator);

        popupMenuPackage.add(mnCopiar);
        mnPegar.setEnabled(eventManager.isEnabledPaste());
        popupMenuPackage.add(mnPegar);
        popupMenuPackage.add(mnCortar);
        popupMenuPackage.add(mnEliminar);

        popupMenuPackage.setOpaque(true);
        popupMenuPackage.setLightWeightPopupEnabled(true);            

        _addCustomMenuItems(popupMenuPackage, actionListener, eventManager );            
         
       return popupMenuPackage;
         
}
    
    protected JPopupMenu _getPopupMenuCustom(ActionListener actionListener,
            EditEventManagerI  eventManager,String commandName, JPopupMenu popupMenu){


        popupMenu = new JPopupMenu();
        javax.swing.JMenuItem mi = new  javax.swing.JMenuItem(messageGlobalBundle.getString("mnUpdate"));
        mi.addActionListener(actionListener);
        mi.setActionCommand(commandName);

        popupMenu.add(mi);

        JSeparator jSeparator = new JPopupMenu.Separator();
        popupMenu.add(jSeparator);

        popupMenu.add(mnCopiar);
        mnPegar.setEnabled(eventManager.isEnabledPaste());
        popupMenu.add(mnPegar);
        popupMenu.add(mnCortar);
        popupMenu.add(mnEliminar);

        popupMenu.setOpaque(true);
        popupMenu.setLightWeightPopupEnabled(true);
        
        
        return popupMenu;
    
    }      
    
    
    /**
     * 
     * @param gacelaMutableTreeNode
     * @param eventManager
     * @return 
     */
    protected abstract JPopupMenu _getPopuMenu(GacelaMutableTreeNode gacelaMutableTreeNode, EditEventManagerI eventManager);

    /**
     * 
     * @param popupMenuPackage
     * @param actionListener
     * @param eventManager 
     */
    protected abstract void _addCustomMenuItems(JPopupMenu popupMenuPackage, ActionListener actionListener, EditEventManagerI eventManager);

 



}