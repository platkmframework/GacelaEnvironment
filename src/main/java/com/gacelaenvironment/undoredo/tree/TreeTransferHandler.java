/*
 * Copyright 2015 Gacela Environment, Inc. All rights reserved.
 * Gacela Environment PROPRIETARY/CONFIDENTIAL. Use is subject to license terms.
 */


package com.gacelaenvironment.undoredo.tree;
  
import com.gacelaenvironment.utils.desktop.treenode.GacelaMutableTreeNode;
import java.awt.datatransfer.DataFlavor;
import java.awt.datatransfer.Transferable;
import java.awt.datatransfer.UnsupportedFlavorException; 
import java.io.IOException;
import java.util.ArrayList; 
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JComponent;
import javax.swing.JTree;
import javax.swing.TransferHandler; 
import javax.swing.tree.TreePath; 

/**
 * Clase para la operacion de drag drop en el arbol
 * @author Eduardo IT
 */
public class TreeTransferHandler extends TransferHandler {
    DataFlavor nodesFlavor;
    DataFlavor[] flavors = new DataFlavor[1];
    List<GacelaMutableTreeNode> nodesToRemove; 
    int tipo = 0;
    
    private TreeEventManagerHandler treeEventManagerHandler; 
    
      
    public TreeTransferHandler(TreeEventManagerHandler ptreeEventManagerHandler ) {
        try {
            String mimeType = DataFlavor.javaJVMLocalObjectMimeType +
                              ";class=\"" +
                 GacelaMutableTreeNode[].class.getName() +
                              "\"";
            nodesFlavor = new DataFlavor(mimeType);
            flavors[0] = nodesFlavor;
        } catch(ClassNotFoundException e) {
            System.out.println("ClassNotFound: " + e.getMessage());
        }
        this.treeEventManagerHandler = ptreeEventManagerHandler;
    }

    
    @Override
    public boolean canImport(TransferHandler.TransferSupport support) {
        if(!support.isDrop()) {
            return false;
        }
        
        support.setShowDropLocation(true);
        if(!support.isDataFlavorSupported(nodesFlavor)) {
            return false;
        }
        
        // Do not allow a drop on the drag source selections.
        JTree.DropLocation dl = (JTree.DropLocation)support.getDropLocation();
        TreePath dest = dl.getPath();
        GacelaMutableTreeNode parent = (GacelaMutableTreeNode)dest.getLastPathComponent();   
        JTree tree =  (JTree)support.getComponent();
//        int dropRow = tree.getRowForPath(dl.getPath());
//        int[] selRows = tree.getSelectionRows();
        
        List<GacelaMutableTreeNode> nodes = null;
        
        boolean puede = false;
        try {
            nodes = (List) support.getTransferable().getTransferData(nodesFlavor);
        
            puede = treeEventManagerHandler.canStar_DragDrop(parent, nodes );
            
            
        } catch (UnsupportedFlavorException ex) {
            Logger.getLogger(TreeTransferHandler.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(TreeTransferHandler.class.getName()).log(Level.SEVERE, null, ex);
        }
         
        
        return puede;
       
       
        //DEPRECATE - Do not allow a non-leaf node to be copied to a level
        // which is less than its source level.
       /** TreePath dest = dl.getPath();
        GacelaMutableTreeNode target =
            (GacelaMutableTreeNode)dest.getLastPathComponent();
        TreePath path = tree.getPathForRow(selRows[0]);
        GacelaMutableTreeNode firstNode =
            (GacelaMutableTreeNode)path.getLastPathComponent();
        if(firstNode.getChildCount() > 0 &&
               target.getLevel() < firstNode.getLevel()) {
            return false;
        }
        return true;
        */
        
    }

    /**
        Para todos los nodos selecccionados
     *  1-Si al menos uno es paquete
          - se envian solamente los paquetes y clases.
          - se recibe en un paquete.

        2-Si NO hay paquetes y al menos hay una clase
           -se envian solamente las clases
           -se recibe en una clase.

        3-Si solo son atributos y/o metodos
          - se mueven atributos y metodos.
          - se recibe en una clase
     * 
     * Si no devuelve false
     * @param tree
     * @return 
      
    private List<Integer> haveCompleteNode(JTree tree) {
        
       
        
       /** int[] selRows = tree.getSelectionRows();
        TreePath path = tree.getPathForRow(selRows[0]);
        GacelaMutableTreeNode first =
            (GacelaMutableTreeNode)path.getLastPathComponent();
        int childCount = first.getChildCount();
        // first has children and no children are selected.
        if(childCount > 0 && selRows.length == 1)
            return false;
        // first may have children.
        for(int i = 1; i < selRows.length; i++) {
            path = tree.getPathForRow(selRows[i]);
            GacelaMutableTreeNode next =
                (GacelaMutableTreeNode)path.getLastPathComponent();
            if(first.isNodeChild(next)) {
                // Found a child of first.
                if(childCount > selRows.length-1) {
                    // Not all children of first are selected.
                    return false;
                }
            }
        }
        return true;*/
    //}
    
    

 @Override
    protected Transferable createTransferable(JComponent c) {
        
        JTree tree = (JTree)c;
        NodesTransferable nodesTransferable;
        List<GacelaMutableTreeNode> listado = new ArrayList<>();
        
        if(tree!=null && tree.getSelectionRows()!=null){
            for(int i = 0; i < tree.getSelectionRows().length; i++) {
                TreePath path = tree.getPathForRow(tree.getSelectionRows()[i]);
                GacelaMutableTreeNode next = (GacelaMutableTreeNode)path.getLastPathComponent();
                if(next!=null){
                    listado.add(next);
                }
            }
        }
        
        nodesTransferable = new NodesTransferable(listado);
          
//        nodesToRemove = new ArrayList<GacelaMutableTreeNode>(); 
//        nodesToRemove.addAll(listado);
              
        return nodesTransferable;
      
        
 
    }

    /** Defensive copy used in createTransferable. */
    //private GacelaMutableTreeNode copy(TreeNode node) {
    //    return new GacelaMutableTreeNode(node);
    //}

    @Override
    protected void exportDone(JComponent source, Transferable data, int action) {
        if((action) == NONE) {
            JTree tree = (JTree)source;
            //si no hubo accion averiguar si fue por error de java o
            //porque la validacion dice que no
            
            
        }
//            DefaultTreeModel model = (DefaultTreeModel)tree.getModel();
//            try {
//                // Remove nodes saved in nodesToRemove in createTransferable. 
//                //GacelaMutableTreeNode[] nodes = (GacelaMutableTreeNode[])data.getTransferData(nodesFlavor);
//                if(nodesToRemove!=null){
//                    for(int i = 0; i < nodesToRemove.size(); i++) {
//                        model.removeNodeFromParent(nodesToRemove.get(i));
//                    }
//                    nodesToRemove.clear();
//                }
//            
//            //} catch (UnsupportedFlavorException ex) {
//            //    Logger.getLogger(TreeTransferHandler.class.getName()).log(Level.SEVERE, null, ex);
//            //} catch (IOException ex) {
//            //    Logger.getLogger(TreeTransferHandler.class.getName()).log(Level.SEVERE, null, ex);
//           // }
//                
//           } catch ( Exception ex) {
//                Logger.getLogger(TreeTransferHandler.class.getName()).log(Level.SEVERE, null, ex);
//            }     

         
    }

    @Override
    public int getSourceActions(JComponent c) {
        return COPY_OR_MOVE;
    }

    @Override
    public boolean importData(TransferHandler.TransferSupport support) {
        
        if(!canImport(support)) {
            return false;
        }
        
        try {
            
            // Extract transfer data. 
            Transferable t = support.getTransferable();
            List<GacelaMutableTreeNode> nodes = (List)t.getTransferData(nodesFlavor);
            
            // Get drop location info.
            JTree.DropLocation dl =  (JTree.DropLocation)support.getDropLocation();
            // int childIndex = dl.getChildIndex();
            TreePath dest = dl.getPath();
            GacelaMutableTreeNode target = (GacelaMutableTreeNode)dest.getLastPathComponent();
             
            treeEventManagerHandler.finish_drag_drop(target, nodes);
            // Configure for drop mode.
//            int index = childIndex;    // DropMode.INSERT
//            if(childIndex == -1) {     // DropMode.ON
//                index = parent.getChildCount();
//            }
            
            
          return true;
           // return basicTreeEvenManager.importDataDragDropCute((JTree)support.getComponent(), parent, nodes, tipo, index);
            
       } catch(UnsupportedFlavorException ufe) {
            System.out.println("UnsupportedFlavor: " + ufe.getMessage());
       } catch(java.io.IOException ioe) {
            System.out.println("I/O error: " + ioe.getMessage());
       }          
        return false;
    }

    @Override
    public String toString() {
        return getClass().getName();
    }
 
    public class NodesTransferable implements Transferable {
        List<GacelaMutableTreeNode>nodes;

        public NodesTransferable(List<GacelaMutableTreeNode> nodes) {
            this.nodes = nodes;
         }

        @Override
        public Object getTransferData(DataFlavor flavor)
                                 throws UnsupportedFlavorException {
            if(!isDataFlavorSupported(flavor))
                throw new UnsupportedFlavorException(flavor);
            return nodes;
        }

        @Override
        public DataFlavor[] getTransferDataFlavors() {
            return flavors;
        }

        @Override
        public boolean isDataFlavorSupported(DataFlavor flavor) {
            return nodesFlavor.equals(flavor);
        }
    }
}
