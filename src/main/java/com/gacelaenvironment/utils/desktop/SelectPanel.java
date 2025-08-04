/*
 * Copyright 2015 Gacela Environment, Inc. All rights reserved.
 * Gacela Environment PROPRIETARY/CONFIDENTIAL. Use is subject to license terms.
 */

package com.gacelaenvironment.utils.desktop;

import com.gacelaenvironment.utils.reflection.ReflectionUtil;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JDialog;
import javax.swing.JOptionPane;

/**
 *
 * @author zilber
 */
public abstract class SelectPanel extends javax.swing.JPanel {

    Class CLASS_LIST_ELEMENT;
    Class CLASS_LIST_ELEMENT_SELECTED;
    protected Object containerObject;
    private Object parentComponent;
    private Class dialogClass;
    Object[] initargs;
    Class[] parameterTypes;
    boolean enableEdit;
//
//    public SelectPanel(List<?> pListAllElements, List<?> pListElementsSelected, Object pContainerObject, Object pParentComponent, Class pDialogClass, boolean pEnableEdit) {
//        initComponents();
//        this.CLASS_LIST_ELEMENT = ReflectionUtil.getGenericType(this.getClass(), 0);
//        this.CLASS_LIST_ELEMENT_SELECTED = ReflectionUtil.getGenericType(this.getClass(), 1);
//        this.containerObject = pContainerObject;
//        this.parentComponent = pParentComponent;
//        this.dialogClass = pDialogClass;
//        this.enableEdit = pEnableEdit;
//        this.parameterTypes = new Class[]{java.awt.Frame.class, boolean.class, Object.class, SelectPanel.class};
//        this.initargs = new Object[]{null, true, null, this};
//        init(pListAllElements, pListElementsSelected);
//    }
    
    public SelectPanel(List<?> pListAllElements, List<?> pListElementsSelected, Object pContainerObject, Object pParentComponent, 
                        Class pDialogClass, boolean pEnableEdit, Class classListElement, Class classElementSelected) {
        initComponents();
        this.CLASS_LIST_ELEMENT = classListElement;
        this.CLASS_LIST_ELEMENT_SELECTED = classElementSelected;
        this.containerObject = pContainerObject;
        this.parentComponent = pParentComponent;
        this.dialogClass = pDialogClass;
        this.enableEdit = pEnableEdit;
        this.parameterTypes = new Class[]{java.awt.Frame.class, boolean.class, Object.class, SelectPanel.class};
        this.initargs = new Object[]{null, true, null, this};
        init(pListAllElements, pListElementsSelected);
    }    

    
//    public SelectPanel(List<?> pListAllElements, List<?> pListElementsSelected) {
//        this(pListAllElements, pListElementsSelected, null, null, null, false);
//    }
    
    public SelectPanel(List<?> pListAllElements, List<?> pListElementsSelected, Class classListElement, Class classElementSelected) {
        this(pListAllElements, pListElementsSelected, null, null, null, false,classListElement,classElementSelected);
    }    

    public abstract String getId(Object element);

    public abstract String getCellRendererValue(Object element);

    private void init(List<?> plistAllElements, List<?> plistElementSelecteds) {
        initComponents();
        //Adicionando los elementos que no estan seleccionados
        boolean exist;
        for (Object element : plistAllElements) {
            exist = false;
            for (Object selectedElement : plistElementSelecteds) {
                if (getId(element) == null ? getId(selectedElement) == null : getId(element).equals(getId(selectedElement))) {
                    exist = true;
                    break;
                }
            }
            if (!exist) {
                ((javax.swing.DefaultListModel) listElements.getModel()).addElement(element);
            }

        }
        //Adicionando los elemntos que ya estan seleccionados
        for (Object selectedElement : plistElementSelecteds) {
            ((javax.swing.DefaultListModel) listElementsSelected.getModel()).addElement(selectedElement);
        }
        listElements.setCellRenderer(new MyCellRenderer() {

            @Override
            public String getValue(Object value) {
                try {
                    return getCellRendererValue(value);
                } catch (Exception ex) {
                    Logger.getLogger("gacelaEnvironmentCaseToolErrors").log(Level.SEVERE, null, ex);
                }
                return null;
            }
        });
        listElementsSelected.setCellRenderer(new MyCellRenderer() {

            @Override
            public String getValue(Object value) {
                try {
                    return getCellRendererValue(value);
                } catch (Exception ex) {
                    Logger.getLogger("gacelaEnvironmentCaseToolErrors").log(Level.SEVERE, null, ex);
                }
                return null;
            }
        });
        checkBtnAllEnable();
    }

    /**
     * Metodo que se invoca para comprobar si se puede eliminar el Objeto element en la bd u otra estructura. Se sobreescribe en la instancia si se desea invocar en la intancia, sino no es necesario sobreescribirlo
     * @return true si se permite eliminar, de lo contrario false
     */
    public boolean isElementSelectedDeleteAllowed(Object element) {
        return true;
    }

    /**
     * Metodo que se invoca para eliminar el Objeto element en la bd u otra estructura. Se sobreescribe en la instancia si se desea invocar en la intancia, sino no es necesario sobreescribirlo
     * @param element 
     */
    public void deleteElementSelected(Object element) {
    }

    /*
     * Abrindo el dialog de gestion para adicionar un elemento a la lista de Seleccionados
     */
    public void newElementSelected() {
        openDialog(true);
    }

    /*
     * Abrindo el dialog de gestion para editar un elemento de la lista de Seleccionados
     */
    public void editElementSelected() {
        if (enableEdit) {
            int countSelectedRows = listElementsSelected.getSelectedIndices().length;
            if (countSelectedRows == 0) {
                JOptionPane.showMessageDialog(this, "Debe seleccionar un elemento", "Error", JOptionPane.ERROR_MESSAGE);
            } else if (countSelectedRows > 1) {
                JOptionPane.showMessageDialog(this, "Debe seleccionar un solo elemento", "Error", JOptionPane.ERROR_MESSAGE);
            } else {
                openDialog(false);
            }
        }
    }
    /*
     * Eliminando uno o varios elementos de la lista de Seleccionados
     */

    public void deleteElementsSelected() {
        Object[] selectedRows = (Object[]) listElementsSelected.getSelectedValues();
        if (selectedRows.length > 0) {
            if (JOptionPane.showConfirmDialog(null, "¿Está seguro desea eliminar los elementos seleccionados?", "Eliminar",
                    JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
                boolean existDeleteProblems = false;
                for (Object rowSelected : selectedRows) {
                    if (isElementSelectedDeleteAllowed(rowSelected)) {
                        ((javax.swing.DefaultListModel) listElementsSelected.getModel()).removeElement(rowSelected);
                        deleteElementSelected(rowSelected);
                    } else {
                        existDeleteProblems = true;
                    }
                }
                if (existDeleteProblems) {
                    JOptionPane.showMessageDialog(this, "Algunos elementos no pudieron ser eliminados. Revise que no se encuentren asociados \n a otros elementos o sean elementos por defecto del sistema.", "Advertencia", JOptionPane.WARNING_MESSAGE);
                }
            }
        } else {
            JOptionPane.showMessageDialog(this, "Debe seleccionar al menos un elemento.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    /*
     * Abrir el dialog de gestion
     */
    private void openDialog(boolean insert) {
        if (dialogClass != null) {
            Object selectedObject = null;
            try {

                if (!insert) {
                    selectedObject = listElementsSelected.getSelectedValue();
                }
                initargs[2] = selectedObject;
                JDialog dialog = (JDialog) ReflectionUtil.createInstance(dialogClass, parameterTypes, initargs);
                dialog.setLocationRelativeTo(null);
                dialog.setVisible(true);
            } catch (Exception ex) {
                Logger.getLogger("gacelaEnvironmentCaseToolErrors").log(Level.SEVERE, null, ex);
            }
        } else {
            Logger.getLogger("gacelaEnvironmentCaseToolErrors").log(Level.SEVERE, null, "DialogClass does not define.");
        }
    }

    public void addElementSelected(Object selectedElement) {
        ((javax.swing.DefaultListModel) listElementsSelected.getModel()).addElement(selectedElement);
    }

    // Actualizar el objeto por referec
    public void updateElementSelected(Object newSelectedElement, Object oldSelectedElement) {
        List listElementSelecteds = getListElementsSelected();
        for (Object object : listElementSelecteds) {
            if (getId(object).equals(oldSelectedElement)) {
                ((javax.swing.DefaultListModel) listElementsSelected.getModel()).setElementAt(newSelectedElement, ((javax.swing.DefaultListModel) listElementsSelected.getModel()).indexOf(object));
                break;
            }
        }
    }

    private void checkBtnAllEnable() {
        //Verificando que hayan elementos en listElements para habilitar el boton mover todos derecho
        int originalCount = ((javax.swing.DefaultListModel) listElements.getModel()).getSize();
        if (originalCount == 0) {
            btnAllRight.setEnabled(false);
        } else {
            btnAllRight.setEnabled(true);
        }

        //Verificando que hayan elementos en listElementsSelected para habilitar el boton mover todos izquierdo
        originalCount = ((javax.swing.DefaultListModel) listElementsSelected.getModel()).getSize();
        if (originalCount == 0) {
            btnAllLeft.setEnabled(false);
        } else {
            btnAllLeft.setEnabled(true);
        }
    }

    /** This method is called from within the constructor to
     * initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is
     * always regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lElements = new javax.swing.JLabel();
        spElements = new javax.swing.JScrollPane();
        listElements = new javax.swing.JList();
        lSelectedElements = new javax.swing.JLabel();
        spSelecteds = new javax.swing.JScrollPane();
        listElementsSelected = new javax.swing.JList();
        btnRight = new javax.swing.JButton();
        btnAllRight = new javax.swing.JButton();
        btnLeft = new javax.swing.JButton();
        btnAllLeft = new javax.swing.JButton();

        setMaximumSize(new java.awt.Dimension(485, 320));
        setPreferredSize(new java.awt.Dimension(258, 130));

        lElements.setText("Elementos");
        lElements.setName("lElements"); // NOI18N

        spElements.setName("spElements"); // NOI18N

        listElements.setModel(new javax.swing.DefaultListModel());
        listElements.setName("listElements"); // NOI18N
        listElements.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                listElementsMouseClicked(evt);
            }
        });
        listElements.addListSelectionListener(new javax.swing.event.ListSelectionListener() {
            public void valueChanged(javax.swing.event.ListSelectionEvent evt) {
                listElementsValueChanged(evt);
            }
        });
        spElements.setViewportView(listElements);

        lSelectedElements.setText("Seleccionados");
        lSelectedElements.setName("lSelectedElements"); // NOI18N

        spSelecteds.setName("spSelecteds"); // NOI18N

        listElementsSelected.setModel(new javax.swing.DefaultListModel());
        listElementsSelected.setName("listElementsSelected"); // NOI18N
        listElementsSelected.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                listElementsSelectedMouseClicked(evt);
            }
        });
        listElementsSelected.addListSelectionListener(new javax.swing.event.ListSelectionListener() {
            public void valueChanged(javax.swing.event.ListSelectionEvent evt) {
                listElementsSelectedValueChanged(evt);
            }
        });
        spSelecteds.setViewportView(listElementsSelected);

        btnRight.setText(">");
        btnRight.setEnabled(false);
        btnRight.setName("btnRight"); // NOI18N
        btnRight.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRightActionPerformed(evt);
            }
        });

        btnAllRight.setText(">|");
        btnAllRight.setName("btnAllRight"); // NOI18N
        btnAllRight.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAllRightActionPerformed(evt);
            }
        });

        btnLeft.setText("<");
        btnLeft.setEnabled(false);
        btnLeft.setName("btnLeft"); // NOI18N
        btnLeft.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLeftActionPerformed(evt);
            }
        });

        btnAllLeft.setText("|<");
        btnAllLeft.setName("btnAllLeft"); // NOI18N
        btnAllLeft.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAllLeftActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(spElements, javax.swing.GroupLayout.DEFAULT_SIZE, 73, Short.MAX_VALUE)
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(btnLeft, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 59, Short.MAX_VALUE)
                            .addComponent(btnAllRight, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 59, Short.MAX_VALUE)
                            .addComponent(btnAllLeft, javax.swing.GroupLayout.DEFAULT_SIZE, 59, Short.MAX_VALUE)
                            .addComponent(btnRight)))
                    .addComponent(lElements))
                .addGap(14, 14, 14)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lSelectedElements)
                    .addComponent(spSelecteds, javax.swing.GroupLayout.DEFAULT_SIZE, 86, Short.MAX_VALUE))
                .addContainerGap())
        );

        layout.linkSize(javax.swing.SwingConstants.HORIZONTAL, new java.awt.Component[] {btnAllLeft, btnAllRight, btnLeft, btnRight});

        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lElements)
                            .addComponent(lSelectedElements))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(spSelecteds, javax.swing.GroupLayout.DEFAULT_SIZE, 227, Short.MAX_VALUE)
                            .addComponent(spElements, javax.swing.GroupLayout.DEFAULT_SIZE, 227, Short.MAX_VALUE)))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(77, 77, 77)
                        .addComponent(btnRight)
                        .addGap(18, 18, 18)
                        .addComponent(btnAllRight)
                        .addGap(18, 18, 18)
                        .addComponent(btnLeft)
                        .addGap(18, 18, 18)
                        .addComponent(btnAllLeft)))
                .addContainerGap())
        );
    }// </editor-fold>//GEN-END:initComponents

private void btnRightActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRightActionPerformed
    moveToRight();
}//GEN-LAST:event_btnRightActionPerformed

    public void moveToRight() {
        int[] selectedIndices = listElements.getSelectedIndices();
        int originalCount = selectedIndices.length;

        for (int i = 1; i <= originalCount; i++) {
            Object element = ((javax.swing.DefaultListModel) listElements.getModel()).elementAt(selectedIndices[originalCount - i]);
            ((javax.swing.DefaultListModel) listElementsSelected.getModel()).addElement(element);
            ((javax.swing.DefaultListModel) listElements.getModel()).remove(selectedIndices[originalCount - i]);
        }
        checkBtnAllEnable();
    }

private void btnAllRightActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAllRightActionPerformed
    moveAllToRight();
}//GEN-LAST:event_btnAllRightActionPerformed

    public void moveAllToRight() {
        int originalCount = ((javax.swing.DefaultListModel) listElements.getModel()).getSize();
        for (int i = 0; i < originalCount; i++) {
            Object element = ((javax.swing.DefaultListModel) listElements.getModel()).elementAt(i);
            ((javax.swing.DefaultListModel) listElementsSelected.getModel()).addElement(element);
        }
        ((javax.swing.DefaultListModel) listElements.getModel()).clear();
        checkBtnAllEnable();

    }
private void btnLeftActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLeftActionPerformed
    moveToLeft();
}//GEN-LAST:event_btnLeftActionPerformed

    public void moveToLeft() {
        int[] selectedIndices = listElementsSelected.getSelectedIndices();
        int originalCount = selectedIndices.length;

        for (int i = 1; i <= originalCount; i++) {
            Object element = ((javax.swing.DefaultListModel) listElementsSelected.getModel()).elementAt(selectedIndices[originalCount - i]);
            ((javax.swing.DefaultListModel) listElements.getModel()).addElement(element);
            ((javax.swing.DefaultListModel) listElementsSelected.getModel()).remove(selectedIndices[originalCount - i]);
        }
        checkBtnAllEnable();
    }
private void btnAllLeftActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAllLeftActionPerformed
    moveAllToLeft();
}//GEN-LAST:event_btnAllLeftActionPerformed

    public void moveAllToLeft() {
        int originalCount = ((javax.swing.DefaultListModel) listElementsSelected.getModel()).getSize();
        for (int i = 0; i < originalCount; i++) {
            Object element = ((javax.swing.DefaultListModel) listElementsSelected.getModel()).elementAt(i);
            ((javax.swing.DefaultListModel) listElements.getModel()).addElement(element);
        }
        ((javax.swing.DefaultListModel) listElementsSelected.getModel()).clear();
        checkBtnAllEnable();
    }

    public List<?> getListElements() {
        List<Object> list = new ArrayList<Object>();
        int originalCount = ((javax.swing.DefaultListModel) listElements.getModel()).getSize();
        for (int i = 0; i < originalCount; i++) {
            Object element = ((javax.swing.DefaultListModel) listElements.getModel()).elementAt(i);
            list.add(element);
        }
        return list;
    }

    public List<?> getListElementsSelected() {
        List<Object> list = new ArrayList<Object>();
        int originalCount = ((javax.swing.DefaultListModel) listElementsSelected.getModel()).getSize();
        for (int i = 0; i < originalCount; i++) {
            Object element = ((javax.swing.DefaultListModel) listElementsSelected.getModel()).elementAt(i);
            list.add(element);
        }
        return list;
    }

    public int getListElementsSize() {
        return listElements.getModel().getSize();
    }

    public int getListElementsSelectedSize() {
        return listElementsSelected.getModel().getSize();
    }

    @Override
    public void setEnabled(boolean enabled) {
        super.setEnabled(enabled);
        spElements.setEnabled(enabled);
        listElements.setEnabled(enabled);
        spSelecteds.setEnabled(enabled);
        listElementsSelected.setEnabled(enabled);
        btnAllLeft.setEnabled(enabled);
        btnAllRight.setEnabled(enabled);
        btnLeft.setEnabled(enabled);
        btnRight.setEnabled(enabled);
    }

private void listElementsValueChanged(javax.swing.event.ListSelectionEvent evt) {//GEN-FIRST:event_listElementsValueChanged
    if (listElements.isEnabled() && listElements.getSelectedIndex() != -1) {
        btnRight.setEnabled(true);
    } else {
        btnRight.setEnabled(false);
    }
}//GEN-LAST:event_listElementsValueChanged

private void listElementsSelectedValueChanged(javax.swing.event.ListSelectionEvent evt) {//GEN-FIRST:event_listElementsSelectedValueChanged
    if (listElementsSelected.isEnabled() && listElementsSelected.getSelectedIndex() != -1) {
        btnLeft.setEnabled(true);
    } else {
        btnLeft.setEnabled(false);
    }
}//GEN-LAST:event_listElementsSelectedValueChanged

private void listElementsMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_listElementsMouseClicked
    if (listElements.isEnabled() && evt.getClickCount() == 2) {
        btnRightActionPerformed(null);
    }
}//GEN-LAST:event_listElementsMouseClicked

private void listElementsSelectedMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_listElementsSelectedMouseClicked
    if (listElementsSelected.isEnabled() && evt.getClickCount() == 2) {
        btnLeftActionPerformed(null);
    }
}//GEN-LAST:event_listElementsSelectedMouseClicked
    public Object getParentComponent() {
        return parentComponent;
    }
    
    
 
    
    
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAllLeft;
    private javax.swing.JButton btnAllRight;
    private javax.swing.JButton btnLeft;
    private javax.swing.JButton btnRight;
    private javax.swing.JLabel lElements;
    private javax.swing.JLabel lSelectedElements;
    private javax.swing.JList listElements;
    private javax.swing.JList listElementsSelected;
    private javax.swing.JScrollPane spElements;
    private javax.swing.JScrollPane spSelecteds;
    // End of variables declaration//GEN-END:variables

    /**
     * @return the dialogClass
     */
    public Class getDialogClass() {
        return dialogClass;
    }
}
