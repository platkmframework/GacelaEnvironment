/*
 * Copyright 2015 Gacela Environment, Inc. All rights reserved.
 * Gacela Environment PROPRIETARY/CONFIDENTIAL. Use is subject to license terms.
 */

package com.gacelaenvironment.graphics.util;

import com.gacelaenvironment.utils.image.ImageHelper;
import com.gacelaenvironment.graphics.ui.diagram.DiagramDrawingPanelI;
import com.gacelaenvironment.utils.CustomExternalAction;
import com.gacelaenvironment.utils.ExternalAction;
import javax.swing.*;
import javax.swing.plaf.basic.BasicButtonUI;
import java.awt.*;
import java.awt.event.*;
import javax.swing.plaf.ColorUIResource;
 
public abstract class ButtonTabComponent<E> extends JPanel implements  RefreshDiagramOperation{
    private ImageIcon closerImage = ImageHelper.loadImage("/com/gacelaenvironment/utils/image/icons/closer.gif");
    private ImageIcon closerRolloverImage = ImageHelper.loadImage("/com/gacelaenvironment/utils/image/icons/closer_rollover.gif");
    private ImageIcon closerPressedImage = ImageHelper.loadImage("/com/gacelaenvironment/utils/image/icons/closer_pressed.gif");
        
    //private final JTabbedPane pane;
    public JLabel label = null;
    private JButton closeButton = null;
    private JTabbedPane tabbedPane = null;
    //private int tabIndex = -1;
    
    public String diagramPanelId = null;
    private ExternalAction closeAction = null;
    private CustomExternalAction focusAction = null;

    protected DiagramDrawingPanelI<E> diagramDrawingPanel;

    public ButtonTabComponent(final JTabbedPane pane,String pdiagramPanelId) {
        //unset default FlowLayout' gaps
        super(new FlowLayout(FlowLayout.LEFT, 0, 0));
        if (pane == null) {
            throw new NullPointerException("TabbedPane is null");
        } 
        this.tabbedPane = pane;
        //this.tabIndex = pane.indexOfTabComponent(ButtonTabComponent.this);
        this.diagramPanelId = pdiagramPanelId;
        
        setOpaque(false);
        setBorder(BorderFactory.createEmptyBorder(1, 0, 0, 0));
        
        
        //make JLabel read titles from JTabbedPane
        label = new JLabel() {
            @Override
            public String getText() {
                int i = pane.indexOfTabComponent(ButtonTabComponent.this);
                if (i != -1) {
                    return tabbedPane.getTitleAt(i);
                }
                return null;
            }
            
            @Override
            public Icon getIcon() {
                int i = pane.indexOfTabComponent(ButtonTabComponent.this);
                if (i != -1) {
                    return tabbedPane.getIconAt(i);
                }
                return null;
            }
            
            
        
        };
        
        label.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int i = pane.indexOfTabComponent(ButtonTabComponent.this);
                if (i != -1) {
                    pane.getModel().setSelectedIndex(i);
                    refrescarVisor();
                    if(focusAction!=null){
                        focusAction.execute(diagramDrawingPanel);
                    }
                }
            }
        
        
        });
        //add more space between the label and the button
        label.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 5));
       
         //tab button
        closeButton = new TabButton();
        
        add(label);
        add(closeButton);
        
        //add more space to the top of the component
        setBorder(BorderFactory.createEmptyBorder(2, 0, 0, 0));
    }

    

    private class TabButton extends JButton implements ActionListener{
        public TabButton() {
            setIcon(closerImage);
            setRolloverIcon(closerRolloverImage);
            setPressedIcon(closerPressedImage);
            setBorderPainted(false);
            setBorder(BorderFactory.createEmptyBorder());
            setFocusPainted(false);
            setRolloverEnabled(true);
            setOpaque(false);
            setContentAreaFilled(false);
            setPreferredSize(new Dimension(closerImage.getIconWidth(), closerImage.getIconHeight()));
            setSize(new Dimension(closerImage.getIconWidth(), closerImage.getIconHeight()));
            setToolTipText("close this tab");
            //No need to be focusable
            setFocusable(false);
             //Make the button looks the same for all Laf's
            setUI(new BasicButtonUI());
            //we use the same listener for all buttons
            addMouseListener(buttonMouseListener);
            //Close the proper tab by clicking the button
            addActionListener(this);
            
          }

        @Override
        public void actionPerformed(ActionEvent e) {
            closePanel();
        }
        
        public void closePanel(){
            int i = tabbedPane.indexOfTabComponent(ButtonTabComponent.this);
            if (i != -1){
                removeShapes(); 
                accionClosePanel(i);
                
                //verificar que no haya ningun tab abierto
                //para inhabilitar la botonera
                //if(pane.getTabCount()==0 && externalAction!=null){
                if(closeAction!=null){
                    closeAction.execute();
                }
                
                 
            }             
            
        }

        //we don't want to update UI for this button
        @Override
        public void updateUI() {
        }

    }

    private final MouseListener buttonMouseListener = new MouseAdapter() {
        @Override
        public void mouseEntered(MouseEvent e) {
            Component component = e.getComponent();
            if (component instanceof AbstractButton) {
                AbstractButton button = (AbstractButton) component;
                button.setBorderPainted(true);
            }
        }

        @Override
        public void mouseExited(MouseEvent e) {
            Component component = e.getComponent();
            if (component instanceof AbstractButton) {
                AbstractButton button = (AbstractButton) component;
                button.setBorderPainted(false);
            }
        } 
  
        
    };
 
    
    public void accionClosePanel(int i){ 
        tabbedPane.remove(i);    
    }
 
    public void setCloseAction(ExternalAction externalAction) {
        this.closeAction = externalAction;
    }

 
     public void setFocusAction(CustomExternalAction focusAction) {
        this.focusAction = focusAction;
    }    
    protected abstract void refrescarVisor();
    
    @Override
    public void paint(Graphics g) {
            int i = tabbedPane.indexOfTabComponent(ButtonTabComponent.this);
            if (tabbedPane != null && label != null && i >= 0 && i < tabbedPane.getTabCount()) {
                if (tabbedPane.getSelectedIndex() == i && tabbedPane.getForegroundAt(i) instanceof ColorUIResource) {
                    Color c = UIManager.getColor("TabbedPane.selectedForeground");
                    if (c != null) {
                        label.setForeground(c);
                        
                    } else {
                        label.setForeground(tabbedPane.getForegroundAt(i));
                    }
                    
                   
                } else {
                    label.setForeground(tabbedPane.getForegroundAt(i));
                }
            }
            super.paint(g);
        }

    public String getDiagramPanelId() {
        return diagramPanelId;
    }

    public void setDiagramPanelId(String diagramPanelId) {
        this.diagramPanelId = diagramPanelId;
    }

    
    
}


