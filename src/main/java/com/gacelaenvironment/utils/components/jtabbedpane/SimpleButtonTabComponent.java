/*
 * Copyright 2015 Gacela Environment, Inc. All rights reserved.
 * Gacela Environment PROPRIETARY/CONFIDENTIAL. Use is subject to license terms.
 */



package com.gacelaenvironment.utils.components.jtabbedpane;

import com.gacelaenvironment.utils.image.ImageHelper;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Graphics;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import javax.swing.AbstractButton;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTabbedPane;
import javax.swing.UIManager;
import javax.swing.plaf.basic.BasicButtonUI;
import javax.swing.plaf.ColorUIResource;

/**
 * Component to be used as tabComponent;
 * Contains a JLabel to show the text and 
 * a JButton to close the tab it belongs to 
 */ 
public class SimpleButtonTabComponent extends JPanel {
    private ImageIcon closerImage = ImageHelper.loadImage("/com/gacelaenvironment/utils/image/icons/closer.gif");
    private ImageIcon closerRolloverImage = ImageHelper.loadImage("/com/gacelaenvironment/utils/image/icons/closer_rollover.gif");
    private ImageIcon closerPressedImage = ImageHelper.loadImage("/com/gacelaenvironment/utils/image/icons/closer_pressed.gif");
    private final JTabbedPane pane;
    public JLabel label = null;
    private JButton closeButton = null;
	private String id = null;
	


    public SimpleButtonTabComponent(final JTabbedPane pane) {
        //unset default FlowLayout' gaps
        super(new FlowLayout(FlowLayout.LEFT, 0, 0));
        if (pane == null) {
            throw new NullPointerException("TabbedPane is null");
        }
        this.pane = pane; 
        setOpaque(false);
        
        //make JLabel read titles from JTabbedPane
        label = new JLabel() {
            @Override
            public String getText() {
                int i = pane.indexOfTabComponent(SimpleButtonTabComponent.this);
                if (i != -1) {
                    return pane.getTitleAt(i);
                }
                return null;
            }
        };
        
        //add more space between the label and the button
        label.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 5));
        //tab button
        closeButton = new TabButton();
        add(label);
        add(closeButton);
        //add more space to the top of the component
        setBorder(BorderFactory.createEmptyBorder(2, 0, 0, 0));
    }

    
    /**
     * 
     * @param pane
     * @param id 
     */
    public SimpleButtonTabComponent(final JTabbedPane pane, String id) {
        this(pane);        
        this.id=id;
    }
    
    
    
    private class TabButton extends JButton implements ActionListener {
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
            int i = pane.indexOfTabComponent(SimpleButtonTabComponent.this);
            if (i != -1) {
                pane.remove(i);
            }
        }

        //we don't want to update UI for this button
        @Override
        public void updateUI() {
        }

       
    }

    private final static MouseListener buttonMouseListener = new MouseAdapter() {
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
    
    @Override
     public void paint(Graphics g) {
            int i = pane.indexOfTabComponent(SimpleButtonTabComponent.this);
            if (pane != null && label != null && i >= 0 && i < pane.getTabCount()) {
                if (pane.getSelectedIndex() == i && pane.getForegroundAt(i) instanceof ColorUIResource) {
                    Color c = UIManager.getColor("TabbedPane.selectedForeground");
                    if (c != null) {
                        label.setForeground(c);
                        
                    } else {
                        label.setForeground(pane.getForegroundAt(i));
                    }
                    
                   
                } else {
                    label.setForeground(pane.getForegroundAt(i));
                }
            }
            super.paint(g);
        }
		
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }
			
}


