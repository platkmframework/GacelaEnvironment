/**
 * Ejemplo de uso de JavaHelp. 6 Oct 2007
 * 
 * Una aplicaci�n tonta con dos ventanas y un men�. En ella se puede ver la 
 * ayuda de JavaHelp pulsando el item de menu adecuado o la tecla F1.
 * Sirve como basico ejemplo de uso de JavaHelp.
 * 
 *  @author Chuidiang
 */
package com.gacelaenvironment.utils.help;

import java.awt.Component;
import java.net.URL;

import java.util.logging.Level;
import java.util.logging.Logger;
import javax.help.HelpBroker;
import javax.help.HelpSet;


public class GacelaEnvHelpManager {
	private URL hsURL;
        private HelpSet helpset;
	private static HelpBroker helpBroker;
        private static GacelaEnvHelpManager javaHelp;
	/**
	 * Crea las ventanas, pone la ayuda y visualiza la ventana principal.
	 */
	public GacelaEnvHelpManager() {
		
            try {
                //File fichero = new File(this.getClass().getResource("/resources/help_set.hs"));
		//URL hsURL = fichero.toURI().toURL();
                URL hsURL = this.getClass().getResource("/com/gacelaenvironment/utils/help/resources/es/help_set.hs");
                // Crea el HelpSet y el HelpBroker
                helpset = new HelpSet(null, hsURL);
                helpBroker = helpset.createHelpBroker();
            } catch (Exception ex) {
                Logger.getLogger("gacelaEnvironmentCaseToolErrors").log(Level.SEVERE, null, ex);
            }
	
            //hb.enableHelpOnButton(itemAyuda, "aplicacion", helpset);
	   //	hb.enableHelpKey(principal.getContentPane(), "ventana_principal",helpset);
	  //	hb.enableHelpKey(secundaria.getContentPane(), "ventana_secundaria",helpset);	
	}

    public HelpSet getHelpset() {
        return helpset;
    }
        
    public HelpBroker getHelpBroker() {
        return helpBroker;
    }
    
    public void createHelpBroker(){
         helpBroker = helpset.createHelpBroker();
    }
    
    public void activateHelpOnButton(Component cmp, String str){
         helpBroker.enableHelpOnButton(cmp, str, helpset);
        
    }
    
    public void activateHelpKey(Component cmp, String str){
        helpBroker.enableHelpKey(cmp, str, helpset);
        
    }

    public static GacelaEnvHelpManager getInstance() {

        if (javaHelp == null) {
            javaHelp = new GacelaEnvHelpManager();
        }
         

        return javaHelp;
    }
	

}
