/*
 * Copyright 2015 Gacela Environment, Inc. All rights reserved.
 * Gacela Environment PROPRIETARY/CONFIDENTIAL. Use is subject to license terms.
 */


package com.gacelaenvironment.utils.print;
 
import java.awt.Component;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.geom.Rectangle2D;
import java.awt.print.PageFormat;
import java.awt.print.Printable;
import java.awt.print.PrinterException;
import java.awt.print.PrinterJob;
import java.util.List;
import javax.swing.RepaintManager;
 

public class PrintUtilities implements Printable {
    
  double scale = 1.0;  
  private Component componentToBePrinted;

  public static void printComponent(Component c) {
    new PrintUtilities(c).print();
  }
  
  public PrintUtilities(Component componentToBePrinted) {
    this.componentToBePrinted = componentToBePrinted;
  }
  
  public void print() {
    PrinterJob printJob = PrinterJob.getPrinterJob();
    printJob.setPrintable(this); 
    if (printJob.printDialog())
      try {
        printJob.print();
      } catch(PrinterException pe) {
        System.out.println("Error printing: " + pe);
      }
  }
  
  public static void print(Printable printable) {
    PrinterJob printJob = PrinterJob.getPrinterJob();
    printJob.setPrintable(printable); 
    if (printJob.printDialog())
      try {
        printJob.print();
      } catch(PrinterException pe) {
        System.out.println("Error printing: " + pe);
      }
  }  
  
  public static void print(List<Printable> printables) {
      
        if(printables!=null && printables.size()>0){
            PrinterJob printJob = PrinterJob.getPrinterJob();
            //printJob.setPrintable(printable); 

            for (int i = 0; i < printables.size(); i++) {
                
                try {

                    Printable printable = printables.get(i); 
                    printJob.setPrintable(printable); 
                    if (printJob.printDialog()){
                        printJob.print(); 
                    }
                } catch(Exception pe) {
                    System.out.println("Error printing: " + pe);
                }
            } 
        }

       
      
  }    

  @Override
  public int print(Graphics g, PageFormat pageFormat, int pageIndex) {
      
//    if (pageIndex > 0) {
//      return(NO_SUCH_PAGE);
//    } else {
      double rectHeightPage = pageFormat.getImageableHeight() - 25;
      double rectWidthPage = pageFormat.getImageableWidth() - 25;
      
   int pageCount = getPageCount((Graphics2D)g, pageFormat);
   if (pageIndex > pageCount) {
      return(NO_SUCH_PAGE);
    } else {
      Graphics2D g2d = (Graphics2D)g;
      //g2d.translate(pageFormat.getImageableX(), pageFormat.getImageableY());
     g2d.translate(rectWidthPage*pageIndex,  rectHeightPage*pageIndex); 
      disableDoubleBuffering(componentToBePrinted);
      componentToBePrinted.paint(g2d);
      enableDoubleBuffering(componentToBePrinted);
      return(PAGE_EXISTS);
   }
   
  }

   public int getPageCount(Graphics2D g2, PageFormat pf)
   {
          
//      Rectangle2D bounds = componentToBePrinted.getBounds();
//      scale = pf.getImageableHeight() / bounds.getHeight();
//      double width = scale * ( bounds.getWidth()+20);
//      int pages = (int) Math.ceil(width / pf.getImageableWidth());
//      return pages;
      
 
      Rectangle2D bounds = componentToBePrinted.getBounds();
      scale = pf.getImageableHeight() / bounds.getHeight();
      double width = 1 * bounds.getWidth();
      int pages = (int) Math.ceil(width / pf.getImageableWidth());
      return pages;
   }
   
  public static void disableDoubleBuffering(Component c) {
    RepaintManager currentManager = RepaintManager.currentManager(c);
    currentManager.setDoubleBufferingEnabled(false);
  }

  public static void enableDoubleBuffering(Component c) {
    RepaintManager currentManager = RepaintManager.currentManager(c);
    currentManager.setDoubleBufferingEnabled(true);
  }
}
