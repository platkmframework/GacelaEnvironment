/*
 * Copyright 2015 Gacela Environment, Inc. All rights reserved.
 * Gacela Environment PROPRIETARY/CONFIDENTIAL. Use is subject to license terms.
 */


package com.gacelaenvironment.utils.desktop;
 
import com.gacelaenvironment.utils.reflection.ReflectionUtil;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;

/**
 *
 * @author Eduardo IT
 * @param <CLASS_ELEMENT>
 * @param <CLASS_SELECTED>
 */
public abstract class SelectPanelHandler<CLASS_ELEMENT,CLASS_SELECTED>  {
 
    
    CLASS_ELEMENT CLASS_LIST_ELEMENT;
    CLASS_SELECTED CLASS_LIST_ELEMENT_SELECTED;
    protected Object containerObject;
    private Object parentComponent;
    private Class dialogClass;
    Object[] initargs;
    Class[] parameterTypes;
    boolean enableEdit;
     
//    
//    public SelectPanelHandler(List<?> pListAllElements, List<?> pListElementsSelected, 
//            Object pContainerObject, Object pParentComponent, Class pDialogClass, boolean pEnableEdit) {
//       
//        this.CLASS_LIST_ELEMENT = ReflectionUtil.getGenericType(this.getClass(), 0);
//        this.CLASS_LIST_ELEMENT_SELECTED = ReflectionUtil.getGenericType(this.getClass(), 1);
//        this.containerObject = pContainerObject;
//        this.parentComponent = pParentComponent;
//        this.dialogClass = pDialogClass;
//        this.enableEdit = pEnableEdit;
//        this.parameterTypes = new Class[]{java.awt.Frame.class, boolean.class, Object.class, SelectPanel.class};
//        this.initargs = new Object[]{null, true, null, this};
//        init(pListAllElements, pListElementsSelected);
//    
//    }
    
    
    public SelectPanelHandler(List<?> pListAllElements, List<?> pListElementsSelected, Object pContainerObject, Object pParentComponent, 
                        Class pDialogClass, boolean pEnableEdit, CLASS_ELEMENT classListElement, CLASS_SELECTED classElementSelected) {
      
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
    
    
//    public SelectPanelHandler(List<?> pListAllElements, List<?> pListElementsSelected) {
//        this(pListAllElements, pListElementsSelected, null, null, null, false);
//    }
    
    public SelectPanelHandler(List<?> pListAllElements, List<?> pListElementsSelected, CLASS_ELEMENT classListElement, CLASS_SELECTED classElementSelected) {
        this(pListAllElements, pListElementsSelected, null, null, null, false,classListElement,classElementSelected);
    }    
    
    /**
     * 
     * @param listAllRolement
     * @param selectedElements 
     */
    public void refreshInfo(List<?> listAllRolement, List<?> selectedElements) {
        
        ((javax.swing.DefaultListModel) geJtListElements().getModel()).clear();
        ((javax.swing.DefaultListModel) getJListElementsSelected().getModel()).clear();
  
        init(listAllRolement, selectedElements);
        
    }    

    public abstract String getId(Object element);

    public abstract String getCellRendererValue(Object element);

    private void init(List<?> plistAllElements, List<?> plistElementSelecteds) {
        
        initControls();
        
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
                ((javax.swing.DefaultListModel) geJtListElements().getModel()).addElement(element);
            }

        }
        //Adicionando los elemntos que ya estan seleccionados
        for (Object selectedElement : plistElementSelecteds) {
            ((javax.swing.DefaultListModel) getJListElementsSelected().getModel()).addElement(selectedElement);
        }
        geJtListElements().setCellRenderer(new MyCellRenderer() {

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
        getJListElementsSelected().setCellRenderer(new MyCellRenderer() {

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
     * @param element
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
            int countSelectedRows = getJListElementsSelected().getSelectedIndices().length;
            if (countSelectedRows == 0) {
                JOptionPane.showMessageDialog(null, "Debe seleccionar un elemento", "Error", JOptionPane.ERROR_MESSAGE);
            } else if (countSelectedRows > 1) {
                JOptionPane.showMessageDialog(null, "Debe seleccionar un solo elemento", "Error", JOptionPane.ERROR_MESSAGE);
            } else {
                openDialog(false);
            }
        }
    }
    /*
     * Eliminando uno o varios elementos de la lista de Seleccionados
     */

    public void deleteElementsSelected() {
        Object[] selectedRows = (Object[]) getJListElementsSelected().getSelectedValues();
        if (selectedRows.length > 0) {
            if (JOptionPane.showConfirmDialog(null, "¿Está seguro desea eliminar los elementos seleccionados?", "Eliminar",
                    JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
                boolean existDeleteProblems = false;
                for (Object rowSelected : selectedRows) {
                    if (isElementSelectedDeleteAllowed(rowSelected)) {
                        ((javax.swing.DefaultListModel) getJListElementsSelected().getModel()).removeElement(rowSelected);
                        deleteElementSelected(rowSelected);
                    } else {
                        existDeleteProblems = true;
                    }
                }
                if (existDeleteProblems) {
                    JOptionPane.showMessageDialog(null, "Algunos elementos no pudieron ser eliminados. Revise que no se encuentren asociados \n a otros elementos o sean elementos por defecto del sistema.", "Advertencia", JOptionPane.WARNING_MESSAGE);
                }
            }
        } else {
            JOptionPane.showMessageDialog(null, "Debe seleccionar al menos un elemento.", "Error", JOptionPane.ERROR_MESSAGE);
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
                    selectedObject = getJListElementsSelected().getSelectedValue();
                }
                initargs[2] = selectedObject;
                JDialog dialog = (JDialog) ReflectionUtil.createInstance(dialogClass, parameterTypes, initargs);
                dialog.setLocationRelativeTo(null);
                dialog.setVisible(true);
            } catch (SecurityException | NoSuchMethodException | ClassNotFoundException | IllegalArgumentException | InstantiationException | IllegalAccessException | InvocationTargetException ex) {
                Logger.getLogger("gacelaEnvironmentCaseToolErrors").log(Level.SEVERE, null, ex);
            }
        } else {
            Logger.getLogger("gacelaEnvironmentCaseToolErrors").log(Level.SEVERE, null, "DialogClass does not define.");
        }
    }

    public void addElementSelected(Object selectedElement) {
        ((javax.swing.DefaultListModel) getJListElementsSelected().getModel()).addElement(selectedElement);
    }

    // Actualizar el objeto por referec
    public void updateElementSelected(Object newSelectedElement, Object oldSelectedElement) {
        List listElementSelecteds = getListElementsSelected();
        for (Object object : listElementSelecteds) {
            if (getId(object).equals(oldSelectedElement)) {
                ((javax.swing.DefaultListModel) getJListElementsSelected().getModel()).setElementAt(newSelectedElement, ((javax.swing.DefaultListModel) getJListElementsSelected().getModel()).indexOf(object));
                break;
            }
        }
    }

    private void checkBtnAllEnable() {
        //Verificando que hayan elementos en geJtListElements() para habilitar el boton mover todos derecho
        int originalCount = ((javax.swing.DefaultListModel) geJtListElements().getModel()).getSize();
        if (originalCount == 0) {
            getBtnAllRight().setEnabled(false);
        } else {
            getBtnAllRight().setEnabled(true);
        }

        //Verificando que hayan elementos en getJListElementsSelected() para habilitar el boton mover todos izquierdo
        originalCount = ((javax.swing.DefaultListModel) getJListElementsSelected().getModel()).getSize();
        if (originalCount == 0) {
            getBtnAllLeft().setEnabled(false);
        } else {
            getBtnAllLeft().setEnabled(true);
        }
    }    
    
    
   public void moveToRight() {
       
       if(validateSelected()){
            int[] selectedIndices = geJtListElements().getSelectedIndices();
            int originalCount = selectedIndices.length;

            for (int i = 1; i <= originalCount; i++) {
                Object element = ((javax.swing.DefaultListModel) geJtListElements().getModel()).elementAt(selectedIndices[originalCount - i]);
                ((javax.swing.DefaultListModel) getJListElementsSelected().getModel()).addElement(element);
                ((javax.swing.DefaultListModel) geJtListElements().getModel()).remove(selectedIndices[originalCount - i]);
                movedToRightElement(element);
            }
            checkBtnAllEnable();
       }
    }
   
   
    public void moveAllToRight() {
        int originalCount = ((javax.swing.DefaultListModel) geJtListElements().getModel()).getSize();
        for (int i = 0; i < originalCount; i++) {
            Object element = ((javax.swing.DefaultListModel) geJtListElements().getModel()).elementAt(i);
            ((javax.swing.DefaultListModel) getJListElementsSelected().getModel()).addElement(element);
            movedToRightElement(element);
        }
        ((javax.swing.DefaultListModel) geJtListElements().getModel()).clear();
        checkBtnAllEnable();

    }
    
    
    public void moveToLeft() {
        int[] selectedIndices = getJListElementsSelected().getSelectedIndices();
        int originalCount = selectedIndices.length;

        for (int i = 1; i <= originalCount; i++) {
            Object element = ((javax.swing.DefaultListModel) getJListElementsSelected().getModel()).elementAt(selectedIndices[originalCount - i]);
            ((javax.swing.DefaultListModel) geJtListElements().getModel()).addElement(element);
            ((javax.swing.DefaultListModel) getJListElementsSelected().getModel()).remove(selectedIndices[originalCount - i]);
            movedToLeftElement(element);
        }
        checkBtnAllEnable();
    }
    
    
    public void moveAllToLeft() {
        int originalCount = ((javax.swing.DefaultListModel) getJListElementsSelected().getModel()).getSize();
        for (int i = 0; i < originalCount; i++) {
            Object element = ((javax.swing.DefaultListModel) getJListElementsSelected().getModel()).elementAt(i);
            ((javax.swing.DefaultListModel) geJtListElements().getModel()).addElement(element);
            movedToLeftElement(element);
        }
        ((javax.swing.DefaultListModel) getJListElementsSelected().getModel()).clear();
        checkBtnAllEnable();
    }

    public List<?> getListElements() {
        List<Object> list = new ArrayList<>();
        int originalCount = ((javax.swing.DefaultListModel) geJtListElements().getModel()).getSize();
        for (int i = 0; i < originalCount; i++) {
            Object element = ((javax.swing.DefaultListModel) geJtListElements().getModel()).elementAt(i);
            list.add(element);
        }
        return list;
    }

    public List<?> getListElementsSelected() {
        List<Object> list = new ArrayList<>();
        int originalCount = ((javax.swing.DefaultListModel) getJListElementsSelected().getModel()).getSize();
        for (int i = 0; i < originalCount; i++) {
            Object element = ((javax.swing.DefaultListModel) getJListElementsSelected().getModel()).elementAt(i);
            list.add(element);
        }
        return list;
    }

    public int getListElementsSize() {
        return geJtListElements().getModel().getSize();
    }

    public int getListElementsSelectedSize() {
        return getJListElementsSelected().getModel().getSize();
    }    
    
    public Object getParentComponent() {
        return parentComponent;
    }
    
    /**
     * @return the dialogClass
     */
    public Class getDialogClass() {
        return dialogClass;
    }
    
    
    private void initControls() {
        
        
        getBtnRight().addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
               moveToRight();
            }
        });
        
        getBtnAllRight().addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                moveAllToRight();
            }
        });
        
        getBtnLeft().addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
               moveToLeft();
            }
        });
        
        
        getBtnAllLeft().addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
               moveAllToLeft();
            }
        });
        
        
        geJtListElements().addListSelectionListener(new ListSelectionListener() {

            @Override
            public void valueChanged(ListSelectionEvent e) {
                if (geJtListElements().isEnabled() && geJtListElements().getSelectedIndex() != -1) {
                    getBtnRight().setEnabled(true);
                } else {
                    getBtnRight().setEnabled(false);
                }
            } 
        });
        
        
        getJListElementsSelected().addListSelectionListener(new ListSelectionListener() {

            @Override
            public void valueChanged(ListSelectionEvent e) {
                if (getJListElementsSelected().isEnabled() && getJListElementsSelected().getSelectedIndex() != -1) {
                    getBtnLeft().setEnabled(true);
                } else {
                    getBtnLeft().setEnabled(false);
                }
            } 
        });
        
        
        geJtListElements().addMouseListener(new MouseListener() {

            @Override
            public void mouseClicked(MouseEvent evt) {
                if (geJtListElements().isEnabled() && evt.getClickCount() == 2) {
                        moveToRight();
                }             
            }

            @Override
            public void mousePressed(MouseEvent e) { 
            }

            @Override
            public void mouseReleased(MouseEvent e) { 
            }

            @Override
            public void mouseEntered(MouseEvent e) { 
            }

            @Override
            public void mouseExited(MouseEvent e) { 
            }
        });
        
        
        getJListElementsSelected().addMouseListener(new MouseListener() {

            @Override
            public void mouseClicked(MouseEvent evt) {
                if (getJListElementsSelected().isEnabled() && evt.getClickCount() == 2) {
                        moveToLeft();
                }      
            }

            @Override
            public void mousePressed(MouseEvent e) { 
            }

            @Override
            public void mouseReleased(MouseEvent e) { 
            }

            @Override
            public void mouseEntered(MouseEvent e) { 
            }

            @Override
            public void mouseExited(MouseEvent e) { 
            }
        });
    
    }
    
    
    public abstract JButton getBtnAllLeft();

    public abstract JButton getBtnAllRight();

    public abstract JButton getBtnLeft();

    public abstract JButton getBtnRight();

    public abstract JList geJtListElements();

    public abstract JList getJListElementsSelected();

    public boolean validateSelected() {
        return true;
    }

    public void movedToRightElement(Object element) {
    }

    public void movedToLeftElement(Object element) {
    }




    
    
}
