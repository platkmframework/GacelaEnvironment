/*
 * Copyright 2015 Gacela Environment, Inc. All rights reserved.
 * Gacela Environment PROPRIETARY/CONFIDENTIAL. Use is subject to license terms.
 */


package com.gacelaenvironment.utils.desktop.table;
 
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Vector;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.event.TableModelEvent;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author Eduardo IT
 * @param <E>
 */
public abstract class ObjectTableModel<E> extends AbstractTableModel implements Serializable {
 
    protected List<E> dataList;
    /** The <code>Vector</code> of column identifiers. */
    protected Vector columnIdentifiers;
    protected Class<E> objectClass;
   
    

    public ObjectTableModel(List<E> data, Class objectClass, Object[] columnNames) {
        this.objectClass = objectClass;
        setDataVector(data, convertToVector(columnNames));
    }

    public List<E> getDataList() {
        return dataList;
    }

    public void setDataList(List<E> pDataList) {
        dataList = pDataList;
    }

    private static Vector nonNullVector(Vector v) {
        return (v != null) ? v : new Vector();
    }

    public List<E> nonNullList(List<E> v) {
        return (v != null) ? v : new ArrayList<E>();
    }

    public void setDataVector(List<E> dataVector, Vector columnIdentifiers) {
        this.dataList = nonNullList(dataVector);
        this.columnIdentifiers = nonNullVector(columnIdentifiers);
        justifyRows(0, getRowCount());
        fireTableStructureChanged();
    }

    public void newDataAvailable(TableModelEvent event) {
        fireTableChanged(event);
    }

    private void justifyRows(int from, int to) {
        for (int i = from; i < to; i++) {
            if (i > dataList.size()) {
                try {
                    dataList.add(objectClass.newInstance());
                } catch (InstantiationException | IllegalAccessException ex) {
                    Logger.getLogger("gacelaEnvironmentCaseToolErrors").log(Level.SEVERE, null, ex);
                }
            }
        }
    }

    public void newRowsAdded(TableModelEvent e) {
        justifyRows(e.getFirstRow(), e.getLastRow() + 1);
        fireTableChanged(e);
    }

    public void rowsRemoved(TableModelEvent event) {
        fireTableChanged(event);
    }

    public void setNumRows(int rowCount) {
        int old = getRowCount();
        if (old == rowCount) {
            return;
        }

        if (rowCount <= old) {
            fireTableRowsDeleted(rowCount, old - 1);
        } else {
            justifyRows(old, rowCount);
            fireTableRowsInserted(old, rowCount - 1);
        }
    }

    public void setRowCount(int rowCount) {
        setNumRows(rowCount);
    }

    public void addRow(E rowData) {
        insertRow(getRowCount(), rowData);
    }

    public void addRows(List<E> listRowData) {
        if (listRowData != null && listRowData.size() > 0) {
            dataList.addAll(listRowData);
            fireTableStructureChanged();
        }
    }

    public void insertRow(int row, E rowData) {
        dataList.set(1, rowData);
        justifyRows(row, row + 1);
        fireTableRowsInserted(row, row);
    }

    private static int gcd(int i, int j) {
        return (j == 0) ? i : gcd(j, i % j);
    }

    private void rotate(List<E> v, int a, int b, int shift) {
        int size = b - a;
        int r = size - shift;
        int g = gcd(size, r);
        for (int i = 0; i < g; i++) {
            int to = i;
            E tmp = v.get(a + to);
            for (int from = (to + r) % size; from != i; from = (to + r) % size) {
                v.set(a + to, v.get(a + from));
                to = from;
            }
            v.set(a + to, tmp);
        }
    }

    /**
     *  Moves one or more rows from the inclusive range <code>start</code> to
     *  <code>end</code> to the <code>to</code> position in the model.
     *  After the move, the row that was at index <code>start</code>
     *  will be at index <code>to</code>.
     *  This method will send a <code>tableChanged</code> notification
     *  message to all the listeners. <p>
     *
     *  <pre>
     *  Examples of moves:
     *  <p>
     *  1. moveRow(1,3,5);
     *          a|B|C|D|e|f|g|h|i|j|k   - before
     *          a|e|f|g|h|B|C|D|i|j|k   - after
     *  <p>
     *  2. moveRow(6,7,1);
     *          a|b|c|d|e|f|G|H|i|j|k   - before
     *          a|G|H|b|c|d|e|f|i|j|k   - after
     *  <p>
     *  </pre>
     *
     * @param   start       the starting row index to be moved
     * @param   end         the ending row index to be moved
     * @param   to          the destination of the rows to be moved
     * @exception  ArrayIndexOutOfBoundsException  if any of the elements
     * would be moved out of the table's range
     *
     */
    public void moveRow(int start, int end, int to) {
        int shift = to - start;
        int first, last;
        if (shift < 0) {
            first = to;
            last = end;
        } else {
            first = start;
            last = to + end - start;
        }
        rotate(dataList, first, last + 1, shift);

        fireTableRowsUpdated(first, last);
    }

    public void removeRow(int row) {
        dataList.remove(row);
        fireTableRowsDeleted(row, row);
    }

    public void removeAll() {
        for (int i = dataList.size(); i > 0; i--) {
            int removeIndex = dataList.size() - 1;
            dataList.remove(removeIndex);
            fireTableRowsDeleted(removeIndex, removeIndex);
        }
    }

    @Override
    public int getRowCount() {
        return dataList.size();
    }

    @Override
    public int getColumnCount() {
        return columnIdentifiers.size();
    }

    @Override
    public String getColumnName(int column) {
        Object id = null;
        // This test is to cover the case when
        // getColumnCount has been subclassed by mistake ...
        if (column < columnIdentifiers.size() && (column >= 0)) {
            id = columnIdentifiers.elementAt(column);
        }
        return (id == null) ? super.getColumnName(column)
                : id.toString();
    }

    @Override
    public boolean isCellEditable(int row, int column) {
        return true;
    }

    public E getValue(int row) {
        return (E) dataList.get(row);

    }

    public void setValue(E value, int row) {
        dataList.set(row, value);
        fireTableStructureChanged();
    }

    public void setValue(E value) {
        dataList.add(value);
        fireTableStructureChanged();
    }

    @Override
    public Object getValueAt(int row, int column) {
        E rowObject = (E) dataList.get(row);
        return elementAt(rowObject, column);
    }

    @Override
    public void setValueAt(Object aValue, int row, int column) {
        E rowObject = (E) dataList.get(row);
        setElementAt(rowObject, aValue, column);
        fireTableCellUpdated(row, column);
    }

    protected abstract void setElementAt(E object, Object aValue, int column);

    protected abstract Object elementAt(E object, int column);

    protected static Vector convertToVector(Object[] anArray) {
        if (anArray == null) {
            return null;
        }
        Vector v = new Vector(anArray.length);
        for (int i = 0; i < anArray.length; i++) {
            v.addElement(anArray[i]);
        }
        return v;
    }

    public void update(List dataVector) {
        this.dataList = nonNullList(dataVector);
        fireTableDataChanged();
    }
} 
