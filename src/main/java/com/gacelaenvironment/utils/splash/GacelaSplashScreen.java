/*
 * Copyright 2015 Gacela Environment, Inc. All rights reserved.
 * Gacela Environment PROPRIETARY/CONFIDENTIAL. Use is subject to license terms.
 */
package com.gacelaenvironment.utils.splash;

import java.awt.*;
import java.io.IOException;
import java.net.URL;

public final class GacelaSplashScreen {

   SplashScreen splash =null;
  //texto que se muestra a medida que se va cargando el screensplah
  final String[] texto = {"" ,"", "",
                          "","","","",
                          "", "", "",
                          "" ,"","",
                          ""};

  public GacelaSplashScreen() {
      try{
          
        splash = SplashScreen.getSplashScreen();
        
      }catch(Exception e){
          System.out.println(e.getMessage());
      }
  }
  
  public void setImage(URL splashURL) throws NullPointerException, IOException{
      splash.setImageURL(splashURL);
  
  }

   public void animar()
   {
      
       if (splash != null)
        { 
            Graphics2D g = splash.createGraphics();
            for(int i=1; i<texto.length; i++)
            {                       
                //se pinta texto del array
                g.setColor(new Color(155, 179, 193));//color de fondo
                g.fillRect(203, 328,280,12);//para tapar texto anterior
                g.setColor(Color.white);//color de texto 
                g.drawString("Loading "+texto[i-1]+"...", 203, 338);                
                g.setColor(new Color(255, 173, 116));//color de barra de progeso
                g.fillRect(204, 308,(i*307/texto.length), 12);//la barra de progreso
                //se pinta una linea segmentada encima de la barra verde
                float dash1[] = {2.0f};
                BasicStroke dashed = new BasicStroke(9.0f,BasicStroke.CAP_BUTT,BasicStroke.JOIN_MITER,5.0f, dash1, 0.0f);
                g.setStroke(dashed);
                g.setColor(new Color(255,108,23));//color de barra de progeso
                g.setColor(new Color(155, 179, 193));
                g.drawLine(205,314, 510, 314);                
                //se actualiza todo
                splash.update();
  try {
   Thread.sleep(321);
  } catch(InterruptedException e) { }
            }
    splash.close();
 }
       
       //una vez terminada la animación se muestra la aplicación principal
         try {
             //new miprograma().setVisible(true);
         }
 catch (Exception e) {
            System.out.println(e.getMessage());
        }
   }
   
   
   public boolean isSplashVisible(){
       return splash!= null && splash.isVisible();
   }

}

