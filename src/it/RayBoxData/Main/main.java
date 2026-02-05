package it.RayBoxData.Main;

import java.awt.Color;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.ServerSocket;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.Instant;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.TimeUnit;

import javax.swing.JOptionPane;

import org.apache.commons.io.FileUtils;
import org.json.*;

import it.RayBoxData.DB.manageDB;
import it.RayBoxData.Device.manageDevice;
import it.RayBoxData.Gui.mainWindow;
import it.RayBoxData.Gui.splashScreen;
import it.RayBoxData.Utils.MyProperties;
import it.RayBoxData.Utils.listenServer;


public class main {
	private static splashScreen sc;

	public static void main(String[] args) {
		boolean               cicloRun = true;
		boolean               machinesFound = false;
		boolean               machinesTGFound = false;
		Map< String, String > params = null;
		String                adrMachine = null;
		String                appName = null;
		SimpleDateFormat      dateFormat = new SimpleDateFormat("yyyy-MM-dd");
	    Date                  now = new Date();
	    String                startDate = dateFormat.format(now);
	    String                endDate = dateFormat.format(now);
	    String                startDateDB = dateFormat.format(now) + " 00:00:00";
	    String                endDateDB = dateFormat.format(now) + " 23:59:00";
	    Date                  dateTmp = new Date();
		boolean               machineOk = true;
		Map<String,Object>    data = null;
		manageDB              mDB = null;
		MyProperties          fileP = new MyProperties( "config/File.properties" );
		int                   machineState = 0;
		int                   oldMachineState = 0;
		Instant               taskUpdStart = Instant.now();
		Instant               taskUpdEnd = Instant.now();
		boolean               taskDataUpdated = false;
		boolean               taskPushed = false;
		int                   summaryReqCode = 0;
		boolean               actSumDone = false;
		boolean               oldSumDone = false;
		boolean               summarySent = false;
		String                gasTime = "0";
		String                moveLength = "0";
		String                startRate = "0";
		String                cutRate = "0";
		String                workTime = "0";
		String                laserTime = "0";
		String                idleTime = "0";
		String                pierceCount = "0";
		String                cutLength = "0";
		ServerSocket          serverSocket = null;
		Random                random = new Random();
		Long                  rnd;
		String                PC = "";
		
		/*
		 * Verifica se il programma � gi� attiva
		 */
		try {
		    serverSocket = new ServerSocket(9998);
		} catch (IOException e) {
			
			JOptionPane.showMessageDialog(null,
					"Il programma e' gia' aperto",
				    "Info",
				    JOptionPane.INFORMATION_MESSAGE);
			
			System.exit(0);
		}
		
//		/*
//		 * verifica licenza
//		 */
//		 License license = null;
//		//License license
//		try (var reader = new LicenseReader("public.key")) {
//		    license = reader.read();
//		} catch (IOException e) {
//		    System.out.println("Error reading license file " + e);
//		}
//
//		// encode the public key into your application
//		//--KEY DIGEST START
//		byte [] digest = new byte[] {
//		(byte)0xF9,
//		(byte)0x87, (byte)0x12, (byte)0x29, (byte)0xAB, (byte)0xDC, (byte)0xDE, (byte)0x46, (byte)0x43,
//		(byte)0x68, (byte)0x9F, (byte)0x59, (byte)0xBC, (byte)0x77, (byte)0x13, (byte)0xDD, (byte)0x80,
//		(byte)0x93, (byte)0xD2, (byte)0x7B, (byte)0x50, (byte)0x09, (byte)0x50, (byte)0xA0, (byte)0x99,
//		(byte)0xFC, (byte)0x5E, (byte)0xF5, (byte)0x64, (byte)0xEA, (byte)0x40, (byte)0xE5, (byte)0x31,
//		(byte)0x04, (byte)0x50, (byte)0xCB, (byte)0x22, (byte)0x9D, (byte)0x81, (byte)0x0F, (byte)0x1B,
//		(byte)0x2F, (byte)0x44, (byte)0x9B, (byte)0x34, (byte)0x7C, (byte)0x7C, (byte)0xA5, (byte)0x5D,
//		(byte)0x21, (byte)0x22, (byte)0x18, (byte)0x73, (byte)0xF3, (byte)0x57, (byte)0x5C, (byte)0x44,
//		(byte)0x44, (byte)0xC3, (byte)0xA7, (byte)0xA3, (byte)0x02, (byte)0x0A, (byte)0x45,
//		};
//		//---KEY DIGEST END
//		//--KEY START
//		byte [] keyL = new byte[] {
//		(byte)0x52,
//		(byte)0x53, (byte)0x41, (byte)0x00, (byte)0x30, (byte)0x81, (byte)0x9F, (byte)0x30, (byte)0x0D,
//		(byte)0x06, (byte)0x09, (byte)0x2A, (byte)0x86, (byte)0x48, (byte)0x86, (byte)0xF7, (byte)0x0D,
//		(byte)0x01, (byte)0x01, (byte)0x01, (byte)0x05, (byte)0x00, (byte)0x03, (byte)0x81, (byte)0x8D,
//		(byte)0x00, (byte)0x30, (byte)0x81, (byte)0x89, (byte)0x02, (byte)0x81, (byte)0x81, (byte)0x00,
//		(byte)0x85, (byte)0x73, (byte)0x62, (byte)0xAD, (byte)0xEB, (byte)0xA9, (byte)0x29, (byte)0x05,
//		(byte)0xB2, (byte)0x6C, (byte)0x3F, (byte)0xBE, (byte)0xE8, (byte)0xC3, (byte)0xD0, (byte)0xCC,
//		(byte)0x4D, (byte)0x28, (byte)0x7E, (byte)0x24, (byte)0x91, (byte)0x0A, (byte)0xDB, (byte)0xA5,
//		(byte)0x07, (byte)0x03, (byte)0xF1, (byte)0xB6, (byte)0xAB, (byte)0x37, (byte)0x4F, (byte)0x17,
//		(byte)0xE6, (byte)0xD1, (byte)0xBF, (byte)0x36, (byte)0x12, (byte)0x82, (byte)0x99, (byte)0xBA,
//		(byte)0xB2, (byte)0x37, (byte)0x97, (byte)0x47, (byte)0x9E, (byte)0x68, (byte)0x63, (byte)0xB5,
//		(byte)0xD8, (byte)0xF4, (byte)0x03, (byte)0xFD, (byte)0x04, (byte)0xEE, (byte)0xBD, (byte)0x18,
//		(byte)0xDC, (byte)0x3D, (byte)0x71, (byte)0x26, (byte)0xBB, (byte)0xE8, (byte)0xDE, (byte)0xC1,
//		(byte)0x24, (byte)0x8D, (byte)0x17, (byte)0x09, (byte)0x3D, (byte)0x23, (byte)0xE5, (byte)0xBF,
//		(byte)0xF7, (byte)0x02, (byte)0x83, (byte)0x78, (byte)0x41, (byte)0x88, (byte)0x01, (byte)0x8B,
//		(byte)0xA5, (byte)0xE0, (byte)0x16, (byte)0x74, (byte)0x08, (byte)0x0D, (byte)0xEA, (byte)0xD5,
//		(byte)0xEB, (byte)0x96, (byte)0x21, (byte)0x63, (byte)0x8C, (byte)0x8B, (byte)0xB6, (byte)0x44,
//		(byte)0x06, (byte)0xB5, (byte)0x95, (byte)0x8C, (byte)0xDA, (byte)0x96, (byte)0xF5, (byte)0xAA,
//		(byte)0x9E, (byte)0xFB, (byte)0x9B, (byte)0x75, (byte)0xEC, (byte)0x8C, (byte)0xE8, (byte)0xA7,
//		(byte)0x0C, (byte)0xA0, (byte)0xB1, (byte)0x08, (byte)0xA6, (byte)0x08, (byte)0x87, (byte)0x8D,
//		(byte)0x09, (byte)0xBC, (byte)0xEA, (byte)0x16, (byte)0xBE, (byte)0x40, (byte)0x13, (byte)0xA7,
//		(byte)0x02, (byte)0x03, (byte)0x01, (byte)0x00, (byte)0x01,
//		};
//		//---KEY END
//		// check that the license is signed properly
//		if(  license == null || !license.isOK( keyL ) ) {
//			
//			System.exit(0);
//			
//		}
//		// get a feature and from the feature type specific data, like date, int, long, String...
//		Date birthday = license.get("bd").getDate();
		
		/*
		 * Verifica indirzzo MAC
		 */
		InetAddress localHost;
		NetworkInterface ni;
		byte[] hardwareAddress = null;
		String[] hexadecimal = null;
		String macAddress = "";
		
//		try {
//			
//			localHost = InetAddress.getLocalHost();
//			ni = NetworkInterface.getByInetAddress(localHost);
//			hardwareAddress = ni.getHardwareAddress();
//			
//			hexadecimal = new String[hardwareAddress.length];
//			for (int i = 0; i < hardwareAddress.length; i++) {
//			    hexadecimal[i] = String.format("%02X", hardwareAddress[i]);
//			}
//			
//			macAddress = String.join("-", hexadecimal);
//			
//			if ( !macAddress.equals( "F4-6B-8C-82-FA-34" ) )
//				System.exit(0);
//			
//		} catch (UnknownHostException e2) {
//			e2.printStackTrace();
//		} catch (SocketException e) {
//			e.printStackTrace();
//		}
		
		/*
		 * viene creata l'immagine splashscreen
		 */
		sc = new splashScreen();
		
		/*
		 * Creazione dell'oggetto che gestisce i TAGS
		 */
		manageDevice RBDev = new manageDevice();
		
		/*
		 * apertura della finestra principale
		 */
		mainWindow mw = new mainWindow();
		
		/*
		 * database
		 */
		mDB = new manageDB();
		
		/*
		 * ciene chiuso lo splashscreen
		 */
		sc.dispose();
		
		/*
		 * si mette in attesa di messaggi da raybox
		 */
		listenServer server = new listenServer();
		
		try {
			server.setUp();
		} catch (IOException e1) {
			e1.printStackTrace();
		}
		
		/*
		 * avvio ciclo infinito
		 */
		rnd = random.nextLong( 99999 );
		
		String adrMachineTmp = "";
		
		while ( cicloRun ) {
			
			// -------------------------------------------------------------------------------
			// SCAMBIO DATI CON SUPERVISIONE
			// -------------------------------------------------------------------------------
			String id = "";
			String tipoLav = "";
			String rifOli = "";
			String articolo = "";
			String qta = "";
			String disegno = "";
			String dataLav = "";
			
			boolean sendFileI40 = false;
	
			
			// Verifica se ci sono dati da inviare
			//if ( ( RBDev.getTagValue( "CSV", "CSV", "letto" ) == null || !RBDev.getTagValue( "CSV", "CSV", "letto" ).equals( "OK" ) ) && RBDev.getTagValue( "CSV", "CSV", "id" ) != null && !RBDev.getTagValue( "CSV", "CSV", "id" ).equals( "" ) && RBDev.getTagValue( "CSV", "CSV", "tipoLav" ) != null && RBDev.getTagValue( "CSV", "CSV", "tipoLav" ).equals( "TG" ) && RBDev.getTagValue( "CSV", "CSV", "disegno" ) != null && !RBDev.getTagValue( "CSV", "CSV", "disegno" ).equals( "" ) ) {
			
			//String q = "SELECT * FROM InterscambioDatiLaser WHERE ConfLettura IS NULL OR ConfLettura <> 1  ORDER BY IdTask";
			
			String q = "SELECT * FROM tb_ScambioDati WHERE lettoMD IS NULL OR lettoMD = 0 ORDER BY ID";
			
			Map<Integer, Map<String, Object>> resT = mDB.execSql( q );
			
			if ( adrMachine != null && adrMachine != "" && resT != null && resT.get( 0 ) != null && resT.get( 0 ).get( "ID" ) != null ) {
				try {
					
					Thread.sleep( 500 );
					
				} catch (InterruptedException e) {

					e.printStackTrace();
					
				}
				
				mw.setTextValue( "uploadResult", "" );
				mw.setBackgroundColor( "uploadResult", Color.WHITE );
				
				//int iTmp = (int) Float.parseFloat( (String) resT.get( 0 ).get( "qta" ) );
				
				id       = (String) resT.get( 0 ).get( "ID" );
				tipoLav  = (String) resT.get( 0 ).get( "tipoLavorazione" );
				//rifOli   = (String) resT.get( 0 ).get( "IdOpi" );
				articolo = (String) resT.get( 0 ).get( "commessa" );
				qta      = (String) resT.get( 0 ).get( "qta" );
				disegno  = (String) resT.get( 0 ).get( "disegno" );
				dataLav  = (String) resT.get( 0 ).get( "dataProduzione" );
				
				
				mw.setTextValue( "taskIdentifier", id );
				mw.setTextValue( "taskName", articolo );
				mw.setTextValue( "count", qta );
				mw.setTextValue( "taskFile", disegno );
				
				mw.setTextValue( "material", "metal" );
				mw.setTextValue( "thickness","1" );
				
				mw.setTextValue( "dataPresuntaLavorazione", dataLav, "JDateChooser" );
				
				//mw.setTextValue( "commessa_1", (String) resT.get( 0 ).get( "IdLav" ) );
				//mw.setTextValue( "nPezzi_1", String.valueOf( iTmp ) );
				
				q = "UPDATE tb_ScambioDati SET lettoMD = 1 WHERE ID = " + id;
				
				mDB.execSql( q );
				
				sendFileI40 = true;
				
				if ( !adrMachineTmp.equals( "" ) ) {
					
					mw.setTextValue( "srvAdr", adrMachineTmp );
					mw.setMachineIP (adrMachineTmp );
					
					machinesFound = true;
					
				}
				
			}

			// -------------------------------------------------------------------------------
			// GET MACHINE LIST
			// -------------------------------------------------------------------------------
			
			/*
			 * Set parametri api/datacenter/list
			 */
			params = new HashMap< String, String >();
			params.put( "searchText", "" );
			RBDev.setParams( "HTTP", "MACHINELIST", params);

			if ( !machinesFound && mw.isRunning() ) {
				
				mw.macchinaErrorVisible();
				
				RBDev.activateDevice( "HTTP", "MACHINELIST" );
				
				// set allarme
				if ( RBDev.getErrorStatus( "HTTP", "MACHINELIST" ) ) {
					
					if ( RBDev.getErrorCode( "HTTP", "MACHINELIST" ) == 104 || RBDev.getErrorCode( "HTTP", "MACHINELIST" ) == 105 ) {
						
						mw.setAlarm( 0, String.valueOf( RBDev.getErrorCode( "HTTP", "MACHINELIST" ) ), RBDev.getErrorMsg( "HTTP", "MACHINELIST" ) );
						mw.serverErrorVisible();
						
					} else {
						
						mw.setAlarm( 1, String.valueOf( RBDev.getErrorCode( "HTTP", "MACHINELIST" ) ), RBDev.getErrorMsg( "HTTP", "MACHINELIST" ) );
						
					}
				}
				else {
					
					mw.resetAlarm( 0 );
					mw.resetAlarm( 1 );
					mw.serverErrorInvisible();
					
				}
				
				if ( RBDev.getTagValue( "HTTP", "MACHINELIST", "status" ) != null )
					mw.setTextValue( "code", RBDev.getTagValue( "HTTP", "MACHINELIST", "status" ).toString() );
				
				if ( RBDev.getTagValue( "HTTP", "MACHINELIST", "msg" ) != null )
					mw.setTextValue( "messaggio", RBDev.getTagValue( "HTTP", "MACHINELIST", "msg" ).toString() );
				
				/*
				 * lettura dati macchina
				 */
				Map<String,Object> dataN = null;
				
				if ( RBDev.getTagValue( "HTTP", "MACHINELIST", "data0" ) != null ) {
					
					data = ( Map<String, Object>) RBDev.getTagValue( "HTTP", "MACHINELIST", "data0" );
					machineOk = true;
					
				}
				
				int m = 0;
				
				while ( machineOk ) {
					
					if ( RBDev.getTagValue( "HTTP", "MACHINELIST", "data" + m ) != null ) {
						
						dataN = ( Map<String, Object>) RBDev.getTagValue( "HTTP", "MACHINELIST", "data" + m );
						
						if ( dataN.get( "appInfos0" ) != null ) {
							
							mw.addMenuItem( dataN.get( "serverName" ).toString() + " " + dataN.get( "serverIP" ).toString(), dataN.get( "serverIP" ).toString() );
							
							adrMachineTmp = dataN.get( "serverIP" ).toString();
							
						}	
						
						m++;
						
						machinesFound = true;
						
					} else {
						
						machineOk = false;
						
					}
					
				}
			
			}
			
			mw.macchinaErrorInvisible();
			
			adrMachine = mw.getMachineIP();
			
			if ( adrMachine != null && !adrMachine.equals( "" ) ) {
				int dataIndex = 0;
				
				/*
				 * Set parametri api/datacenter/list
				 */
				params = new HashMap< String, String >();
				params.put( "searchText",adrMachine );
				RBDev.setParams( "HTTP", "MACHINELIST", params);
				RBDev.activateDevice( "HTTP", "MACHINELIST" );
				
				boolean adrFind = false;
				
				while ( RBDev.getTagValue( "HTTP", "MACHINELIST", "data" + dataIndex ) != null && !adrFind ) {
					
					data = ( Map<String, Object>) RBDev.getTagValue( "HTTP", "MACHINELIST", "data" + dataIndex );
					
					if ( data.get( "serverIP" ).equals(adrMachine) )
						adrFind = true;
					
					dataIndex++;
					
				}
				
				if ( data != null ) {

					mw.setTextValue( "srvName", data.get( "serverName" ).toString() );
					mw.setTextValue( "srvAdr", adrMachine );
					mw.setTextValue( "gmid", data.get( "gmid" ).toString() );
					mw.setTextValue( "macAddress", data.get( "macAddress" ).toString() );
					mw.setTextValue( "aliveTime", data.get( "aliveTime" ).toString() );
					
					Map<String,Object> dataTmp = null;
					
					if ( data.get( "appInfos0" ) != null )
						dataTmp = (Map<String, Object>) data.get( "appInfos0" );
					
					if ( dataTmp != null ) {
						
						appName = dataTmp.get( "appName" ).toString();
						
						mw.setTextValue( "appName", appName );
						mw.setTextValue( "appVer", dataTmp.get( "appVer" ).toString() );
						mw.setTextValue( "appType", dataTmp.get( "appType" ).toString() );
						
					}
					
				}
				
			} else {
				
				mw.setTextValue( "srvName", "" );
				mw.setTextValue( "srvAdr", "" );
				mw.setTextValue( "gmid", "" );
				mw.setTextValue( "macAddress", "" );
				mw.setTextValue( "aliveTime", "" );
				mw.setTextValue( "appName", "" );
				mw.setTextValue( "appVer", "" );
				mw.setTextValue( "appType", "" );
				
			}
			
			// -------------------------------------------------------------------------------
			// GET MACHINE STATUS PART
			// -------------------------------------------------------------------------------
			/*
			 * Set parametri api/monitor/state
			 */
			if ( adrMachine != null && !adrMachine.equals( "" ) ) {
				
				if ( !RBDev.isActive( "HTTP", "MACHINESTATUSPART" )) {
					RBDev.activateDevice( "HTTP", "MACHINESTATUSPART" );
					try {
						Thread.sleep(100);
					} catch (InterruptedException e) {
						e.printStackTrace();
					}
				}
				params = new HashMap< String, String >();
				params.put( "ip", adrMachine );
				params.put( "appName", appName );
				RBDev.setParams("HTTP", "MACHINESTATUSPART", params);
			
			}
			else {
				
				RBDev.deactivateDevice("HTTP", "MACHINESTATUSPART" );
				
			}
			
			// set allarme
			if ( RBDev.getErrorStatus( "HTTP", "MACHINESTATUSPART" ) ) {
				
				mw.removeAllMenuItem();
				machinesFound = false;
				machinesTGFound = false;
				//adrMachine    = null;
				
				if ( RBDev.getErrorCode( "HTTP", "MACHINESTATUSPART" ) == 105 )
					mw.setAlarm( 0, String.valueOf( RBDev.getErrorCode( "HTTP", "MACHINESTATUSPART" ) ), RBDev.getErrorMsg( "HTTP", "MACHINESTATUSPART" ) );
				else
					mw.setAlarm( 5, String.valueOf( RBDev.getErrorCode( "HTTP", "MACHINESTATUSPART" ) ), RBDev.getErrorMsg( "HTTP", "MACHINESTATUSPART" ) );
			}
			else {
				mw.resetAlarm( 0 );
				mw.resetAlarm( 5 );
			}
			
			/*
			 * lettura stato macchina
			 */
			String workState = "";
			data = null;
			
			if ( RBDev.getTagValue( "HTTP", "MACHINESTATUSPART", "workSpeed" ) != null )
				mw.setTextValue( "workSpeed", RBDev.getTagValue( "HTTP", "MACHINESTATUSPART", "workSpeed" ).toString() );
			
			if ( RBDev.getTagValue( "HTTP", "MACHINESTATUSPART", "laserPower" ) != null )
				mw.setTextValue( "laserPower", RBDev.getTagValue( "HTTP", "MACHINESTATUSPART", "laserPower" ).toString() );
			
			if ( RBDev.getTagValue( "HTTP", "MACHINESTATUSPART", "workState" ) != null )
				workState = RBDev.getTagValue( "HTTP", "MACHINESTATUSPART", "workState" ).toString();
				
			mw.setTextValue( "workState", workState );
			
			if ( RBDev.getTagValue( "HTTP", "MACHINESTATUSPART", "diodeCurrent" ) != null )
				mw.setTextValue( "diodeCurrent", RBDev.getTagValue( "HTTP", "MACHINESTATUSPART", "diodeCurrent" ).toString() );
			
			if ( RBDev.getTagValue( "HTTP", "MACHINESTATUSPART", "totalCutLength" ) != null )
				mw.setTextValue( "totalCutLength", RBDev.getTagValue( "HTTP", "MACHINESTATUSPART", "totalCutLength" ).toString() );

			/*
			 * stato macchina
			 */
			if ( workState != null && !workState.equals( "" ) )
				machineState = Integer.parseInt( workState );
			
			if ( machineState != 0 && machineState != oldMachineState ) {
				
				// Inserimento dati nel database
				//mDB = new manageDB();
				
				String query = "WITH ms AS "
						+ "( "
						+ "SELECT TOP 1 * "
						+ "FROM machineStatus "
						+ "ORDER BY ID DESC "
						+ ") "
						+ "UPDATE ms SET dataEnd = GETDATE(), elapsedTime = DATEDIFF(second, dataStart, GETDATE())";
				
				mDB.execSql( query );
				
				query = "INSERT INTO machineStatus ( machineState, machineID, dataStart ) VALUES ( " + machineState + ", '" + adrMachine + "', GETDATE()  )";
				
				mDB.execSql( query );
				
				taskDataUpdated = true;
				
				//mDB.shutdown_db();
						
			}
			
			oldMachineState = machineState;
			
			if ( workState.equals("0") || workState.equals("") ) {
				
				mw.setTextValue( "statusColor", "" );
				mw.setBackgroundColor( "statusColor" , Color.GRAY );
				
			}
			
			if ( workState.equals("1") ) {
				
				mw.setTextValue( "statusColor", "START" );
				mw.setBackgroundColor( "statusColor" , Color.GREEN );
				
			}
			
			if ( workState.equals("2") ) {
				
				mw.setTextValue( "statusColor", "STOP" );
				mw.setBackgroundColor( "statusColor" , Color.RED );
				
			}
			
			if ( workState.equals("3") ) {
				
				mw.setTextValue( "statusColor", "STANDBY" );
				mw.setBackgroundColor( "statusColor" , Color.YELLOW );
				
			}
			
			if ( workState.equals("-1") ) {
				
				mw.setTextValue( "statusColor", "ALTRO" );
				mw.setBackgroundColor( "statusColor" , Color.ORANGE );
				
			}
			
			// -------------------------------------------------------------------------------
			// GET MACHINE STATUS
			// -------------------------------------------------------------------------------
			/*
			 * lettura stato macchina completa
			 */
			data = null;
			if ( adrMachine != null && !adrMachine.equals( "" ) ) {
				
				if ( !RBDev.isActive( "HTTP", "MACHINESTATUS" )) {
					RBDev.activateDevice( "HTTP", "MACHINESTATUS" );
					try {
						Thread.sleep(100);
					} catch (InterruptedException e) {
						e.printStackTrace();
					}
				}
				
				params = new HashMap< String, String >();
				params.put( "ip", adrMachine );
				params.put( "appName", appName );
				RBDev.setParams("HTTP", "MACHINESTATUS", params);
			
			}
			else {
				
				RBDev.deactivateDevice("HTTP", "MACHINESTATUS" );
				
			}
			
			// set allarme
			if ( RBDev.getErrorStatus( "HTTP", "MACHINESTATUS" ) ) {
				
				if ( RBDev.getErrorCode( "HTTP", "MACHINESTATUS" ) == 105 )
					mw.setAlarm( 0, String.valueOf( RBDev.getErrorCode( "HTTP", "MACHINESTATUS" ) ), RBDev.getErrorMsg( "HTTP", "MACHINESTATUS" ) );
				else
					mw.setAlarm( 6, String.valueOf( RBDev.getErrorCode( "HTTP", "MACHINESTATUS" ) ), RBDev.getErrorMsg( "HTTP", "MACHINESTATUS" ) );
			}
			else {
				mw.resetAlarm( 0 );
				mw.resetAlarm( 6 );
			}
			
			/*
			 * lettura stato macchina completo
			 */		
			if ( RBDev.getTagValue( "HTTP", "MACHINESTATUS", "IsFollowing" ) != null )
				mw.setTextValue( "IsFollowing", RBDev.getTagValue( "HTTP", "MACHINESTATUS", "IsFollowing" ).toString() );
			
			if ( RBDev.getTagValue( "HTTP", "MACHINESTATUS", "PwmFreq" ) != null )
				mw.setTextValue( "PwmFreq", RBDev.getTagValue( "HTTP", "MACHINESTATUS", "PwmFreq" ).toString() );
			
			if ( RBDev.getTagValue( "HTTP", "MACHINESTATUS", "IsEmissionOn" ) != null )
				mw.setTextValue( "IsEmissionOn", RBDev.getTagValue( "HTTP", "MACHINESTATUS", "IsEmissionOn" ).toString() );
			
			if ( RBDev.getTagValue( "HTTP", "MACHINESTATUS", "GasType" ) != null )
				mw.setTextValue( "GasType", RBDev.getTagValue( "HTTP", "MACHINESTATUS", "GasType" ).toString() );
			
			if ( RBDev.getTagValue( "HTTP", "MACHINESTATUS", "CurrentZ" ) != null )
				mw.setTextValue( "CurrentZ", RBDev.getTagValue( "HTTP", "MACHINESTATUS", "CurrentZ" ).toString() );
			
			if ( RBDev.getTagValue( "HTTP", "MACHINESTATUS", "CurrentH" ) != null )
				mw.setTextValue( "CurrentH", RBDev.getTagValue( "HTTP", "MACHINESTATUS", "CurrentH" ).toString() );
			
			if ( RBDev.getTagValue( "HTTP", "MACHINESTATUS", "GasPressure" ) != null )
				mw.setTextValue( "GasPressure", RBDev.getTagValue( "HTTP", "MACHINESTATUS", "GasPressure" ).toString() );
			
			if ( RBDev.getTagValue( "HTTP", "MACHINESTATUS", "IsLaserOn" ) != null )
				mw.setTextValue( "IsLaserOn", RBDev.getTagValue( "HTTP", "MACHINESTATUS", "IsLaserOn" ).toString() );
			
			if ( RBDev.getTagValue( "HTTP", "MACHINESTATUS", "PwmRatio" ) != null )
				mw.setTextValue( "PwmRatio", RBDev.getTagValue( "HTTP", "MACHINESTATUS", "PwmRatio" ).toString() );
			
			if ( RBDev.getTagValue( "HTTP", "MACHINESTATUS", "IsGasOn" ) != null )
				mw.setTextValue( "IsGasOn", RBDev.getTagValue( "HTTP", "MACHINESTATUS", "IsGasOn" ).toString() );
			
			if ( RBDev.getTagValue( "HTTP", "MACHINESTATUS", "TargetHeight" ) != null )
				mw.setTextValue( "TargetHeight", RBDev.getTagValue( "HTTP", "MACHINESTATUS", "TargetHeight" ).toString() );
			
			if ( RBDev.getTagValue( "HTTP", "MACHINESTATUS", "IsAimingOn" ) != null )
				mw.setTextValue( "IsAimingOn", RBDev.getTagValue( "HTTP", "MACHINESTATUS", "IsAimingOn" ).toString() );
			
			if ( RBDev.getTagValue( "HTTP", "MACHINESTATUS", "DiodeCurrent" ) != null )
				mw.setTextValue( "DiodeCurrent", RBDev.getTagValue( "HTTP", "MACHINESTATUS", "DiodeCurrent" ).toString() );
			
			if ( RBDev.getTagValue( "HTTP", "MACHINESTATUS", "CutRatio" ) != null )
				mw.setTextValue( "CutRatio", RBDev.getTagValue( "HTTP", "MACHINESTATUS", "CutRatio" ).toString() );
			
			// -------------------------------------------------------------------------------
			// APP INFO
			// -------------------------------------------------------------------------------
			/*
			 * Set parametri appInfo
			 */
			if ( adrMachine != null && !adrMachine.equals( "" ) ) {
				
				if ( !RBDev.isActive( "HTTP", "APPINFO" )) {
					RBDev.activateDevice( "HTTP", "APPINFO" );
					try {
						Thread.sleep(100);
					} catch (InterruptedException e) {
						e.printStackTrace();
					}
				}
				params = new HashMap< String, String >();
				params.put( "ip", adrMachine );
				params.put( "appName", appName );
				RBDev.setParams("HTTP", "APPINFO", params);
			
			}
			else {
				
				RBDev.deactivateDevice("HTTP", "APPINFO" );
				
			}
			
			// set allarme
			if ( RBDev.getErrorStatus( "HTTP", "APPINFO" ) ) {
				
				if ( RBDev.getErrorCode( "HTTP", "APPINFO" ) == 105 )
					mw.setAlarm( 0, String.valueOf( RBDev.getErrorCode( "HTTP", "APPINFO" ) ), RBDev.getErrorMsg( "HTTP", "APPINFO" ) );
				else
					mw.setAlarm( 3, String.valueOf( RBDev.getErrorCode( "HTTP", "APPINFO" ) ), RBDev.getErrorMsg( "HTTP", "APPINFO" ) );
			}
			else {
				mw.resetAlarm( 0 );
				mw.resetAlarm( 3 );
			}
			
			/*
			 * lettura informazioni app
			 */
			data = null;
			
			int aiI = 0;
			boolean aiB = true;
			String aiT = "";
			
			while ( aiB ) {
				
				if ( RBDev.getTagValue( "HTTP", "APPINFO", "CypCut" + aiI ) != null ) {
					
					data = (Map<String, Object>) RBDev.getTagValue( "HTTP", "APPINFO", "CypCut" + aiI );
					
					aiT = aiT + data.get( "name" ) + ": " + data.get( "value" ) + " " + data.get( "desc" );
				
				}
				else
				{
					
					aiB = false;
					
				}
				
				aiI++;
				aiT = aiT + "\n\r\n\r";
				
			}
			
			mw.setTextValue( "appInfo", aiT, "textArea" );
			
			// -------------------------------------------------------------------------------
			// ALL STATISTICAL DATA
			// -------------------------------------------------------------------------------
		    Map<Integer, Map<String, Object>> qRes = null;
			SimpleDateFormat tsSateFormat = new SimpleDateFormat("yyyy-MM-dd");
		    String           queryStrDate = tsSateFormat.format( new Date() ) + " 00:00:00";
		    String           queryendDate = tsSateFormat.format( new Date() ) + " 23:59:00";
		    Calendar         cal = Calendar.getInstance();
			
			/*
			 * Set parametri api/statistic/summary
			 */
			if ( !summarySent && adrMachine != null && !adrMachine.equals( "" ) ) {
				
				if ( !RBDev.isActive( "HTTP", "ALLSTATISTICALDATA" )) {
					RBDev.activateDevice( "HTTP", "ALLSTATISTICALDATA" );
					try {
						Thread.sleep(100);
					} catch (InterruptedException e) {
						e.printStackTrace();
					}
				}
				
				/*
				 * Statistiche giornaliere
				 */
				if ( summaryReqCode == 0 ) {
					
				    queryStrDate = tsSateFormat.format( new Date() ) + " 00:00:00";
				    queryendDate = tsSateFormat.format( new Date() ) + " 23:59:00";
					
				}
				
				/*
				 * Statistiche settimanali
				 */
				if ( summaryReqCode == 1 ) {

					cal.set( Calendar.DAY_OF_WEEK, cal.getFirstDayOfWeek() );
					queryStrDate = tsSateFormat.format( cal.getTime() ) + " 00:00:00";
				    queryendDate = tsSateFormat.format( new Date() ) + " 23:59:00";
					
				}
				
				/*
				 * Statistiche mensili
				 */
				if ( summaryReqCode == 2 ) {
					
					cal.set( Calendar.DAY_OF_MONTH, 1 );
					queryStrDate = tsSateFormat.format( cal.getTime() ) + " 00:00:00";
				    queryendDate = tsSateFormat.format( new Date() ) + " 23:59:00";
					
				}
				
				params = new HashMap< String, String >();
				params.put( "ip", adrMachine );
				params.put( "startDate", queryStrDate );
				params.put( "endDate", queryendDate );
				params.put( "appName", appName );
				RBDev.setParams("HTTP", "ALLSTATISTICALDATA", params);
				
				RBDev.forceDispense( "HTTP", "ALLSTATISTICALDATA" );
				
				summarySent = true;
			
			}
			
			// set allarme
			if ( RBDev.getErrorStatus( "HTTP", "ALLSTATISTICALDATA" ) ) {
				
				if ( RBDev.getErrorCode( "HTTP", "ALLSTATISTICALDATA" ) == 105 )
					mw.setAlarm( 0, String.valueOf( RBDev.getErrorCode( "HTTP", "ALLSTATISTICALDATA" ) ), RBDev.getErrorMsg( "HTTP", "ALLSTATISTICALDATA" ) );
				else
					mw.setAlarm( 10, String.valueOf( RBDev.getErrorCode( "HTTP", "ALLSTATISTICALDATA" ) ), RBDev.getErrorMsg( "HTTP", "ALLSTATISTICALDATA" ) );
			}
			else {
				mw.resetAlarm( 0 );
				mw.resetAlarm( 10 );
			}
			
			// -------------------------------------------------------------------------------
			// VISUALIZZAZIONE STATISTICHE
			// -------------------------------------------------------------------------------
			actSumDone = RBDev.getDispenseDone( "HTTP", "ALLSTATISTICALDATA" );
			
			if ( actSumDone && actSumDone != oldSumDone ) {
				Float tempoGas        = 0f;
				Float tempoLaser       = 0f;
				Float tempoLavoro     = 0f;
				Float tempoInattivita = 0f;
				
				tempoGas = Float.parseFloat( RBDev.getTagValue( "HTTP", "ALLSTATISTICALDATA", "gasTime" ).toString() );
				
				if ( mw.gesMinutiRB() )
					tempoGas = tempoGas / 60;
				
				tempoLaser = Float.parseFloat( RBDev.getTagValue( "HTTP", "ALLSTATISTICALDATA", "laserTime" ).toString() );
				
				if ( mw.gesMinutiRB() )
					tempoLaser = tempoLaser / 60;
				
				tempoLavoro = Float.parseFloat( RBDev.getTagValue( "HTTP", "ALLSTATISTICALDATA", "workTime" ).toString() );
				
				if ( mw.gesMinutiRB() )
					tempoLavoro = tempoLavoro / 60;
				
				tempoInattivita = Float.parseFloat( RBDev.getTagValue( "HTTP", "ALLSTATISTICALDATA", "idleTime" ).toString() );
				
				if ( mw.gesMinutiRB() )
					tempoInattivita = tempoInattivita / 60;
				
				/*
				 * Statistiche giornaliere
				 */
				if ( summaryReqCode == 0 ) {
					Float tTot = 0f;
					
					if ( RBDev != null && RBDev.getTagValue( "HTTP", "ALLSTATISTICALDATA", "gasTime" ) != null ) {
						
						mw.setTextValue( "startTime", RBDev.getTagValue( "HTTP", "ALLSTATISTICALDATA", "gasTime" ).toString() );
						mw.dacD.addToDataset( tempoGas, "Tempo Gas", "giorno");
						
					}
					
					if ( RBDev != null && RBDev.getTagValue( "HTTP", "ALLSTATISTICALDATA", "laserTime" ) != null ) {
						
						mw.setTextValue( "standbyTime", RBDev.getTagValue( "HTTP", "ALLSTATISTICALDATA", "laserTime" ).toString() );
						mw.dacD.addToDataset( tempoLaser, "Tempo Laser", "giorno");
						
					}
					
					if ( RBDev != null && RBDev.getTagValue( "HTTP", "ALLSTATISTICALDATA", "workTime" ) != null ) {
						
						mw.setTextValue( "stopTime", RBDev.getTagValue( "HTTP", "ALLSTATISTICALDATA", "workTime" ).toString() );
						mw.dacD.addToDataset( tempoLavoro, "Tempo in Lavoro", "giorno");
						
						tTot = tempoLavoro;
						
					}
					
					if ( RBDev != null && RBDev.getTagValue( "HTTP", "ALLSTATISTICALDATA", "idleTime" ) != null ) {
						
						mw.setTextValue( "altroTime", RBDev.getTagValue( "HTTP", "ALLSTATISTICALDATA", "idleTime" ).toString() );
						mw.dacD.addToDataset( tempoInattivita, "Tempo Inattivita'", "giorno");
						
						tTot += tempoInattivita;
						
					}
					
					mw.setTextValue( "tempoTotale", tTot.toString() );
					
					mw.dacD.addToDataset( tTot, "Tempo Totale", "giorno");
					
					if ( RBDev != null && RBDev.getTagValue( "HTTP", "ALLSTATISTICALDATA", "pierceCount" ) != null )
						mw.setTextValue( "pezziProd", RBDev.getTagValue( "HTTP", "ALLSTATISTICALDATA", "pierceCount" ).toString() );
					
					gasTime     = RBDev.getTagValue( "HTTP", "ALLSTATISTICALDATA", "gasTime" ).toString();
					moveLength  = RBDev.getTagValue( "HTTP", "ALLSTATISTICALDATA", "moveLength" ).toString();
					startRate   = RBDev.getTagValue( "HTTP", "ALLSTATISTICALDATA", "startRate" ).toString();
					cutRate     = RBDev.getTagValue( "HTTP", "ALLSTATISTICALDATA", "cutRate" ).toString();
					workTime    = RBDev.getTagValue( "HTTP", "ALLSTATISTICALDATA", "workTime" ).toString();
					laserTime   = RBDev.getTagValue( "HTTP", "ALLSTATISTICALDATA", "laserTime" ).toString();
					idleTime    = RBDev.getTagValue( "HTTP", "ALLSTATISTICALDATA", "idleTime" ).toString();
					pierceCount = RBDev.getTagValue( "HTTP", "ALLSTATISTICALDATA", "pierceCount" ).toString();
					cutLength   = RBDev.getTagValue( "HTTP", "ALLSTATISTICALDATA", "cutLength" ).toString();
					
				}
				

				/*
				 * Statistiche settimanali
				 */
				if ( summaryReqCode == 1 ) {
					Float tTot = 0f;
					
					if ( RBDev != null && RBDev.getTagValue( "HTTP", "ALLSTATISTICALDATA", "gasTime" ) != null ) {
						
						mw.setTextValue( "startTimeW", RBDev.getTagValue( "HTTP", "ALLSTATISTICALDATA", "gasTime" ).toString() );
						mw.dacW.addToDataset( tempoGas, "Tempo Gas", "settimana");
						
					}
					
					if ( RBDev != null && RBDev.getTagValue( "HTTP", "ALLSTATISTICALDATA", "laserTime" ) != null ) {
						
						mw.setTextValue( "standbyTimeW", RBDev.getTagValue( "HTTP", "ALLSTATISTICALDATA", "laserTime" ).toString() );
						mw.dacW.addToDataset( tempoLaser, "Tempo Laser", "settimana");
						
					}
					
					if ( RBDev != null && RBDev.getTagValue( "HTTP", "ALLSTATISTICALDATA", "workTime" ) != null ) {
						
						mw.setTextValue( "stopTimeW", RBDev.getTagValue( "HTTP", "ALLSTATISTICALDATA", "workTime" ).toString() );
						mw.dacW.addToDataset( tempoLavoro, "Tempo in Lavoro", "settimana");
						
						tTot = tempoLavoro;
						
					}
					
					if ( RBDev != null && RBDev.getTagValue( "HTTP", "ALLSTATISTICALDATA", "idleTime" ) != null ) {
						
						mw.setTextValue( "altroTimeW", RBDev.getTagValue( "HTTP", "ALLSTATISTICALDATA", "idleTime" ).toString() );
						mw.dacW.addToDataset( tempoInattivita, "Tempo Inattivita'", "settimana");
						
						tTot += tempoInattivita;
						
					}
					
					mw.dacW.addToDataset( tTot, "Tempo Totale", "settimana");
					
					mw.setTextValue( "tempoTotaleW", tTot.toString() );
					
					if ( RBDev != null && RBDev.getTagValue( "HTTP", "ALLSTATISTICALDATA", "pierceCount" ) != null )
						mw.setTextValue( "pezziProdW", RBDev.getTagValue( "HTTP", "ALLSTATISTICALDATA", "pierceCount" ).toString() );
					
				}
				
				/*
				 * Statistiche settimanali
				 */
				if ( summaryReqCode == 2 ) {
					Float tTot = 0f;
					
					if ( RBDev != null && RBDev.getTagValue( "HTTP", "ALLSTATISTICALDATA", "gasTime" ) != null ) {
						
						mw.setTextValue( "startTimeM", RBDev.getTagValue( "HTTP", "ALLSTATISTICALDATA", "gasTime" ).toString() );
						mw.dacM.addToDataset( tempoGas, "Tempo Gas", "mese");
						
					}
					
					if ( RBDev != null && RBDev.getTagValue( "HTTP", "ALLSTATISTICALDATA", "laserTime" ) != null ) {
						
						mw.setTextValue( "standbyTimeM", RBDev.getTagValue( "HTTP", "ALLSTATISTICALDATA", "laserTime" ).toString() );
						mw.dacM.addToDataset( tempoLaser, "Tempo Laser", "mese");
						
					}
					
					if ( RBDev != null && RBDev.getTagValue( "HTTP", "ALLSTATISTICALDATA", "workTime" ) != null ) {
						
						mw.setTextValue( "stopTimeM", RBDev.getTagValue( "HTTP", "ALLSTATISTICALDATA", "workTime" ).toString() );
						mw.dacM.addToDataset( tempoLavoro, "Tempo in Lavoro", "mese");
						
						tTot = tempoLavoro;
						
					}			
					
					if ( RBDev != null && RBDev.getTagValue( "HTTP", "ALLSTATISTICALDATA", "idleTime" ) != null ) {
						
						mw.setTextValue( "altroTimeM", RBDev.getTagValue( "HTTP", "ALLSTATISTICALDATA", "idleTime" ).toString() );
						mw.dacM.addToDataset( tempoInattivita, "Tempo Inattivita'", "mese");
						
						tTot += tempoInattivita;
						
					}
					
					mw.dacM.addToDataset( tTot, "Tempo Totale", "mese");
					
					mw.setTextValue( "tempoTotaleM", tTot.toString() );
					
					if ( RBDev != null && RBDev.getTagValue( "HTTP", "ALLSTATISTICALDATA", "pierceCount" ) != null )
						mw.setTextValue( "pezziProdM", RBDev.getTagValue( "HTTP", "ALLSTATISTICALDATA", "pierceCount" ).toString() );
					
				}
				
				taskDataUpdated = false;
				summarySent = false;
				
				summaryReqCode++;
				
				if ( summaryReqCode > 2 )
					summaryReqCode = 0;
				
			}
			
			oldSumDone = actSumDone;
			
			
			
			/*
			 * lettura statistiche macchina
			 */
			data = null;
			
			mw.setTextValue( "gasTime", gasTime );
				
			mw.setTextValue( "moveLength", moveLength );
				
			mw.setTextValue( "startRate", startRate );
				
			mw.setTextValue( "cutRate", cutRate );
					
			mw.setTextValue( "workTime", workTime );
				
			mw.setTextValue( "laserTime", laserTime );
				
			mw.setTextValue( "idleTime", idleTime );
						
			mw.setTextValue( "pierceCount", pierceCount );
				
			mw.setTextValue( "cutLength", cutLength );
			
			/*
			 * Set parametri api/statistic/extreme
			 */
			dateFormat = new SimpleDateFormat("yyyy-MM-dd");
		    now = new Date();
		    startDate = dateFormat.format(now);
		    endDate = dateFormat.format(now);
		    
			if ( adrMachine != null && !adrMachine.equals( "" ) ) {
				
				if ( !RBDev.isActive( "HTTP", "EXTREMESTAT" )) {
					
					//RBDev.activateDevice( "HTTP", "EXTREMESTAT" );
					
					try {
						Thread.sleep(100);
					} catch (InterruptedException e) {
						e.printStackTrace();
					}
				}
				params = new HashMap< String, String >();
				params.put( "ip", adrMachine );
				params.put( "startDate", startDate + " 00:00:00" );
				params.put( "endDate", endDate + " 23:59:00" );
				params.put( "appName", appName );
				RBDev.setParams("HTTP", "EXTREMESTAT", params);
			
			}
			else {
				
				RBDev.deactivateDevice("HTTP", "EXTREMESTAT" );
				
			}
			
			// set allarme
			if ( RBDev.getErrorStatus( "HTTP", "EXTREMESTAT" ) ) {
				
				if ( RBDev.getErrorCode( "HTTP", "EXTREMESTAT" ) == 105 )
					mw.setAlarm( 0, String.valueOf( RBDev.getErrorCode( "HTTP", "EXTREMESTAT" ) ), RBDev.getErrorMsg( "HTTP", "EXTREMESTAT" ) );
				else
					mw.setAlarm( 16, String.valueOf( RBDev.getErrorCode( "HTTP", "EXTREMESTAT" ) ), RBDev.getErrorMsg( "HTTP", "EXTREMESTAT" ) );
			}
			else {
				mw.resetAlarm( 0 );
				mw.resetAlarm( 16 );
			}
			
			/*
			 * lettura statistiche macchina
			 */
			data = null;
			
			if ( RBDev.getTagValue( "HTTP", "EXTREMESTAT", "minGasTime" ) != null )
				mw.setTextValue( "minGasTime", RBDev.getTagValue( "HTTP", "EXTREMESTAT", "minGasTime" ).toString() );
			
			if ( RBDev.getTagValue( "HTTP", "EXTREMESTAT", "minCutLength" ) != null )
				mw.setTextValue( "minCutLength", RBDev.getTagValue( "HTTP", "EXTREMESTAT", "minCutLength" ).toString() );
			
			if ( RBDev.getTagValue( "HTTP", "EXTREMESTAT", "minWorkTime" ) != null )
				mw.setTextValue( "minWorkTime", RBDev.getTagValue( "HTTP", "EXTREMESTAT", "minWorkTime" ).toString() );
			
			if ( RBDev.getTagValue( "HTTP", "EXTREMESTAT", "minMoveLength" ) != null )
				mw.setTextValue( "minMoveLength", RBDev.getTagValue( "HTTP", "EXTREMESTAT", "minMoveLength" ).toString() );
			
			if ( RBDev.getTagValue( "HTTP", "EXTREMESTAT", "maxIdleTime" ) != null )
				mw.setTextValue( "maxIdleTime", RBDev.getTagValue( "HTTP", "EXTREMESTAT", "maxIdleTime" ).toString() );
			
			if ( RBDev.getTagValue( "HTTP", "EXTREMESTAT", "maxCutlength" ) != null )
				mw.setTextValue( "maxCutlength", RBDev.getTagValue( "HTTP", "EXTREMESTAT", "maxCutlength" ).toString() );
			
			if ( RBDev.getTagValue( "HTTP", "EXTREMESTAT", "minLaserTime" ) != null )
				mw.setTextValue( "minLaserTime", RBDev.getTagValue( "HTTP", "EXTREMESTAT", "minLaserTime" ).toString() );
			
			if ( RBDev.getTagValue( "HTTP", "EXTREMESTAT", "minPierceCount" ) != null )
				mw.setTextValue( "minPierceCount", RBDev.getTagValue( "HTTP", "EXTREMESTAT", "minPierceCount" ).toString() );
			
			if ( RBDev.getTagValue( "HTTP", "EXTREMESTAT", "maxWorkTime" ) != null )
				mw.setTextValue( "maxWorkTime", RBDev.getTagValue( "HTTP", "EXTREMESTAT", "maxWorkTime" ).toString() );
			
			if ( RBDev.getTagValue( "HTTP", "EXTREMESTAT", "maxMoveLength" ) != null )
				mw.setTextValue( "maxMoveLength", RBDev.getTagValue( "HTTP", "EXTREMESTAT", "maxMoveLength" ).toString() );
			
			if ( RBDev.getTagValue( "HTTP", "EXTREMESTAT", "maxLaserTime" ) != null )
				mw.setTextValue( "maxLaserTime", RBDev.getTagValue( "HTTP", "EXTREMESTAT", "maxLaserTime" ).toString() );
			
			if ( RBDev.getTagValue( "HTTP", "EXTREMESTAT", "minIdleTime" ) != null )
				mw.setTextValue( "minIdleTime", RBDev.getTagValue( "HTTP", "EXTREMESTAT", "minIdleTime" ).toString() );
			
			if ( RBDev.getTagValue( "HTTP", "EXTREMESTAT", "maxPierceCount" ) != null )
				mw.setTextValue( "maxPierceCount", RBDev.getTagValue( "HTTP", "EXTREMESTAT", "maxPierceCount" ).toString() );
			
			if ( RBDev.getTagValue( "HTTP", "EXTREMESTAT", "maxGasTime" ) != null )
				mw.setTextValue( "maxGasTime", RBDev.getTagValue( "HTTP", "EXTREMESTAT", "maxGasTime" ).toString() );
			
			/*
			 * Set parametri api/statistic/daily/pierceCount
			 */
			cal.set( Calendar.DAY_OF_MONTH, 1 );
			queryStrDate = dateFormat.format( cal.getTime() );
			if ( adrMachine != null && !adrMachine.equals( "" ) ) {
				
				if ( !RBDev.isActive( "HTTP", "DAILYCUTTING" )) {
					RBDev.activateDevice( "HTTP", "DAILYCUTTING" );
					try {
						Thread.sleep(100);
					} catch (InterruptedException e) {
						e.printStackTrace();
					}
				}
				params = new HashMap< String, String >();
				params.put( "ip", adrMachine );
				params.put( "startDate", queryStrDate );
				params.put( "endDate", endDate );
				params.put( "appName", appName );
				RBDev.setParams("HTTP", "DAILYCUTTING", params);
			
			}
			else {
				
				RBDev.deactivateDevice("HTTP", "DAILYCUTTING" );
				
			}
			
			// set allarme
			if ( RBDev.getErrorStatus( "HTTP", "DAILYCUTTING" ) ) {
				
				if ( RBDev.getErrorCode( "HTTP", "DAILYCUTTING" ) == 105 )
					mw.setAlarm( 0, String.valueOf( RBDev.getErrorCode( "HTTP", "DAILYCUTTING" ) ), RBDev.getErrorMsg( "HTTP", "DAILYCUTTING" ) );
				else
					mw.setAlarm( 11, String.valueOf( RBDev.getErrorCode( "HTTP", "DAILYCUTTING" ) ), RBDev.getErrorMsg( "HTTP", "DAILYCUTTING" ) );
			}
			else {
				mw.resetAlarm( 0 );
				mw.resetAlarm( 11 );
			}
			
			/*
			 * lettura informazioni app
			 */
			data = null;
			
			int dcI = 0;
			boolean dcB = true;
			String dcT = "<table width='100%' cellspacing='1'>";
			
			dcT = dcT + "<tr bgcolor='gray'>";
			
			dcT = dcT + "<td align='center'><b>Movimento</b></td>";
			dcT = dcT + "<td align='center'><b>Data</b></td>";
			dcT = dcT + "<td align='center'><b>Lunghezza</b></td>";
			
			dcT = dcT + "</tr>";
			
			while ( dcB ) {
				
				if ( RBDev.getTagValue( "HTTP", "DAILYCUTTING", "data" + dcI ) != null ) {
					
					data = (Map<String, Object>) RBDev.getTagValue( "HTTP", "DAILYCUTTING", "data" + dcI );
					
					if ( dcI % 2 == 0 )
						dcT = dcT + "<tr bgcolor='#D3D3D3'>";
					else
						dcT = dcT + "<tr bgcolor='#FFFFFF'>";
					
				    try {
						dateTmp = new SimpleDateFormat("yyyyMMdd").parse( data.get( "statDate" ).toString() );
					} catch (ParseException e) {
						e.printStackTrace();
					}  
					
					dcT = dcT + "<td align='right'> " + data.get( "moveLength" ) + "</td><td align='right'>" + new SimpleDateFormat("dd/MM/yyyy").format( dateTmp ) + "</td><td align='right'>" + data.get( "cutLength" ) + "</td>";
					dcT = dcT + "</tr>";
				
				}
				else
				{
					
					dcB = false;
					
				}
				
				dcI++;
				
			}
			
			dcT = dcT + "</table>";
			
			mw.setTextValue( "dailyCutting", dcT, "editorPane" );
			
			/*
			 * Set parametri api/statistic/daily/length
			 */
			if ( adrMachine != null ) {
				
				if ( !RBDev.isActive( "HTTP", "DAILYPIERCING" )) {
					RBDev.activateDevice( "HTTP", "DAILYPIERCING" );
					try {
						Thread.sleep(100);
					} catch (InterruptedException e) {
						e.printStackTrace();
					}
				}
				params = new HashMap< String, String >();
				params.put( "ip", adrMachine );
				params.put( "startDate", queryStrDate );
				params.put( "endDate", endDate );
				params.put( "appName", appName );
				RBDev.setParams("HTTP", "DAILYPIERCING", params);
			
			}
			else {
				
				RBDev.deactivateDevice("HTTP", "DAILYPIERCING" );
				
			}
			
			// set allarme
			if ( RBDev.getErrorStatus( "HTTP", "DAILYPIERCING" ) ) {
				
				if ( RBDev.getErrorCode( "HTTP", "DAILYPIERCING" ) == 105 )
					mw.setAlarm( 0, String.valueOf( RBDev.getErrorCode( "HTTP", "DAILYPIERCING" ) ), RBDev.getErrorMsg( "HTTP", "DAILYPIERCING" ) );
				else
					mw.setAlarm( 12, String.valueOf( RBDev.getErrorCode( "HTTP", "DAILYPIERCING" ) ), RBDev.getErrorMsg( "HTTP", "DAILYPIERCING" ) );
			}
			else {
				mw.resetAlarm( 0 );
				mw.resetAlarm( 12 );
			}
			
			/*
			 * lettura informazioni app
			 */
			data = null;
			
			int dpI = 0;
			boolean dpB = true;
			String dpT = "<table width='100%' cellspacing='1'>";
			
			dpT = dpT + "<tr bgcolor='gray'>";
			
			dpT = dpT + "<td align='center'><b>Data</b></td>";
			dpT = dpT + "<td align='center'><b>Lunghezza</b></td>";
			
			dpT = dpT + "</tr>";
			
			while ( dpB ) {
				
				if ( RBDev.getTagValue( "HTTP", "DAILYPIERCING", "data" + dpI ) != null ) {
					
					data = (Map<String, Object>) RBDev.getTagValue( "HTTP", "DAILYPIERCING", "data" + dpI );
					
					if ( dpI % 2 == 0 )
						dpT = dpT + "<tr bgcolor='#D3D3D3'>";
					else
						dpT = dpT + "<tr bgcolor='#FFFFFF'>";
					
				    try {
						dateTmp = new SimpleDateFormat("yyyyMMdd").parse( data.get( "statDate" ).toString() );
					} catch (ParseException e) {
						e.printStackTrace();
					}  
					
					dpT = dpT + "<td align='right'>" + new SimpleDateFormat("dd/MM/yyyy").format( dateTmp ) + "</td><td align='right'>" + data.get( "pierceCount" ) + "</td>";
					dpT = dpT + "</tr>";
				
				}
				else
				{
					
					dpB = false;
					
				}
				
				dpI++;
				
			}
			
			dpT = dpT + "</table>";
			
			mw.setTextValue( "dailyPiercing", dpT, "editorPane" );
			
			/*
			 * Set parametri api/statistic/daily/laser
			 */
			if ( adrMachine != null && !adrMachine.equals( "" ) ) {
				
				if ( !RBDev.isActive( "HTTP", "DAILYLASER" )) {
					RBDev.activateDevice( "HTTP", "DAILYLASER" );
					try {
						Thread.sleep(100);
					} catch (InterruptedException e) {
						e.printStackTrace();
					}
				}
				params = new HashMap< String, String >();
				params.put( "ip", adrMachine );
				params.put( "startDate", queryStrDate );
				params.put( "endDate", endDate );
				params.put( "appName", appName );
				RBDev.setParams("HTTP", "DAILYLASER", params);
			
			}
			else {
				
				RBDev.deactivateDevice("HTTP", "DAILYLASER" );
				
			}
			
			// set allarme
			if ( RBDev.getErrorStatus( "HTTP", "DAILYLASER" ) ) {
				
				if ( RBDev.getErrorCode( "HTTP", "DAILYLASER" ) == 105 )
					mw.setAlarm( 0, String.valueOf( RBDev.getErrorCode( "HTTP", "DAILYLASER" ) ), RBDev.getErrorMsg( "HTTP", "DAILYLASER" ) );
				else
					mw.setAlarm( 13, String.valueOf( RBDev.getErrorCode( "HTTP", "DAILYLASER" ) ), RBDev.getErrorMsg( "HTTP", "DAILYLASER" ) );
			}
			else {
				mw.resetAlarm( 0 );
				mw.resetAlarm( 13 );
			}
			
			/*
			 * lettura informazioni app
			 */
			data = null;
			
			int dlI = 0;
			boolean dlB = true;
			String dlT = "<table width='100%' cellspacing='1'>";
			
			dlT = dlT + "<tr bgcolor='gray'>";
			
			dlT = dlT + "<td align='center'><b>Data</b></td>";
			dlT = dlT + "<td align='center'><b>Lunghezza</b></td>";
			
			dlT = dlT + "</tr>";
			
			while ( dlB ) {
				
				if ( RBDev.getTagValue( "HTTP", "DAILYLASER", "data" + dlI ) != null ) {
					
					data = (Map<String, Object>) RBDev.getTagValue( "HTTP", "DAILYLASER", "data" + dlI );
					
					if ( dlI % 2 == 0 )
						dlT = dlT + "<tr bgcolor='#D3D3D3'>";
					else
						dlT = dlT + "<tr bgcolor='#FFFFFF'>";
					
				    try {
						dateTmp = new SimpleDateFormat("yyyyMMdd").parse( data.get( "statDate" ).toString() );
					} catch (ParseException e) {
						e.printStackTrace();
					}  
					
					dlT = dlT + "<td align='right'>" + new SimpleDateFormat("dd/MM/yyyy").format( dateTmp ) + "</td><td align='right'>" + data.get( "laserTime" ) + "</td>";
					dlT = dlT + "</tr>";
				
				}
				else
				{
					
					dlB = false;
					
				}
				
				dlI++;
				
			}
			
			dlT = dlT + "</table>";
			
			mw.setTextValue( "dailyLaser", dlT, "editorPane" );
			
			/*
			 * Set parametri api/statistic/daily/gasTime
			 */
			if ( adrMachine != null && !adrMachine.equals( "" ) ) {
				
				if ( !RBDev.isActive( "HTTP", "DAILYGASOPEN" )) {
					RBDev.activateDevice( "HTTP", "DAILYGASOPEN" );
					try {
						Thread.sleep(100);
					} catch (InterruptedException e) {
						e.printStackTrace();
					}
				}
				params = new HashMap< String, String >();
				params.put( "ip", adrMachine );
				params.put( "startDate", queryStrDate );
				params.put( "endDate", endDate );
				params.put( "appName", appName );
				RBDev.setParams("HTTP", "DAILYGASOPEN", params);
			
			}
			else {
				
				RBDev.deactivateDevice("HTTP", "DAILYGASOPEN" );
				
			}
			
			// set allarme
			if ( RBDev.getErrorStatus( "HTTP", "DAILYGASOPEN" ) ) {
				
				int code = RBDev.getErrorCode( "HTTP", "DAILYGASOPEN" );
				
				if ( RBDev.getErrorCode( "HTTP", "DAILYGASOPEN" ) == 105 )
					mw.setAlarm( 0, String.valueOf( RBDev.getErrorCode( "HTTP", "DAILYGASOPEN" ) ), RBDev.getErrorMsg( "HTTP", "DAILYGASOPEN" ) );
				else
					mw.setAlarm( 14, String.valueOf( RBDev.getErrorCode( "HTTP", "DAILYGASOPEN" ) ), RBDev.getErrorMsg( "HTTP", "DAILYGASOPEN" ) );
			}
			else {
				mw.resetAlarm( 0 );
				mw.resetAlarm( 14 );
			}
			
			/*
			 * lettura informazioni app
			 */
			data = null;
			
			int goI = 0;
			boolean goB = true;
			String goT = "<table width='100%' cellspacing='1'>";
			
			goT = goT + "<tr bgcolor='gray'>";
			
			goT = goT + "<td align='center'><b>Tempo</b></td>";
			goT = goT + "<td align='center'><b>Data</b></td>";
			
			goT = goT + "</tr>";
			
			while ( goB ) {
				
				if ( RBDev.getTagValue( "HTTP", "DAILYGASOPEN", "data" + goI ) != null ) {
					
					data = (Map<String, Object>) RBDev.getTagValue( "HTTP", "DAILYGASOPEN", "data" + goI );
					
					if ( goI % 2 == 0 )
						goT = goT + "<tr bgcolor='#D3D3D3'>";
					else
						goT = goT + "<tr bgcolor='#FFFFFF'>";
					
				    try {
						dateTmp = new SimpleDateFormat("yyyyMMdd").parse( data.get( "statDate" ).toString() );
					} catch (ParseException e) {
						e.printStackTrace();
					}  
					
					goT = goT + "<td align='right'>" + data.get( "gasTime" ) + "</td><td align='right'>" + new SimpleDateFormat("dd/MM/yyyy").format( dateTmp ) + "</td>";
					goT = goT + "</tr>";
				
				}
				else
				{
					
					goB = false;
					
				}
				
				goI++;
				
			}
			
			goT = goT + "</table>";
			
			mw.setTextValue( "dailyGasopen", goT, "editorPane" );
			
			/*
			 * Set parametri api/statistic/daily/runTime
			 */
			if ( adrMachine != null && !adrMachine.equals( "" ) ) {
				
				if ( !RBDev.isActive( "HTTP", "DAILYRUNNING" )) {
					RBDev.activateDevice( "HTTP", "DAILYRUNNING" );
					try {
						Thread.sleep(100);
					} catch (InterruptedException e) {
						e.printStackTrace();
					}
				}
				params = new HashMap< String, String >();
				params.put( "ip", adrMachine );
				params.put( "startDate", queryStrDate );
				params.put( "endDate", endDate );
				params.put( "appName", appName );
				RBDev.setParams("HTTP", "DAILYRUNNING", params);
			
			}
			else {
				
				RBDev.deactivateDevice("HTTP", "DAILYRUNNING" );
				
			}
			
			// set allarme
			if ( RBDev.getErrorStatus( "HTTP", "DAILYRUNNING" ) ) {
				
				if ( RBDev.getErrorCode( "HTTP", "DAILYRUNNING" ) == 105 )
					mw.setAlarm( 0, String.valueOf( RBDev.getErrorCode( "HTTP", "DAILYRUNNING" ) ), RBDev.getErrorMsg( "HTTP", "DAILYRUNNING" ) );
				else
					mw.setAlarm( 15, String.valueOf( RBDev.getErrorCode( "HTTP", "DAILYRUNNING" ) ), RBDev.getErrorMsg( "HTTP", "DAILYRUNNING" ) );
			}
			else {
				mw.resetAlarm( 0 );
				mw.resetAlarm( 15 );
			}
			
			/*
			 * lettura informazioni app
			 */
			data = null;
			
			int rtI = 0;
			boolean rtB = true;
			String rtT = "<table width='100%' cellspacing='1'>";
			
			rtT = rtT + "<tr bgcolor='gray'>";
			
			rtT = rtT + "<td align='center'><b>Tempo Lavoro</b></td>";
			rtT = rtT + "<td align='center'><b>Tempo Inattivita'</b></td>";
			rtT = rtT + "<td align='center'><b>Data</b></td>";
			
			rtT = rtT + "</tr>";
			
			while ( rtB ) {
				
				if ( RBDev.getTagValue( "HTTP", "DAILYRUNNING", "data" + rtI ) != null ) {
					
					data = (Map<String, Object>) RBDev.getTagValue( "HTTP", "DAILYRUNNING", "data" + rtI );
					
					if ( rtI % 2 == 0 )
						rtT = rtT + "<tr bgcolor='#D3D3D3'>";
					else
						rtT = rtT + "<tr bgcolor='#FFFFFF'>";
					
				    try {
						dateTmp = new SimpleDateFormat("yyyyMMdd").parse( data.get( "statDate" ).toString() );
					} catch (ParseException e) {
						e.printStackTrace();
					}  
					
					rtT = rtT + "<td align='right'>" + data.get( "workTime" ) + "</td><td align='right'>" + data.get( "idleTime" ) + "</td><td align='right'>" + new SimpleDateFormat("dd/MM/yyyy").format( dateTmp ) + "</td>";
					rtT = rtT + "</tr>";
				
				}
				else
				{
					
					rtB = false;
					
				}
				
				rtI++;
				
			}
			
			rtT = rtT + "</table>";
			
			mw.setTextValue( "runTime", rtT, "editorPane" );
			
			/*
			 * lettura statistiche macchina
			 */
			data = null;
			
			// -------------------------------------------------------------------------------
			// PUSH TASK
			// -------------------------------------------------------------------------------
			
			/*
			 * set identifier
			 */
			String queryT = "SELECT TOP 1 ID FROM tasks ORDER BY ID DESC";
			Map<Integer, Map<String, Object>> idTasks = mDB.execSql( queryT );
			Long identifier = (long) 0;
			
			if ( idTasks != null && idTasks.get(0) != null && idTasks.get(0).get("ID") != null ) {
				
				identifier = rnd + Long.parseLong( idTasks.get(0).get("ID").toString() );
				
			}
			
			mw.setTextValue( "taskIdentifier", identifier.toString() );
			
			/*
			 * Set parametri 
			 */
			if ( adrMachine != null && !adrMachine.equals( "" ) && ( mw.getPushTask() || sendFileI40 ) ) {
				
				if ( mw.getTextValue( "taskIdentifier" ).equals( "" ) ) {
					
					mw.setTextValue( "taskIdentifier", identifier.toString() );
					
				}
				
				mw.setTextValue( "uploadResult", "Caricamento File in corso..." );
				mw.setBackgroundColor( "uploadResult", Color.WHITE );
				
				RBDev.activateDevice( "HTTP", "PUSHTASK" );
				
				params = new HashMap< String, String >();
				//params.put( "targetMachineIp", adrMachine );
				if ( adrMachine != null )
					params.put( "targetMachineIp", adrMachine );
				params.put( "taskIdentifier", mw.getTextValue( "taskIdentifier" ) );
				params.put( "material", mw.getTextValue( "material" ) );
				params.put( "thickness", mw.getTextValue( "thickness" ) );
				params.put( "taskFile", mw.getTextValue( "taskFile" ) );
				params.put( "count", mw.getTextValue( "count" ) );
				params.put( "taskName", mw.getTextValue( "taskName" ) );
				RBDev.setParams("HTTP", "PUSHTASK", params);
				mw.resetPushTask();
				
				rnd = random.nextLong( 99999 );
				
				sendFileI40 = false;
			
			} else {
				
				if ( sendFileI40 ) {
					
					mw.setTextValue( "uploadResult", "Errore durante caricamento" );
					mw.setBackgroundColor( "uploadResult", Color.RED );
					
					sendFileI40 = false;
				
				}
				
			}
			
			if ( adrMachine == null && mw.getPushTask() ) {
				
				JOptionPane.showMessageDialog(null,
						"Selezionare la Macchina",
					    "Info",
					    JOptionPane.INFORMATION_MESSAGE);
				
				mw.resetPushTask();
				
			}
			
			// attesa
			try {
				Thread.sleep( 1500 );
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
			
			// set allarme
			if ( RBDev.getErrorStatus( "HTTP", "PUSHTASK" ) ) {
				
				String msg = "Errore nel caricamento del File: ";
				msg += RBDev.getErrorCode( "HTTP", "PUSHTASK" );
				msg += " - ";
				msg += RBDev.getErrorMsg( "HTTP", "PUSHTASK" );
				
				mw.setTextValue( "uploadResult", msg );
				mw.setBackgroundColor( "uploadResult", Color.RED );
				
				if ( RBDev.getErrorCode( "HTTP", "PUSHTASK" ) == 105 )
					mw.setAlarm( 0, String.valueOf( RBDev.getErrorCode( "HTTP", "PUSHTASK" ) ), RBDev.getErrorMsg( "HTTP", "PUSHTASK" ) );
				else
					mw.setAlarm( 7, String.valueOf( RBDev.getErrorCode( "HTTP", "PUSHTASK" ) ), RBDev.getErrorMsg( "HTTP", "PUSHTASK" ) );
				
				RBDev.deactivateDevice("HTTP", "PUSHTASK" );
				
				// reset campi
				mw.setTextValue( "taskName", "" );
				mw.setTextValue( "taskFile", "" );
				mw.setTextValue( "taskIdentifier", "" );
				mw.setTextValue( "material", "" );
				mw.setTextValue( "thickness", "" );
				mw.setTextValue( "count", "" );
				mw.setTextValue( "commessa_1", "" );
				mw.setTextValue( "commessa_2", "" );
				mw.setTextValue( "commessa_3", "" );
				mw.setTextValue( "nPezzi_1", "" );
				mw.setTextValue( "nPezzi_2", "" );
				mw.setTextValue( "nPezzi_3", "" );
				
			} else {
				
				mw.resetAlarm( 0 );
				mw.resetAlarm( 7 );
				
			}
			
			if ( RBDev.getTagValue( "HTTP", "PUSHTASK", "status" ) != null ) {
				
				String resPT = (String) RBDev.getTagValue( "HTTP", "PUSHTASK", "status" );
				String csvStr = "";
				int taskID;
				
				if ( resPT.equals( "0" ) ) {
					
					mw.setTextValue( "uploadResult", "File caricato correttamente" );
					mw.setBackgroundColor( "uploadResult", Color.GREEN );
					
					taskPushed = true;
					
					// Inserimento dati nel database
					//mDB = new manageDB();
					
					Map<String, Object> tabFields = new HashMap<String, Object>();
					
					if ( adrMachine != null) {
						
						tabFields.put( "IP", adrMachine );
						csvStr = adrMachine;
						
					} else {
						
						tabFields.put( "IP", " " );
						csvStr = "";
						
					}
					
					SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
					csvStr += "\t" + df.format( new Date() );
					
					tabFields.put( "taskName", mw.getTextValue( "taskName" ) );
					csvStr += "\t" + mw.getTextValue( "taskName" );
				
					tabFields.put( "taskFile", mw.getTextValue( "taskFile" ) );
					csvStr += "\t" + mw.getTextValue( "taskFile" );
				
					tabFields.put( "taskIdentifier", mw.getTextValue( "taskIdentifier" ) );
					csvStr += "\t" + mw.getTextValue( "taskIdentifier" );
				
					tabFields.put( "material", mw.getTextValue( "material" ) );
					csvStr += "\t" + mw.getTextValue( "material" );
				
					tabFields.put( "thickness", mw.getTextValue( "thickness" ) );
					csvStr += "\t" + mw.getTextValue( "thickness" );
				
					tabFields.put( "count", mw.getTextValue( "count" ) );
					csvStr += "\t" + mw.getTextValue( "count" );
					
					if ( mw.getTextValue( "dataPresuntaLavorazione", "JDateChooser" ) != null && !mw.getTextValue( "dataPresuntaLavorazione", "JDateChooser" ).equals( "" ) ) {
						tabFields.put( "presumedDate", mw.getTextValue( "dataPresuntaLavorazione", "JDateChooser" ) );
						csvStr += "\t" + mw.getTextValue( "dataPresuntaLavorazione", "JDateChooser" );
					} else {
						
						csvStr += "\t ";
						
					}
					
					tabFields.put( "gasTime", Integer.parseInt( gasTime ) );
					csvStr += "\t" + gasTime;
					
					tabFields.put( "moveLength", Float.parseFloat( moveLength ) );
					csvStr += "\t" + moveLength;
					
					tabFields.put( "startRate", Float.parseFloat( startRate.replace( "%", "" ) ) );
					csvStr += "\t" + startRate;
					
					tabFields.put( "cutRate", Float.parseFloat( cutRate.replace( "%", "" ) ) );
					csvStr += "\t" + cutRate;
					
					tabFields.put( "laserTime", Integer.parseInt( laserTime ) );
					csvStr += "\t" + laserTime;
					
					tabFields.put( "idleTime", Integer.parseInt( idleTime ) );
					csvStr += "\t" + idleTime;
					
					tabFields.put( "pierceCount", Integer.parseInt( pierceCount ) );
					csvStr += "\t" + pierceCount;
					
					tabFields.put( "cutLength", Float.parseFloat( cutLength ) );
					csvStr += "\t" + cutLength;
					
					if ( !mw.getTextValue( "nLastre" ).equals( "" ) && isNumeric( mw.getTextValue( "nLastre" ) ) ) {
						
						tabFields.put( "nLastre", Integer.parseInt( mw.getTextValue( "nLastre" ) ) );
						csvStr += "\t" + mw.getTextValue( "nLastre" );
						
					} else {
						
						tabFields.put( "nLastre", 0 );
						csvStr += "\t";
						
					}
					
					taskID = mDB.insertData( "tasks", tabFields );
					tabFields = new HashMap<String, Object>();
					
					if ( !mw.getTextValue( "commessa_1" ).equals( "" ) && !mw.getTextValue( "nPezzi_1" ).equals( "" ) && isNumeric( mw.getTextValue( "nPezzi_1" ) ) ) {
						
						tabFields.put( "taskID", taskID );
						
						tabFields.put( "Commessa", mw.getTextValue( "commessa_1" ) );
						csvStr += "\t" + mw.getTextValue( "commessa_1" );
						
						tabFields.put( "nLastre", mw.getTextValue( "nPezzi_1" ) );
						csvStr += "\t" + mw.getTextValue( "nPezzi_1" );
						
						mDB.insertData( "commesseTask", tabFields );
						tabFields = new HashMap<String, Object>();
						
					} else {
						
						csvStr += "\t\t";
						
					}
					
					if ( !mw.getTextValue( "commessa_2" ).equals( "" ) && !mw.getTextValue( "nPezzi_2" ).equals( "" ) && isNumeric( mw.getTextValue( "nPezzi_2" ) )  ) {
						
						tabFields.put( "taskID", taskID );
						
						tabFields.put( "Commessa", mw.getTextValue( "commessa_2" ) );
						csvStr += "\t" + mw.getTextValue( "commessa_2" );
						
						tabFields.put( "nLastre", mw.getTextValue( "nPezzi_2" ) );
						csvStr += "\t" + mw.getTextValue( "nPezzi_1" );
						
						mDB.insertData( "commesseTask", tabFields );
						tabFields = new HashMap<String, Object>();
					
					} else {
						
						csvStr += "\t\t";
						
					}
					
					if ( !mw.getTextValue( "commessa_3" ).equals( "" ) && !mw.getTextValue( "nPezzi_3" ).equals( "" ) && isNumeric( mw.getTextValue( "nPezzi_3" ) )  ) {
					
						tabFields.put( "taskID", taskID );
					
						tabFields.put( "Commessa", mw.getTextValue( "commessa_3" ) );
						csvStr += "\t" + mw.getTextValue( "commessa_3" );
						
						tabFields.put( "nLastre", mw.getTextValue( "nPezzi_3" ) );
						csvStr += "\t" + mw.getTextValue( "nPezzi_3" );
						
						mDB.insertData( "commesseTask", tabFields );
						
					} else {
						
						csvStr += "\t\t";
						
					}
					
					csvStr += "\r\n";
					
					//mDB.shutdown_db();
					
					// salvataggio file
					String pathFile = fileP.getString( "fileCsvPath" ) + "\\inseriti_totale_"+ startDate + ".csv";
			        File f = new File( pathFile );
			        
			        try {
			        	
			        	String headerCsv = "";
			        	if ( !f.exists() )
			        		headerCsv = "IP\tData Inserimento\tNome Task\tTask File\tID Task\tMateriale\tSpessore\tContatore\tData Presunta Lavorazione\tGas Time\t"
			        				+ "Move Length\tStart Rate\tCut Rate\tLaser Time\tIdle Time\tPierce Count\tCut Length\tN. Lastre\tCommessa 1\tn. Pezzi 1\tCommessa 2\tn. Pezzi 2\tCommessa 3\tn. Pezzi 3\r\n";
			        	
						f.createNewFile();
						
						FileWriter fr = new FileWriter( f, true );
						
						if ( headerCsv != "" )
							fr.write( headerCsv );
						
						fr.write( csvStr );
						fr.close();
						
					} catch (IOException e) {
						
						e.printStackTrace();
						
					}
					
				} else {
					
					mw.setTextValue( "uploadResult", "Errore nel caricamento del File" );
					mw.setBackgroundColor( "uploadResult", Color.RED );
					
				}
				
				RBDev.deactivateDevice("HTTP", "PUSHTASK" );
				
				// reset campi
				mw.setTextValue( "taskName", "" );
				mw.setTextValue( "taskFile", "" );
				mw.setTextValue( "taskIdentifier", "" );
				mw.setTextValue( "material", "" );
				mw.setTextValue( "thickness", "" );
				mw.setTextValue( "count", "" );
				mw.setTextValue( "commessa_1", "" );
				mw.setTextValue( "commessa_2", "" );
				mw.setTextValue( "commessa_3", "" );
				mw.setTextValue( "nPezzi_1", "" );
				mw.setTextValue( "nPezzi_2", "" );
				mw.setTextValue( "nPezzi_3", "" );
				mw.setTextValue( "nLastre", "" );

			}
			
			/*
			 * visualizzazione storico
			 */
			dateFormat = new SimpleDateFormat("yyyyMMdd");
		    now = new Date();
		    startDateDB = dateFormat.format(now) + " 00:00:00";
		    endDateDB = dateFormat.format(now) + " 23:59:00";
			
			Map<Integer, Map<String, Object>> histTask;
			String query = "SELECT * FROM tasks WHERE deleted = 0 AND startDate BETWEEN '" + startDateDB + "' AND '" + endDateDB + "'";
			String res = "";
			
			if ( taskPushed || server.getUpdatedData() || mw.getNewHistDay() ) {
				query = "SELECT * FROM tasks ";
				taskPushed = false;
				
				if ( mw.getHistDay() != null && !mw.getHistDay().equals("") ) {
					
					query = query + " WHERE deleted = 0 AND startDate BETWEEN '" + mw.getHistDay() + " 00:00:00' AND '" + mw.getHistDay() + " 23:59:59'";
					
				} else {
					
					query = query + " WHERE deleted = 0 AND ( ( startDate BETWEEN '" + startDateDB + "' AND '" + endDateDB + "' ) OR finished IS NULL OR finished = 0 )";
					
				}
				
				res = "";
				
				//mDB = new manageDB();
				
				histTask = mDB.execSql( query );
				
				if ( histTask != null ) {
					
					res = "<table align='center' width='98%' style='font-family: Dialog' cellpsdding='1' cellspacing='1'>";
					
					res = res + "<tr bgcolor = 'gray'>";
					res = res + "<td><b>IP Macchina</b></td><td><b>taskName</b></td><td><b>taskFile</b></td><td><b>taskIdentifier</b></td><td><b>material</b></td>"
							+ "<td><b>thickness</b></td><td><b>count</b></td><td><b>data lavorazione presunta</b></td><td><b>gasTime</b></td><td><b>moveLength</b></td><td><b>startRate</b></td>"
							+ "<td><b>cutRate</b></td><td><b>laserTime</b></td><td><b>idleTime</b></td><td><b>pierceCount</b></td><td><b>cutLength</b></td>"
							+ "<td><b>finito</b></td><td><b>Data inizio</b></td><td><b>Data fine</b></td><td><b>N. Lastre</b></td><td><b>N. Lavorazioni</b></td><td><b>Elimina</b></td>";
					res = res + "</tr>";
					
					for ( Integer key : histTask.keySet() ) {
						String finito = "NO";
						String endDte = "";
						Map<String, Object> row = histTask.get(key);
						
						if ( row.get( "finished" ) != null && row.get( "finished" ).equals( "1" ) ) {
							res = res + "<tr bgcolor = 'green'>";
							finito = "SI";
						} else if ( row.get( "finished" ) != null && row.get( "finished" ).equals( "2" ) ) {
							res = res + "<tr bgcolor = 'yellow'>";
						} else {
							res = res + "<tr bgcolor = 'orange'>";
						}
						
						if ( row.get( "endDate" ) != null )
							endDte = row.get( "endDate" ).toString();
						
						res = res + "<td>" + row.get( "IP" ) + "</td>"
								+ "<td><b>" + row.get( "taskName" ) + "</b></td>"
								+ "<td>" + row.get( "taskFile" ) + "</td>"
								+ "<td><b>" + row.get( "taskIdentifier" ) + "</b></td>"
								+ "<td>" + row.get( "material" ) + "</td>"
								+ "<td>" + row.get( "thickness" ) + "</td>"
								+ "<td>" + row.get( "count" ) + "</td>"
								+ "<td>" + row.get( "presumedDate" ) + "</td>"
								+ "<td>" + row.get( "gasTime" ) + "</td>"
								+ "<td>" + row.get( "moveLength" ) + "</td>"
								+ "<td>" + row.get( "startRate" ) + "</td>"
								+ "<td>" + row.get( "cutRate" ) + "</td>"
								+ "<td>" + row.get( "laserTime" ) + "</td>"
								+ "<td>" + row.get( "idleTime" ) + "</td>"
								+ "<td>" + row.get( "pierceCount" ) + "</td>"
								+ "<td>" + row.get( "cutLength" ) + "</td>"
								+ "<td>" + finito + "</td>"
								+ "<td>" + row.get( "startDate" ) + "</td>"
								+ "<td>" + endDte + "</td>"
								+ "<td>" + row.get( "nLastre" ) + "</td>"
								+ "<td>" + row.get( "cntLavorazioni" ) + "</td>"
								+ "<td><form action='http://fakeurl.com:" + row.get( "ID" ) + "'><input type='submit' value='X' /></form></td>";
						res = res + "</tr>";
						
						query = "SELECT * FROM commesseTask WHERE taskID = " + row.get( "ID" );
						
						Map<Integer, Map<String, Object>> subRes = mDB.execSql( query );
						
						if ( subRes != null ) {
						
							for ( Integer subkey : subRes.keySet() ) {
								Map<String, Object> subrow = subRes.get(subkey);
								
								res = res + "<tr bgcolor = '#DCDCDC'>"
										+ "<td colspan = '4' bgcolor = '#FFFFFF'></td>"
										+ "<td><b>Commessa:</b></td>"
										+ "<td colspan = '5'>" + subrow.get( "Commessa" ) + "</td>"
										+ "<td colspan = '2'><b>N. Pezzi:</b></td>"
										+ "<td>" + subrow.get( "nLastre" ) + "</td>"
										+ "<td colspan = '2'><b>N. Pezzi Fatti:</b></td>"
										+ "<td>" + subrow.get( "nPezziFatti" ) + "</td>"
										+ "<td><b>Eseguito:</b></td>"
										+ "<td></td>";
								
								if ( subrow.get( "done" ) == null || subrow.get( "done" ).equals( "" ) || subrow.get( "done" ).equals( "0" ) )
									res = res + "<td>NON ESEGUITO</td>";
								else
									res = res + "<td>ESEGUITO</td>";
								
							}
							
						}
						
					}
					
					res =  res + "</table>";
					
					mw.setTextValue( "historyTask", res, "JTextPane");
				
				}
				
				// -------------------------------------------------------------------------------
				// SALVATAGGIO CSV
				// -------------------------------------------------------------------------------
				if ( server.getUpdatedData() ) {
					
					String tID = server.getTaskID();
					String tName = server.getTaskName();
					
					String dl = "";
					
					// -------------------------------------------------------------------------------
					// GET HISTORY
					// -------------------------------------------------------------------------------
					if ( adrMachine != null && !adrMachine.equals( "" ) ) {
						
						tsSateFormat = new SimpleDateFormat("yyyy-MM-dd");
						String  queryHisStrDate = tsSateFormat.format( new Date() );
						String  queryHisEndDate = tsSateFormat.format( new Date(System.currentTimeMillis() + 1000L * 60L * 60L * 24L) );
						
						RBDev.activateDevice( "HTTP", "HISTORY" );
						try {
							Thread.sleep(100);
						} catch (InterruptedException e) {
							e.printStackTrace();
						}

						params = new HashMap< String, String >();
						params.put( "ip", adrMachine );
						params.put( "appName", appName );
						params.put( "startDate", queryHisStrDate );
						params.put( "endDate", queryHisEndDate );
						RBDev.setParams("HTTP", "HISTORY", params);
					
					}
					else {
						
						RBDev.deactivateDevice("HTTP", "HISTORY" );
						
					}
					
					// set allarme
					if ( RBDev.getErrorStatus( "HTTP", "HISTORY" ) ) {
						
						if ( RBDev.getErrorCode( "HTTP", "HISTORY" ) == 105 )
							mw.setAlarm( 0, String.valueOf( RBDev.getErrorCode( "HTTP", "HISTORY" ) ), RBDev.getErrorMsg( "HTTP", "HISTORY" ) );
						else
							mw.setAlarm( 18, String.valueOf( RBDev.getErrorCode( "HTTP", "HISTORY" ) ), RBDev.getErrorMsg( "HTTP", "HISTORY" ) );
					}
					else {
						mw.resetAlarm( 0 );
						mw.resetAlarm( 18 );
					}
					
					try {
						Thread.sleep(5000);
					} catch (InterruptedException e) {
						e.printStackTrace();
					}
					
					// attendo che arrivino i dati dalla API
					if ( RBDev.getDispenseDone( "HTTP", "HISTORY" ) ) {
						
						/*
						 * lettura dati history
						 */
						data = null;
						JSONArray dataHis = null;
						Object part = null;
						JSONObject object = null;
						
						int dhI = 0;
						boolean dhB = true;
						String nameHis = "";
						
						while ( dhB ) {
							
							if ( RBDev.getTagValue( "HTTP", "HISTORY", "data" + dhI ) != null ) {
								
								data = ( Map<String, Object> ) RBDev.getTagValue( "HTTP", "HISTORY", "data" + dhI );
									
								if ( data.get( "Parts" ) != null && !data.get( "Parts" ).equals( "[]" ) ) {
	
									object = new JSONObject( "{ \"parts\": " + data.get( "Parts" ).toString() + "}" );
									
									dataHis = object.getJSONArray( object.keys().next() );
									
									if ( dataHis != null && dataHis.getJSONObject(0) != null && dataHis.getJSONObject(0).get( "Name" ) != null ) {
	
										if ( !dataHis.getJSONObject(0).get( "Name" ).equals("") ) {
											
											nameHis = dataHis.getJSONObject(0).get( "Name" ).toString();
											
											String fn = "";
											String[] fnAr = null;
												
											if ( data.get( "FileName" ) != null ) {
												
												fn = data.get( "FileName" ).toString();
											
												if ( fn != null )
													fnAr = fn.split("\\.");
	
												if ( fnAr != null && fnAr[0] != null ) {
													
													fn = fnAr[0];
													
													dl = data.get( "TimeTaken" ).toString();
													
													String queryHis = "UPDATE tasks SET TempoLav = '" + dl + "' WHERE taskName = '" + tName + "' AND taskFile = '" + fn + "'";
													
													mDB.execSql( queryHis );
												
												}
												
											}
											
										}
										
									}
	
								}
									
							}
							else {
								
								dhB = false;
								
							}
							
							dhI++;
							
						}
						
					}
					
					// AGGIORNAMENTO DATI PRODUZIONE
					query = "UPDATE tasks SET TempoLav = " + dl + " WHERE taskIdentifier = '" + tID + "'";
					
					mDB.execSql( query );
					
					// AGGIORNAMENTO TABELLA SCAMBIO DATI
					
					if ( server.getTaskName() != null ) {
					
						query = "UPDATE tb_ScambioDati SET tempoEsecuzione = " + dl + " WHERE commessa = '" + server.getTaskName() + "'";
						
						mDB.execSql( query );
						
					}
					
					query = "SELECT * FROM tasks WHERE deleted = 0 AND taskIdentifier = '" + tID + "'";
					
					qRes = mDB.execSql( query );
					String csvStr = "";
					
					for ( Integer key : qRes.keySet() ) {
						
						Map<String, Object> row = qRes.get(key);
						
						csvStr = row.get( "IP" ).toString();
						csvStr += "\t" + row.get( "taskName" );
						csvStr += "\t" + row.get( "taskFile" );
						csvStr += "\t" + row.get( "taskIdentifier" );
						csvStr += "\t" + row.get( "material" );
						csvStr += "\t" + row.get( "thickness" );
						csvStr += "\t" + row.get( "count" );
						csvStr += "\t" + row.get( "gasTime" );
						csvStr += "\t" + row.get( "moveLength" );
						csvStr += "\t" + row.get( "startRate" );
						csvStr += "\t" + row.get( "cutRate" );
						csvStr += "\t" + row.get( "laserTime" );
						csvStr += "\t" + row.get( "idleTime" );
						csvStr += "\t" + row.get( "pierceCount" );
						csvStr += "\t" + row.get( "cutLength" );
						csvStr += "\t" + row.get( "finished" );
						csvStr += "\t" + row.get( "presumedDate" );
						csvStr += "\t" + row.get( "startDate" );
						csvStr += "\t" + row.get( "endDate" );
						csvStr += "\t" + row.get( "nLastre" );
						csvStr += "\t" + row.get( "cntLavorazioni" );
						csvStr += "\t" + dl;
						
						query = "SELECT * FROM commesseTask WHERE taskID = " + row.get( "ID" );
						
						Map<Integer, Map<String, Object>> subRes = mDB.execSql( query );
						
						if ( subRes != null ) {
						
							for ( Integer subkey : subRes.keySet() ) {
								Map<String, Object> subrow = subRes.get(subkey);
								
								csvStr += "\t" + subrow.get( "Commessa" );
								csvStr += "\t" + subrow.get( "nLastre" );
								csvStr += "\t" + subrow.get( "nPezziFatti" );
								
							}
							
						} else {
							
							csvStr += "\t\t\t\t\t\t\t\t\t";
							
						}
						
						csvStr += "\r\n";
				
					}
					
					// salvataggio file
					String pathFile = fileP.getString( "fileCsvPath" ) + "\\produzione_"+ startDate + ".csv";
			        File f = new File( pathFile );
			        
			        try {
			        	
			        	String headerCsv = "";
			        	if ( !f.exists() )
			        		headerCsv = "IP\tNome Task\tTask File\tID Task\tMateriale\tSpessore\tContatore\tGas Time\t"
			        				+ "Move Length\tStart Rate\tCut Rate\tLaser Time\tIdle Time\tPierce Count\tCut Length\tFinito\tData Presunta Lavorazione\tData Inizio\tData Fine\tN. Lastre\tN. Lavorazioni\tTempo Lavorazione\tCommessa 1\tn. Pezzi 1\tn. Pezzi fatti 1\tCommessa 2\tn. Pezzi 2\tn. Pezzi fatti 2\tCommessa 3\tn. Pezzi 3\tn. Pezzi fatti 1\r\n";
			        	
						f.createNewFile();
						
						FileWriter fr = new FileWriter( f, true );
						
						if ( headerCsv != "" )
							fr.write( headerCsv );
						
						fr.write( csvStr );
						fr.close();
						
					} catch (IOException e) {
						
						e.printStackTrace();
						
					}
					
				}
				
				server.resetUpdatedData();
				//mDB.shutdown_db();
				
			}
			
			// -------------------------------------------------------------------------------
			// DELETE TASK
			// -------------------------------------------------------------------------------
			if ( adrMachine != null && !adrMachine.equals( "" ) && mw.getDeleteTask() ) {
				
				RBDev.activateDevice("HTTP", "CANCELTASK" );
				
				mw.setTextValue( "deleteResult", "" );
				mw.setBackgroundColor( "deleteResult", Color.WHITE );
				
				params = new HashMap< String, String >();
				params.put( "taskIdentifier", mw.getIdentifier() );
				RBDev.setParams("HTTP", "CANCELTASK", params);
				mw.resetDeleteTask();
			
			}
			
			// set allarme
			if ( RBDev.getErrorStatus( "HTTP", "CANCELTASK" ) ) {
				
				mw.setTextValue( "deleteResult", "Errore durante la cancellazione del task" );
				mw.setBackgroundColor( "deleteResult", Color.RED );
				
				if ( RBDev.getErrorCode( "HTTP", "CANCELTASK" ) == 105 )
					mw.setAlarm( 0, String.valueOf( RBDev.getErrorCode( "HTTP", "CANCELTASK" ) ), RBDev.getErrorMsg( "HTTP", "CANCELTASK" ) );
				else
					mw.setAlarm( 17, String.valueOf( RBDev.getErrorCode( "HTTP", "CANCELTASK" ) ), RBDev.getErrorMsg( "HTTP", "CANCELTASK" ) );
				
				RBDev.deactivateDevice("HTTP", "CANCELTASK" );
				
			} else {
				
				mw.resetAlarm( 0 );
				mw.resetAlarm( 17 );
				
			}
			
			if ( RBDev.getTagValue( "HTTP", "CANCELTASK", "status" ) != null ) {
				
				if ( RBDev.getTagValue( "HTTP", "CANCELTASK", "status" ).equals( "0" ) ) {
					
					mw.setTextValue( "deleteResult", "File cancellato correttamente" );
					mw.setBackgroundColor( "deleteResult", Color.GREEN );
				
					
				} else {
					
					mw.setTextValue( "deleteResult", "Errore nel caricamento del File" );
					mw.setBackgroundColor( "deleteResult", Color.RED );
					
				}
				
			}
			
			// -------------------------------------------------------------------------------
			// ASSIGN TASK
			// -------------------------------------------------------------------------------
			if ( adrMachine != null && !adrMachine.equals( "" ) && mw.getAssignTask() ) {
				
				RBDev.activateDevice("HTTP", "ASSIGNTASK" );
				
				params = new HashMap< String, String >();
				params.put( "taskIdentifier", mw.getTextValue( "taskNameAT" ) );
				params.put( "machineIp", adrMachine );
				RBDev.setParams("HTTP", "ASSIGNTASK", params);
				mw.resetAssignTask();
			
			}
			
			// set allarme
			if ( RBDev.getErrorStatus( "HTTP", "ASSIGNTASK" ) ) {
				
				mw.setTextValue( "assignResult", "Errore durante l'assegnazione del task" );
				mw.setBackgroundColor( "assignResult", Color.RED );
				
				if ( RBDev.getErrorCode( "HTTP", "ASSIGNTASK" ) == 105 )
					mw.setAlarm( 0, String.valueOf( RBDev.getErrorCode( "HTTP", "ASSIGNTASK" ) ), RBDev.getErrorMsg( "HTTP", "ASSIGNTASK" ) );
				else
					mw.setAlarm( 18, String.valueOf( RBDev.getErrorCode( "HTTP", "ASSIGNTASK" ) ), RBDev.getErrorMsg( "HTTP", "ASSIGNTASK" ) );
				
				RBDev.deactivateDevice("HTTP", "ASSIGNTASK" );
				
			} else {
				
				mw.resetAlarm( 0 );
				mw.resetAlarm( 18 );
				
			}
			
			if ( RBDev.getTagValue( "HTTP", "ASSIGNTASK", "status" ) != null ) {
				
				if ( RBDev.getTagValue( "HTTP", "ASSIGNTASK", "status" ).equals( "0" ) ) {
					
					mw.setTextValue( "assignResult", "File assegnato correttamente" );
					mw.setBackgroundColor( "assignResult", Color.GREEN );
				
					
				} else {
					
					mw.setTextValue( "assignResult", "Errore nell'assegnazione del File" );
					mw.setBackgroundColor( "assignResult", Color.RED );
					
				}
				
			}
			
			/*
			 * tempo di attesa ciclo infinito
			 */
			try {
				Thread.sleep(100);;
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
			
			cicloRun = mw.isRunning();
			
		}
		
		mDB.shutdown_db();
		
		System.exit(0);

	}
	
	/*
	 * Verifica se una stringa � un numero
	 */
	public static boolean isNumeric(String str) {
		
		try {
			
			Double.parseDouble(str);
			return true;
		
		} catch(NumberFormatException e) {
			
			return false;
		
		} 

	}
}
