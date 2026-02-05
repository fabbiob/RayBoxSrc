package it.RayBoxData.Device;

import java.util.HashMap;

public interface device {
	
	/*
	 * definizione tags
	 */
	public void defineTags( HashMap< String, String > tags );
	
	/*
	 * connessione al device
	 */
	public void connect();
	
	/*
	 * device connesso
	 */
	public boolean isConnect();
	
	/*
	 * lettura dei tag
	 */
	public void dispense();
	
	/*
	 * tempo di update 
	 */
	public int getUpdateTime();
	
	/*
	 * restituisce il valore del tag
	 */
	public Object getTagValue( String TagName );
	
	/*
	 * Scrittura valore tag
	 */
	public void setTagValue( String TagName, Object value );
	
	/*
	 * impostazione parametri
	 */
	public void setParams( Object params );
	
	/*
	 * attiva il Device
	 */
	public void activateDevice();
	
	/*
	 * disattiva il Device
	 */
	public void deactivateDevice();
	
	/*
	 * ritorna lo stato delle connessione
	 */
	public boolean getErrorStatus();
	
	/*
	 * ritorna il codice di errore
	 */
	public int getErrorCode();
	
	/*
	 * ritorna il messaggio di errore
	 */
	public String getErrorMsg();
	
	/*
	 * ritorna il bit di dispense done
	 */
	public boolean getDispenseDone();
	
	/*
	 * disattiva il Device
	 */
	public boolean isActive();
	
	/*
	 * chisura connessione
	 */
	public void close();
	
}
