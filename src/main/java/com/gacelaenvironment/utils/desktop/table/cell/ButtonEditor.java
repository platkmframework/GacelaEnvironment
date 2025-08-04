/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.gacelaenvironment.utils.desktop.table.cell;

import java.awt.Component;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.DefaultCellEditor;
import javax.swing.JButton; 
import javax.swing.JTable;
import javax.swing.JTextField;

/**
 *
 * @author Eduardo IT
 */
public abstract class ButtonEditor extends DefaultCellEditor {
  protected JButton button;
 
  private int row = 0;
//  private String label;
//
//  private boolean isPushed;
  
  private int particularRow = -1;
  
  
  public ButtonEditor(int particularRow)
  {
      this();
      this.particularRow = particularRow;
  }

    public ButtonEditor()
    {
        super(new JTextField());
        button = new JButton();
        button.setOpaque(true);
        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
              fireEditingStopped(); 
              buttonActionPerformed(row, e);

            } 
  
        });        
    }
    
    protected abstract  void buttonActionPerformed(int row, ActionEvent e);    
  
  

  @Override
  public Component getTableCellEditorComponent(JTable table, Object value,
      boolean isSelected, int row, int column) {
    
    
        if(particularRow == -1 ||  particularRow ==  row )
        {
            
            if (isSelected) {
              button.setForeground(table.getSelectionForeground());
              button.setBackground(table.getSelectionBackground());
            } else {
              button.setForeground(table.getForeground());
              button.setBackground(table.getBackground());
            }
            this.row = row;
            //    label = (value == null) ? "" : value.toString();
            //    button.setText(label);
            //    isPushed = true;
            return button;            
        
        }else{
            return super.getTableCellEditorComponent(table, value, isSelected, row, column);
        }
      

  }
//
//  @Override
//  public Object getCellEditorValue() {
//    if (isPushed) {
//      // 
//      // 
//      JOptionPane.showMessageDialog(button, label + ": Ouch!");
//      // System.out.println(label + ": Ouch!");
//    }
//    isPushed = false;
//    return new String(label);
//  }
//
//  public boolean stopCellEditing() {
//    isPushed = false;
//    return super.stopCellEditing();
//  }
//
//  protected void fireEditingStopped() {
//    super.fireEditingStopped();
//  }
}