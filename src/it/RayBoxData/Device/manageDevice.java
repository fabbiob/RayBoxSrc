package it.RayBoxData.Device;

import java.io.File;
import java.util.HashMap;
import java.util.Set;
import it.RayBoxData.P4J_S7.P4J_S7Device;
import it.RayBoxData.HTTP.HTTP_Device;
import it.RayBoxData.CSV.CSV_Device;
import it.RayBoxData.DB_DEV.DB_Device;
import it.RayBoxData.Utils.MyProperties;

public class manageDevice implements Runnable {
	private File prpsFolder         = new File("config/DEVICES/");
	private MyProperties devicePrps = null;
	private device[] Devs           = new device[255];
	private boolean threadActive    = true;
	private HashMap< String, manageDevice > devThreads = new HashMap< String, manageDevice >();
	private device thisDev;
	
	public manageDevice( device actDev ) {
		
		thisDev = actDev;
		
	}
	
	public manageDevice() {
		HashMap< String, String > tags = new HashMap< String, String >();
		Object[] objIn = new Object[10];
		int devIndex = 0;
		boolean lounchThread = false;
		
		/*
		 * lettura della cartella contenente i file di configurazione DEVICES
		 */
		if ( prpsFolder.exists() ) {
			
			/*
			 * lettura directori devices
			 */
			for ( final File dirEntry : prpsFolder.listFiles() ) {
				String dirName = dirEntry.getName();
				
				if ( dirEntry.isDirectory() ) {
					File devDir = new File( prpsFolder+ File.separator + dirName );
				    
					/*
					 * lettira file di configurazione
					 */
					for ( final File fileEntry : devDir.listFiles() ) {
						
						String fileName = fileEntry.getName();
						
						if ( fileEntry.isFile() && fileName.endsWith( ".properties" ) ) {
							String DeviceName = fileName.replace( ".properties", "" );
						    
							/*
							 * selezione tipo di device
							 */
							switch ( dirName ) {
							case "P4J_S7":
								tags = new HashMap< String, String >();
								
								devicePrps = new MyProperties( "config/DEVICES/P4J_S7/" + fileEntry.getName() );
								
								/*
								 * parametri di connessione al PLC
								 */
								String P4J_host    = devicePrps.getString( "conn.host" );
								int P4J_Rack       = devicePrps.getInt( "conn.rack" );
								int P4J_Slot       = devicePrps.getInt( "conn.slot" );
								int P4J_UpdateTime = devicePrps.getInt( "conn.updateTime" );
								
								/*
								 * lettura file di configurazione TAGS
								 */
								Set<Object> P4J_allTags = devicePrps.getAllKeys();
								
								for ( Object tag : P4J_allTags ) {
									
									if ( tag.toString().startsWith( "tag." ) ) {
										
							    		String tagName = tag.toString().replace("tag.", "");
							    		String tagStrValue = devicePrps.getString( tag.toString() );
										
										tags.put( tagName, tagStrValue );
									
									}
									
								}
								
								/*
								 * Creazione classe S7
								 */
								objIn[0] = P4J_host;
								objIn[1] = P4J_Rack;
								objIn[2] = P4J_Slot;
								objIn[3] = P4J_UpdateTime;
								
								/*
								 * creazione classe
								 */
								Devs[devIndex] = new P4J_S7Device( objIn );
								
								lounchThread = true;
								
								break;
							case "HTTP":
								tags = new HashMap< String, String >();
								
								devicePrps = new MyProperties( "config/DEVICES/HTTP/" + fileEntry.getName() );
								
								/*
								 * lettura file di configurazione TAGS
								 */
								Set<Object> HTTP_Param = devicePrps.getAllKeys();
								
								/*
								 * creazione classe
								 */
								objIn[0] = devicePrps.getString( "conn.machineIp" );
								objIn[1] = devicePrps.getString( "conn.machinePort" );
								objIn[2] = devicePrps.getString( "conn.token" );
								objIn[3] = devicePrps.getString( "conn.secret" );
								objIn[4] = devicePrps.getInt( "conn.updateTime" );
								objIn[5] = devicePrps.getString( "conn.apiReq" );
								objIn[6] = devicePrps.getString( "conn.mediaType" );
								objIn[7] = devicePrps.getString( "conn.method" );
								
								Devs[devIndex] = new HTTP_Device( objIn );
								
								lounchThread = true;
								
								break;
								
							case "CSV":
								tags = new HashMap< String, String >();
								
								devicePrps = new MyProperties( "config/DEVICES/CSV/" + fileEntry.getName() );
								
								/*
								 * lettura file di configurazione TAGS
								 */
								Set<Object> CSV_Param = devicePrps.getAllKeys();
								
								/*
								 * lettura file di configurazione TAGS
								 */
								Set<Object> CSV_allTags = devicePrps.getAllKeys();
								
								for ( Object tag : CSV_allTags ) {
									
									if ( tag.toString().startsWith( "tag." ) ) {
										
							    		String tagName = tag.toString().replace("tag.", "");
							    		String tagStrValue = devicePrps.getString( tag.toString() );
										
										tags.put( tagName, tagStrValue );
									
									}
									
								}
								
								/*
								 * creazione classe
								 */
								objIn[0] = devicePrps.getString( "param.dirCSV" );
								objIn[1] = devicePrps.getInt( "param.updateTime" );
								
								Devs[devIndex] = new CSV_Device( objIn );
								
								lounchThread = true;
								
								break;
								
							case "DB_DEV":
								tags = new HashMap< String, String >();
								
								devicePrps = new MyProperties( "config/DEVICES/DB_DEV/" + fileEntry.getName() );
								
								/*
								 * lettura file di configurazione TAGS
								 */
								Set<Object> DB_DEV_Param = devicePrps.getAllKeys();
								
								/*
								 * lettura file di configurazione TAGS
								 */
								Set<Object> DB_DEV_allTags = devicePrps.getAllKeys();
								
								for ( Object tag : DB_DEV_allTags ) {
									
									if ( tag.toString().startsWith( "tag." ) ) {
										
							    		String tagName = tag.toString().replace("tag.", "");
							    		String tagStrValue = devicePrps.getString( tag.toString() );
										
										tags.put( tagName, tagStrValue );
									
									}
									
								}
								
								/*
								 * creazione classe
								 */
								objIn[0] = devicePrps.getString( "param.JDBC_DRIVER" );
								objIn[1] = devicePrps.getString( "param.DB_URL" );
								objIn[2] = devicePrps.getString( "param.User" );
								objIn[3] = devicePrps.getString( "param.Password" );
								objIn[4] = devicePrps.getString( "param.updateTime" );
								
								Devs[devIndex] = new DB_Device( objIn );
								
								lounchThread = true;
								
								break;
								
							}
							
							/*
							 * lancio thread
							 */
							if ( lounchThread ) {
								
								/*
								 * creazione classe
								 */
								Devs[devIndex].defineTags( tags );
								
								/*
								 * lancio del thread per la gestione del device
								 */ 
								devThreads.put( dirName + "." + DeviceName, new manageDevice( Devs[devIndex] ) );
								new Thread( devThreads.get( dirName + "."  + DeviceName ) ).start();
								
							    devIndex++;
							    
							    lounchThread = false;
							    

						    
							}
							
						}
						
					}
					
				}
				
			}
			
		}
		
	}

	/*
	 * lettura valore tag
	 */
	public Object getTagValue( String devTipe, String devName, String tagName) {
		
		if ( devThreads != null && devThreads.get( devTipe + "."  + devName ) != null && devThreads.get( devTipe + "."  + devName ).thisDev != null ) {
			
			return devThreads.get( devTipe + "."  + devName ).thisDev.getTagValue( tagName );
		
		} else {
			
			return null;
			
		}
		
	}
	
	/*
	 * scrittura valora tag
	 */
	public void setTagValue( String devTipe, String devName, String tagName, Object tagValue) {
		 
		devThreads.get( devTipe + "." + devName ).thisDev.setTagValue( tagName, tagValue );
				
	}
	
	/*
	 * impostazione parametri
	 */
	public void setParams( String devTipe, String devName, Object params) {
		 
		devThreads.get( devTipe + "." + devName ).thisDev.setParams( params );
				
	}
	
	/*
	 * Attiva comunicazione con il DEVICE
	 */
	public void activateDevice( String devTipe, String devName ) {
		 
		devThreads.get( devTipe + "." + devName ).thisDev.activateDevice( );
				
	}
	
	/*
	 * Disattiva comunicazione con il DEVICE
	 */
	public void deactivateDevice( String devTipe, String devName ) {
		 
		devThreads.get( devTipe + "." + devName ).thisDev.deactivateDevice( );
				
	}
	
	/*
	 * DEVICE ATTIVO
	 */
	public boolean isActive( String devTipe, String devName ) {
		 
		return devThreads.get( devTipe + "." + devName ).thisDev.isActive( );
				
	}
	
	/*
	 * Ritorna lo stato delle connessione
	 */
	public boolean getErrorStatus( String devTipe, String devName ) {
		 
		return devThreads.get( devTipe + "." + devName ).thisDev.getErrorStatus();
				
	}
	
	/*
	 * Ritorna il messaggio delle connessione
	 */
	public String getErrorMsg( String devTipe, String devName ) {
		 
		return devThreads.get( devTipe + "." + devName ).thisDev.getErrorMsg();
				
	}
	
	/*
	 * Ritorna il codice errore delle connessione
	 */
	public int getErrorCode( String devTipe, String devName ) {
		 
		return devThreads.get( devTipe + "." + devName ).thisDev.getErrorCode();
				
	}
	
	/*
	 * Ritorna il codice errore delle connessione
	 */
	public boolean getDispenseDone( String devTipe, String devName ) {
		 
		return devThreads.get( devTipe + "." + devName ).thisDev.getDispenseDone();
				
	}
	
	/*
	 * forza aggiornamento tags
	 */
	public void forceDispense( String devTipe, String devName ) {
		 
		devThreads.get( devTipe + "." + devName ).thisDev.dispense();
				
	}
	
	@Override
	public void run() {
		
		/*
		 * avvio loop infinito
		 */  
		while ( threadActive ) {
			
			/*
			 * tentativo di connessione
			 */
			while ( !thisDev.isConnect() ) {
				
				thisDev.connect();
				
				/*
				 * attesa
				 */
				try {
					Thread.sleep(3000);
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
				
			}
			
			/*
			 * lettura valori
			 */
			thisDev.dispense();
			
			/*
			 * tempo di update
			 */		
			try {
				
				Thread.sleep(  thisDev.getUpdateTime() );
//				 synchronized(this) {
//					 
//					 int t = thisDev.getUpdateTime();
//					 
//					 this.wait( t );
//				 }
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
			
		}
		
	}

}