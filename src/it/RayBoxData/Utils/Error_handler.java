package it.RayBoxData.Utils;

import java.io.BufferedInputStream;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.logging.FileHandler;
import java.util.logging.Handler;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.logging.SimpleFormatter;

import java.util.Properties;

import javax.swing.JOptionPane;

/*
 * classe che gestissce gli errori e crea un file di login
 */
public class Error_handler {
	private static boolean taskOk = true;
	
	public static void handler(String errorMsg, int errorLevel, StackTraceElement ste[], boolean messageDialog)
	{
		/*
		 * crazione file di log
		 */

		Logger logger = Logger.getLogger("error");
		FileHandler fh = null;
		try {
            logger.setUseParentHandlers(false); 
            
            // Rimuove eventuali ConsoleHandler già presenti
            for (Handler h : logger.getHandlers()) {
                logger.removeHandler(h);
            }
            
			fh = new FileHandler("log" + File.separator + "error.log", true);
			fh.setFormatter(new SimpleFormatter());
			fh.setLevel(Level.INFO);
			
			logger.addHandler(fh);
			logger.setLevel(Level.INFO);
			
		} catch (SecurityException | IOException e1) {
			
			e1.printStackTrace();
			
		}
		
		if (fh != null) {

			/*
			 * vengono loggati gli errori
			 */
			String logTxt = errorMsg + ": ";
			if (ste != null) {
				
				for (int i=0;i<ste.length;i++) {
					
					logTxt += ste[i].toString() + "\n";
					
				}
				
			}
			
			logger.info(logTxt);
			fh.close();
		}
		
		/*
		 * creazione del messaggio di errore
		 */
		if (messageDialog)
		{
			int messageType = 0;
			
			switch (errorLevel)
			{
			case 0:
				messageType = JOptionPane.ERROR_MESSAGE;
				break;
			case 1:
				messageType = JOptionPane.WARNING_MESSAGE;
				break;
			case 2:
				messageType = JOptionPane.INFORMATION_MESSAGE;
				break;
			}
			
			JOptionPane.showMessageDialog(null,
					errorMsg,
				    "Error",
				    messageType);
		}
		
		logger = null;
		
		if (errorLevel == 0)
		{
			taskOk = false;
		}
	}
	
	public static boolean getTask()
	{
		return taskOk;
	}
	
	public static void setTask()
	{
		taskOk = true;
	}
}
