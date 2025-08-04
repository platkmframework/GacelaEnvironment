/*
 * Copyright 2015 Gacela Environment, Inc. All rights reserved.
 * Gacela Environment PROPRIETARY/CONFIDENTIAL. Use is subject to license terms.
 */


package com.gacelaenvironment.utils.desktop.table;

import java.awt.Component;
import java.awt.Frame;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;

/**
 *
 * @author Eduardo IT
 * @param <E>
 */
public abstract class TableLoader<E> extends JTable {

    //Objeto que contiene la lista
    protected Object containerObject;
    protected Map<Integer, Column> mapColums;
    private Frame parentComponent;
    protected Class[] parameterTypes;
    protected Object[] initargs;
    ObjectTableModel attObjectTableModel = null;
    boolean enableEdit;
    private Component containerComponent;

    private Class updateDialog;
    
  
    java.util.ResourceBundle bundle = java.util.ResourceBundle.getBundle("com/gacelaenvironment/utils/desktop/table/resources/TableLoader"); // NOI18N
        


    /**
     * Inicializar una Tabla
     * @param <E> Clase a gestionar
     * @param <Dialog> Dialod a abrir al insertar o editar
     * @param containerObject Objeto padre del objeto seleccionado para insertar o editar
     * @param containerComponent Objeto que contiene a la tabla 
     * @param handler Manejador para el almacenamiento de informacion de la gestion
     */
    public <E> TableLoader(Object containerObject, java.awt.Frame parentComponent, Component containerComponent, Object handler ,  Class updateDialog) {
        init(containerObject, parentComponent, containerComponent, handler );
        this.updateDialog = updateDialog;
    }
    
    /**
     * Inicializar una Tabla
     * @param <E> Clase a gestionar
     * @param <Dialog> Dialod a abrir al insertar o editar
     * @param containerObject Objeto padre del objeto seleccionado para insertar o editar
     * @param parentComponent Objeto que contiene a la tabla
     * @param handler Manejador para el almacenamiento de informacion de la gestion
     */
//    public <E, Dialog> TableLoader(Object containerObject, java.awt.Frame parentComponent, Object handler) {
//        init(containerObject, parentComponent, null,handler);
//    }    

    /**
     * Inicializar una Tabla
     * @param <E> Clase a gestionar
     * @param <Dialog> Dialod a abrir al insertar o editar
     * @param containerObject Objeto padre del objeto seleccionado para insertar o editar
     * @param parentComponent Objeto que contiene a la tabla
     * @param handler Manejador para el almacenamiento de informacion de la gestion
     * @param enableEdit bandera para habilitar la edicion de los objetos de la tabla
     */
//    public <E, Dialog> TableLoader(Object containerObject, java.awt.Frame parentComponent,  Object handler, boolean enableEdit) {
//        init(containerObject, parentComponent, null,handler);
//        this.enableEdit = enableEdit;
//    }
    
    /**
     * Inicializar una Tabla
     * @param <E> Clase a gestionar
     * @param <Dialog> Dialod a abrir al insertar o editar
     * @param containerObject Objeto padre del objeto seleccionado para insertar o editar
     * @param parentComponent Objeto que contiene a la tabla
     * @param handler Manejador para el almacenamiento de informacion de la gestion
     * @param enableEdit bandera para habilitar la edicion de los objetos de la tabla
     */
    public <E> TableLoader(Object containerObject, java.awt.Frame parentComponent, Component containerComponent,Object handler, boolean enableEdit,  Class updateDialog) {
        init(containerObject, parentComponent, containerComponent,handler);
        this.enableEdit = enableEdit;
        this.updateDialog = updateDialog;
    }

    private void init(Object containerObject, java.awt.Frame parentComponent,   Component containerComponent,Object handler) {
        this.parameterTypes = new Class[]{java.awt.Frame.class, boolean.class, Object.class, TableLoader.class, Object.class};
        this.initargs = new Object[]{parentComponent, true, null, this, handler};
        this.containerObject = containerObject;
        this.parentComponent = parentComponent;
        this.containerComponent = containerComponent;
        mapColums = new HashMap<>();
        enableEdit = true;
        defineColumns();
        updateModel();
        addDialogConstructorParams();
    }

    /**
     * Lista de elementos a cargar en la tabla
     * @return 
     */
    public abstract List getList();

    /**
     * Columnas a mostrar en la tabla y el nombre del metodo get a invocar dentro del objeto que se muestra.
     */
    public abstract void defineColumns();

    /**
     * Metodo que se invoca para comprobar si se puede eliminar el Objeto element en la bd u otra estructura. Se sobreescribe en la instancia si se desea invocar en la intancia, sino no es necesario sobreescribirlo
     * @param element
     * @return true si se permite eliminar, de lo contrario false
     */
    public boolean isDeleteAllowed(E element) {
        return true;
    }

    /**
     * Metodo que se invoca para eliminar el Objeto element en la bd u otra estructura. Se sobreescribe en la instancia si se desea invocar en la intancia, sino no es necesario sobreescribirlo
     * @param element 
     */
    public void deleteObject(E element) {
    }

    /**
     * Se redefine en la instancia si se desea agregar parametros al contructor de dialog a abrir y se definen los parametros con el metodo addDialogConstructorParam
     */
    public void addDialogConstructorParams() {
    }

    public void addDialogConstructorParam(Class pParameterType, Object pInitarg) {
        //Adicionando tipo de parametro al array de parametros
        Class[] parameterTypesAux = new Class[this.parameterTypes.length + 1];
        System.arraycopy(this.parameterTypes, 0, parameterTypesAux, 0, parameterTypes.length);
        parameterTypesAux[parameterTypesAux.length - 1] = pParameterType;
        this.parameterTypes = parameterTypesAux;

        //Adicionando tipo de parametro al array de parametros
        Object[] initargsAux = new Object[this.initargs.length + 1];
        System.arraycopy(this.initargs, 0, initargsAux, 0, initargs.length);
        initargsAux[initargsAux.length - 1] = pInitarg;
        this.initargs = initargsAux;
    }

    public void updateModel() {

        this.getTableHeader().setReorderingAllowed(false);


        if (attObjectTableModel == null) {
//            attObjectTableModel = new ObjectTableModel<E>(getList(),
  //                  ReflectionUtil.getGenericType(this.getClass(), 0), getColumnsNames()) {
            attObjectTableModel = new ObjectTableModel<E>(getList(),
                   containerComponent.getClass(), getColumnsNames()) {

                @Override
                protected void setElementAt(E field, Object aValue, int column) {
                }

                /**
                 * Si se define un metodo para la columna, por reflexion se invoca al mismo para obtener el valor,
                 * sino se invoca al metodo getMethod(field) que debe estar sobreescrito en el objecto columnTable.
                 */
                @Override
                protected Object elementAt(E field, int column) {

                    Object elem = "";
                    Column columnTable = mapColums.get(column);

                    if (columnTable.getMethodName() != null) {
                        try {
                            elem = field.getClass().getMethod(columnTable.methodName).invoke(field);
                        } catch (IllegalAccessException | IllegalArgumentException | NoSuchMethodException | SecurityException | InvocationTargetException ex) {
                            Logger.getLogger("gacelaEnvironmentCaseToolErrors").log(Level.SEVERE, null, ex);
                        }
                    } else {
                        elem = columnTable.getMethod(field);
                    }
                    return elem;
                }

                @Override
                public Class getColumnClass(int columnIndex) {
                    return String.class;
                }

                @Override
                public boolean isCellEditable(int rowIndex, int columnIndex) {
                    return false;
                }
            };
            this.setModel(attObjectTableModel);
            this.addMouseListener(new MouseListener() {

                @Override
                public void mouseClicked(MouseEvent e) {
                    if(isEnabled()){
                        if (e.getClickCount() == 2) {
                            editElement();
                        }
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

            this.addKeyListener(new KeyListener() {

                @Override
                public void keyTyped(KeyEvent e) {
                }

                @Override
                public void keyPressed(KeyEvent e) {
                    if (e.getKeyChar() == java.awt.event.KeyEvent.VK_ENTER) {
                       if(isEnabled()){
                            editElement();
                       } 
                    }
                }

                @Override
                public void keyReleased(KeyEvent e) {
                }
            });


            this.getSelectionModel().addListSelectionListener((ListSelectionEvent e) -> {
                if(isEnabled()){
                    selectElement();
                }
            });
        } else {
            attObjectTableModel.update(getList());
        }
    }

    public void selectElement() {
    }

    public void newElement() {
        openDialog(true);
    }

    public void editElement() {
        
        if (enableEdit && isEnabled()) {
            int selectedRows[] = this.getSelectedRows();
            if (selectedRows.length == 0) {
                JOptionPane.showMessageDialog(this,bundle.getString("keySelectAtLeastOneElement"), "Error", JOptionPane.ERROR_MESSAGE);
            } else if (selectedRows.length > 1) {
                JOptionPane.showMessageDialog(this, bundle.getString("keySelectOnlyOne"), "Error", JOptionPane.ERROR_MESSAGE);
            } else {
                openDialog(false);
            }
        }
    }

 
    
    private void openDialog(boolean insert) {
        
        try {
            
            if(isEnabled()){
                Object selectedObject = null;
                if (!insert) {
                    selectedObject = getSelectedElement();
                }
                openCustomDialog(selectedObject,parentComponent);
//                initargs[2] = selectedObject;
//                //JDialog dialog = (JDialog) ReflectionUtil.createInstance(ReflectionUtil.getGenericType(updateDialog, 1), parameterTypes, initargs);
//                JDialog dialog = (JDialog) ReflectionUtil.createInstance(updateDialog, parameterTypes, initargs);
//                //dialog.setLocationRelativeTo((Component)getParentComponent());
//                dialog.setVisible(true);
                attObjectTableModel.fireTableDataChanged();
            }
            
        } catch (Exception ex) {
            Logger.getLogger("gacelaEnvironmentCaseToolErrors").log(Level.SEVERE, null, ex);
        }
        
    }

    public void deleteElements() {
        if(isEnabled()){
            int selectedRows[] = this.getSelectedRows();
            if (selectedRows.length > 0) {
                if (JOptionPane.showConfirmDialog(null, bundle.getString("keySureRemove"), bundle.getString("keyRemove"),
                        JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
                    ObjectTableModel model = (ObjectTableModel) this.getModel();
                    int indexRow;
                    Object value;
                    boolean existDeleteProblems = false;
                    for (int i = selectedRows.length; i > 0; i--) {
                        indexRow = selectedRows[i - 1];
                        value = model.getValue(indexRow);
                        if (isDeleteAllowed((E) value)) {
                            model.removeRow(indexRow);
                            deleteObject((E) value);
                        } else {
                            existDeleteProblems = true;
                        }
                    }
                    if (existDeleteProblems) {
                        JOptionPane.showMessageDialog(this,bundle.getString("keyElementsNotRemoved") , bundle.getString("keywarnning"), JOptionPane.WARNING_MESSAGE);
                    }
                }
            } else {
                JOptionPane.showMessageDialog(this, bundle.getString("keySelectAtLeastOneElement"), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    public E getSelectedElement() {
        int selectedRows[] = this.getSelectedRows();
        if (selectedRows.length == 1) {
            ObjectTableModel model = (ObjectTableModel) this.getModel();
            return (E) model.getValue(selectedRows[0]);
        } else {
            //Logger.getLogger(this.getClass().getName()).log(Level.SEVERE, "Is not selected only one element");
        }
        return null;
    }
    
    public List<E>  getSelectedElements() {
        
        List<E> listSelecteds = new ArrayList<>();
        
        int selectedRows[] = this.getSelectedRows();
        if(selectedRows!=null){
        ObjectTableModel model = (ObjectTableModel) this.getModel();
            for (int i = 0; i < selectedRows.length; i++) {
                listSelecteds.add( (E)model.getValue(selectedRows[i]));
            }
        }
       
        return listSelecteds;
    }    

    public String[] getColumnsNames() {
        String[] columnsNames = new String[mapColums.size()];
        int pos = 0;
        for (int i = 0; i < mapColums.size(); i++) {
            columnsNames[pos++] = mapColums.get(i).name;
        }
//        for (Column column : mapColums.values()) {
//            columnsNames[pos++] = column.name;
//        }
        return columnsNames;
    }

    public void selectFirstRow() {
        if (this.getRowCount() != 0) {
            this.setRowSelectionInterval(0, 0);
        }
    }

    public List<E> getDataList() {
        return ((ObjectTableModel) this.getModel()).getDataList();
    }

    public Map<Integer, Column> getMapColums() {
        return mapColums;
    }

    public void setMapColums(Map<Integer, Column> mapColums) {
        this.mapColums = mapColums;
    }

    public Object getContainerObject() {
        return containerObject;
    }

    public void setContainerObject(Object containerObject) {
        this.containerObject = containerObject;
    }

    /**
     * @return the parentComponent
     */
    public Frame getParentComponent() {
        return parentComponent;
    }

    /**
     * @param parentComponent the parentComponent to set
     */
    public void setParentComponent(Frame parentComponent) {
        this.parentComponent = parentComponent;
    }
    
    public Component getContainerComponent() {
        return containerComponent;
    }

    public void setContainerComponent(Component containerComponent) {
        this.containerComponent = containerComponent;
    }

    protected abstract void openCustomDialog(  Object selectedObject, Frame parentComponent);

 
    
    
}
