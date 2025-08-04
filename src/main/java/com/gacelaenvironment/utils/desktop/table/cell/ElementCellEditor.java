/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.gacelaenvironment.utils.desktop.table.cell;

import com.gacelaenvironment.utils.Element;
import java.awt.Component;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import javax.swing.AbstractCellEditor;
import javax.swing.JComboBox;
import javax.swing.JTable;
import javax.swing.table.TableCellEditor;

/**
 *
 * @author Eduardo IT
 */
public class ElementCellEditor extends AbstractCellEditor
        implements TableCellEditor, ActionListener {
 
    private Element element;
    private List<Element> listElement;
     
    public ElementCellEditor(List<Element> listElement) {
        this.listElement = listElement;
    }
     
    @Override
    public Object getCellEditorValue() {
        return this.element;
    }
 
    @Override
    public Component getTableCellEditorComponent(JTable table, Object value,
            boolean isSelected, int row, int column) {
        
        if (value instanceof Element) {
            this.element = (Element) value;
        }
         
        JComboBox<Element> comboElement = new JComboBox<>();
         
        for (Element aElement : this.listElement ) {
            comboElement.addItem(aElement);
        }
         
        comboElement.setSelectedItem(this.element);
        comboElement.addActionListener(this);
         
        if (isSelected) {
            comboElement.setBackground(table.getSelectionBackground());
        } else {
            comboElement.setBackground(table.getSelectionForeground());
        }
         
        return comboElement;
    }
 
    @Override
    public void actionPerformed(ActionEvent event) {
        JComboBox<Element> comboCountry = (JComboBox<Element>) event.getSource();
        this.element = (Element) comboCountry.getSelectedItem();
    }
 
}
