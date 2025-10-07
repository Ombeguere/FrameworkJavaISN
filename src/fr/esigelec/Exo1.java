package fr.esigelec;

import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;


public class Exo1 {
	
	public static Logger logger =LogManager.getLogger (Exo1.class);
	
	public static void main(String[] args) {
		 
		 String nom = "Ousmane Mbeguere";
		 
		 logger.trace(nom);
		 logger.debug(nom);
		 logger.fatal(nom);
		 logger.error(nom);
		 logger.warn(nom);
		 logger.info(nom);
		 
		 
		 
	    }
}

