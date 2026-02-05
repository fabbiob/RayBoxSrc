package it.RayBoxData.Utils;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.net.InetAddress;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.TimeUnit;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import it.RayBoxData.DB.manageDB;
import okhttp3.mockwebserver.Dispatcher;
import okhttp3.mockwebserver.MockResponse;
import okhttp3.mockwebserver.MockWebServer;
import okhttp3.mockwebserver.RecordedRequest;

public class listenServer {
	private MockWebServer server;
	private boolean dataUpdated = false;
	private String query = "";
	private String FinishBy = "";
	private String taskName = "";
	private String startTime = "";
	private String finishTime = "";
	private String material = "";
	private String taskIdentifier = "";
	private String thickness = "";
	private readWriteExcel rwE = new readWriteExcel();

	private Dispatcher dispatcher = new Dispatcher() {

		@Override
		public MockResponse dispatch(RecordedRequest request) throws InterruptedException {
			String result = "";
			String urlP = "0";
			String count = "0";
			SimpleDateFormat inDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
			SimpleDateFormat outDateFormat = new SimpleDateFormat("yyyyMMdd HH:mm:ss");
			
			Map<String,Object> fields = new HashMap<String, Object>();
			JSONObject object = null;
			
			/*
			 * lettura info
			 */
			if (request != null ) {
				
				result = request.getBody().readUtf8();

				
			}
			
			/*
			 * lettura dati d Json
			 */
			if ( !result.equals( "" ) )
				object = new JSONObject(result);
			
			/*
			 * lettura di tutti i campi
			 */
			if ( object != null )
				parseJSON( object, fields );
			
			// Inserimento dati nel database
			manageDB mDB = new manageDB();
			
			switch (request.getPath()) {
				case "/endTask":
				
					if ( !result.equals( "" ) ) {
						
						if ( fields.get( "finishBy" ) != null )
							FinishBy = fields.get( "finishBy" ).toString();
						if ( fields.get( "taskName" ) != null )
							taskName = fields.get( "taskName" ).toString();
						if ( fields.get( "finishTime" ) != null )
							finishTime = fields.get( "finishTime" ).toString();
						if ( fields.get( "material" ) != null )
							material = fields.get( "material" ).toString();
						if ( fields.get( "taskIdentifier" ) != null )
							taskIdentifier = fields.get( "taskIdentifier" ).toString();
						if ( fields.get( "thickness" ) != null )
							thickness = fields.get( "thickness" ).toString();
						
						finishTime = outDateFormat.format( new Date() );
						
						query = "SELECT * FROM tasks WHERE taskIdentifier = '" + taskIdentifier + "' AND taskName = '" + taskName + "'";
						
						Map<Integer, Map<String, Object>> res = mDB.execSql( query );
						String tf = "";

						if ( res != null && res.get(0) != null ) {
						
							int tID = Integer.parseInt( res.get(0).get( "ID" ).toString() );
							int nLastre = 0;
							
							if ( res.get(0).get( "nLastre" ) != null)
								nLastre = Integer.parseInt( res.get(0).get( "nLastre" ).toString() );
							
							if ( res.get(0).get( "taskFile" ).toString() != null)
								tf = res.get(0).get( "taskFile" ).toString();
							
							if ( res.get(0).get( "count" ).toString() != null)
								count = res.get(0).get( "count" ).toString();
							
							query = "SELECT ISNULL( SUM(nLastre), 1 ) AS s FROM commesseTask WHERE taskID = "  + tID;
							res = mDB.execSql( query );
							
							int nPezzi = 0;
							
							if (res != null )
								nPezzi = Integer.parseInt( res.get(0).get("s").toString() ) * nLastre;
							
							query = "UPDATE tasks SET cntLavorazioni = cntLavorazioni + ( SELECT ISNULL( SUM(nLastre), 1 ) AS s FROM commesseTask WHERE taskID = '"  + tID + "' ) WHERE ID = " + tID;
							mDB.execSql( query );
							
							query = "UPDATE commesseTask SET nPezziFatti = nPezziFatti + nLastre FROM commesseTask WHERE taskID = "  + tID;
							mDB.execSql( query );
							
							query = "SELECT cntLavorazioni, startDate FROM tasks WHERE ID = " + tID;
							
							res = mDB.execSql( query );
							
							int pl = 0; 
							
							if ( res != null )
								pl = Integer.parseInt( res.get(0).get("cntLavorazioni").toString() );
							
							startTime = res.get(0).get("startDate").toString();
							
							if ( pl >= nPezzi ) {
								
								query = "UPDATE tasks SET finished = 1, endDate = '" + finishTime + "' WHERE ID = " + tID;
								mDB.execSql( query );
								
								query = "UPDATE commesseTask SET done = 1 WHERE taskID = " + tID;
								mDB.execSql( query );
								
							} else {
								
								query = "UPDATE tasks SET finished = 2 WHERE ID = " + tID;
								mDB.execSql( query );
								
							}
							
							// tabella comunicazione con gestionale
							query = "UPDATE tb_ScambioDati SET dataEsecuzione = '" + finishTime + "' WHERE commessa = '" + taskName + "'";
							
							mDB.execSql( query );
							
							dataUpdated = true;
							
							System.out.println( "Modifica file excel " + taskName );
							
							int rn = -1;
							
							try {
								rn = rwE.findCell( taskName );
							} catch( Exception e ) {
								
							}
							
							if ( rn != -1 ) {
								
								rwE.writeCell(rn, 2, tf );
								rwE.writeCell(rn, 3, "eseguito" );
								
								System.out.println( "File excel modificato " );
								
							}
							
						}
						
					}
					
					mDB.shutdown_db();
					
//					// creazione file CSV
//					File f = new File( "C:\\Users\\Baldissin\\Documents\\I40\\" + "Rlav" + taskIdentifier + ".csv" );
//					
//					try {
//						String csvStr = "id;inizio task;fine task;tempo esecuzione;not used;articolo;qta;\r\n";
//						
//						csvStr = csvStr + taskIdentifier + ";" + startTime + ";" + inDateFormat.format( new Date() ) + "; ; ;" + taskName + ";" + count;
//						
//						FileWriter fr = new FileWriter( f, true );
//						fr.write( csvStr );
//						fr.close();
//						
//					} catch (IOException e) {
//						
//						e.printStackTrace();
//						
//					}
					
					return new MockResponse()
					      .setResponseCode(200)
					      .setBody("{\"data\":\"\"}")
						      .throttleBody(1024, 5, TimeUnit.SECONDS);
					
				default:
					
					//urlP = request.getRequestUrl().queryParameterName(0);
				
					if ( !urlP.equals( "" ) ) {
						
						int tID = Integer.parseInt(urlP);
						
						finishTime = outDateFormat.format( new Date() );
						
						query = "SELECT * FROM tasks WHERE ID = " + urlP;
						
						Map<Integer, Map<String, Object>> res = mDB.execSql( query );
						
						if ( res != null && res.get(0) != null ) {
							int nLastre = 0;
							
							if ( res.get(0).get( "nLastre" ) != null)
								nLastre = Integer.parseInt( res.get(0).get( "nLastre" ).toString() );
							
							query = "SELECT ISNULL( SUM(nLastre), 1 ) AS s FROM commesseTask WHERE taskID = "  + tID;
							res = mDB.execSql( query );
							
							int nPezzi = 0;
							
							if ( res != null )
								nPezzi = Integer.parseInt( res.get(0).get("s").toString() ) * nLastre;
							
							query = "UPDATE tasks SET cntLavorazioni = cntLavorazioni + ( SELECT ISNULL( SUM(nLastre), 1 ) AS s FROM commesseTask WHERE taskID = '"  + tID + "' ) WHERE ID = " + tID;
							mDB.execSql( query );
							
							query = "UPDATE commesseTask SET nPezziFatti = nPezziFatti + nLastre FROM commesseTask WHERE taskID = "  + tID;
							mDB.execSql( query );
							
							query = "SELECT cntLavorazioni FROM tasks WHERE ID = " + tID;
							
							res = mDB.execSql( query );
							
							int pl = 1; //Integer.parseInt( res.get(0).get("cntLavorazioni").toString() );
							
							if ( res != null && res.get(0).get("cntLavorazioni") != null )
								pl = Integer.parseInt( res.get(0).get("cntLavorazioni").toString() );
							
							if ( pl >= nPezzi ) {
								
								query = "UPDATE tasks SET finished = 1, endDate = '" + finishTime + "' WHERE ID = " + tID;
								mDB.execSql( query );
								
								query = "UPDATE commesseTask SET done = 1 WHERE taskID = " + tID;
								mDB.execSql( query );
								
							} else {
								
								query = "UPDATE tasks SET finished = 2 WHERE ID = " + tID;
								mDB.execSql( query );
								
							}
							
							dataUpdated = true;
							
						}
						
					}
					
					mDB.shutdown_db();
					
//					return new MockResponse()
//						      .setResponseCode(200)
//						      .setBody("{\"data\":\"\"}")
//							      .throttleBody(1024, 5, TimeUnit.SECONDS);
			}
		
			mDB.shutdown_db();
			
			return new MockResponse().setResponseCode(404);
		}
	};
			  
	/*
	 * funzione che fa i parse dei dati nel JSON
	 */
	private static Map<String,Object> parseJSON (JSONObject json, Map<String,Object> out ) throws JSONException {
		Iterator<String> keys = json.keys();
	    
	    while(keys.hasNext()){
	        String key = keys.next();
	        Object val = null;
	        
	        try{
	        	JSONArray valueAr = json.getJSONArray(key);
	        	
	        	for (int i = 0; i < valueAr.length(); ++i) {
	        		Map<String,Object> outTemp = new HashMap<String, Object>();
	        		
	        	    JSONObject value = valueAr.getJSONObject(i);
	        	    parseJSON(value,outTemp);
	        	    out.put(key + i, outTemp);
	        	}
	        	
	        }
	        catch(Exception e) {
	        	// errore
	        }
	        
	        try{
	        	
	        	JSONObject value = json.getJSONObject(key);
	        	parseJSON(value,out);
	        	
	        }
	        catch(Exception e) {	
	
	            val = json.get(key);
	            
	        }
	
	        if(val != null){
	            out.put(key,val.toString());
	        }
	    }
	    return out;
	}

	public void setUp() throws IOException {
		MyProperties serP = new MyProperties( "config/Server.properties" );
		String ipAdr = serP.getString( "server.IP" );
		int port = serP.getInt( "server.Port" );
		
		server = new MockWebServer();
		server.setDispatcher(dispatcher);
		
		InetAddress ip = InetAddress.getByName( ipAdr );
		server.start(ip, port);
	}
	
	public boolean getUpdatedData() {
		
		return dataUpdated;
		
	}
	
	public void resetUpdatedData() {
		
		dataUpdated = false;
		
	}
	
	public String getTaskID() {
		
		return taskIdentifier;
		
	}
	
	public String getTaskName() {
		
		return taskName;
		
	}
    
}
