/*
 * Copyright 2015 Gacela Environment, Inc. All rights reserved.
 * Gacela Environment PROPRIETARY/CONFIDENTIAL. Use is subject to license terms.
 */


package com.gacelaenvironment.utils.print;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.awt.print.PageFormat;
import java.awt.print.Printable;
import java.awt.print.PrinterException;
import javax.swing.JPanel;

/**
 *
 * @author Eduardo IT
 */
public class ImagePrintable  extends JPanel implements Printable
{
  public BufferedImage m_bi = null;

  public int m_maxNumPage = 1;

  // Unchanged code from section 13.4
    private Color gradientBackgroundColor1 = new Color(222, 233, 238);
    private Color gradientBackgroundColor2 = new Color(245, 250, 251);
    
    @Override
  public int print(Graphics pg, PageFormat pageFormat,
   int pageIndex) throws PrinterException { 
    if (pageIndex >= m_maxNumPage || m_bi == null)
      return NO_SUCH_PAGE;

    pg.translate((int)pageFormat.getImageableX(), 
      (int)pageFormat.getImageableY());
    int wPage = (int)pageFormat.getImageableWidth();
    int hPage = (int)pageFormat.getImageableHeight();

    int w = m_bi.getWidth(this);
    int h = m_bi.getHeight(this);
    if (w == 0 || h == 0)
      return NO_SUCH_PAGE;
    int nCol = Math.max((int)Math.ceil((double)w/wPage), 1);
      int nRow = Math.max((int)Math.ceil((double)h/hPage), 1);
    m_maxNumPage = nCol*nRow;

    int iCol = pageIndex % nCol;
    int iRow = pageIndex / nCol;
    int x = iCol*wPage;
    int y = iRow*hPage;
    int wImage = Math.min(wPage, w-x);
    int hImage = Math.min(hPage, h-y);

   pg.drawImage(m_bi, 0, 0, wImage, hImage, x, y, x+wImage, y+hImage, this);
//   ((Graphics2D)pg).setPaint(new GradientPaint(0.0f, 0.0f, gradientBackgroundColor1,
//                (int)pageFormat.getWidth(), (int)pageFormat.getHeight(), gradientBackgroundColor1));
    
    System.gc();
    
        
    return PAGE_EXISTS;
  }
  
}