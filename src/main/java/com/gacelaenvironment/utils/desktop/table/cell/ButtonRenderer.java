/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.gacelaenvironment.utils.desktop.table.cell;

import java.awt.Component;
import javax.swing.JButton;
import javax.swing.JTable;
import javax.swing.UIManager;
import javax.swing.table.TableCellRenderer;

/**
 *
 * @author Eduardo IT
 */
public class ButtonRenderer extends JButton implements TableCellRenderer {

    
  private int particularRow = -1;
  
  public ButtonRenderer(int particularRow) {
      this();
      this.particularRow = particularRow;      
  }
  
  public ButtonRenderer() {
    setOpaque(true);
  }

    @Override
    public Component getTableCellRendererComponent(JTable table, Object value,
                                    boolean isSelected, boolean hasFocus, int row, int column) {
   
        if(particularRow == -1 ||  particularRow ==  row )
        {      
      
            if (isSelected) 
            {
                setForeground(table.getSelectionForeground());
                setBackground(table.getSelectionBackground());
            } else 
            {
                setForeground(table.getForeground());
                setBackground(UIManager.getColor("Button.background"));
            }
            setText((value == null) ? "" : value.toString());
            
        }
        
        
    return this;
  }
}
