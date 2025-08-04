/*
 * Copyright 2015 Gacela Environment, Inc. All rights reserved.
 * Gacela Environment PROPRIETARY/CONFIDENTIAL. Use is subject to license terms.
 */


package com.gacelaenvironment.utils.desktop.tree.file;

import java.awt.Component;
import javax.swing.JTree;
import javax.swing.tree.DefaultTreeCellRenderer;
import org.apache.commons.lang3.StringUtils;

/**
 *
 * @author Eduardo IT
 */
public class FileTreeRender extends DefaultTreeCellRenderer{
    
    
    @Override
    public Component getTreeCellRendererComponent( JTree arbol,
                    Object valor,boolean seleccionado,boolean expandido,
                        boolean rama,int fila,boolean conFoco ) {

        super.getTreeCellRendererComponent(arbol,valor,seleccionado,expandido, rama,fila,conFoco);

         FileTreeNode fileCompareTreeNode = (FileTreeNode)valor;
         setText(fileCompareTreeNode.getFileName());
         
         if(fileCompareTreeNode.isFileNode() && StringUtils.isNotEmpty(fileCompareTreeNode.getStatus())){
             
             //TODO poner tipo de letra diferente o imagen
             if(FileTreeNode.C_DIFFERENT.equals(fileCompareTreeNode.getStatus())){
             
             }else if(FileTreeNode.C_EQUAL.equals(fileCompareTreeNode.getStatus())){
             
             }else if(FileTreeNode.C_NEW.equals(fileCompareTreeNode.getStatus())){
             
             }
             
         }
         
         
         return( this);
    
    }
        
         
}
