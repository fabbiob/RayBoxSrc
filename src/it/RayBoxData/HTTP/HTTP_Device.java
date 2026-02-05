package it.RayBoxData.HTTP;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.TimeUnit;

import org.apache.commons.codec.digest.DigestUtils;
import it.RayBoxData.Utils.Error_handler;
import it.RayBoxData.Device.device;
import okhttp3.HttpUrl;
import okhttp3.HttpUrl.Builder;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import org.json.*;

public class HTTP_Device implements device {
	private String  machineIp;
	private String  machinePort;
	private String  token;
	private String  secret;
	private int updateTime;
	private String  apiReq;
	private String  mt;
	private String  method;
	private Request request = null;
	private boolean isConnected = false;
	private Map<String, String>   confParams = new HashMap<String, String>();
	private Map<String,Object> fields = new HashMap<String, Object>();
	private boolean commError = false;
	private boolean commOk    = false;
	private int commErrorCode = 0;
	private String commErrorMsg = "";
	private boolean deviceActive = false;
	
	public HTTP_Device( Object[] conData ) {
		
		machineIp      = (String) conData[0];
		machinePort    = (String) conData[1];
		token          = (String) conData[2];
		secret         = (String) conData[3];
		updateTime     = (int)    conData[4];
		apiReq         = (String) conData[5];
		mt             = (String) conData[6];
		method         = (String) conData[7];
		
	}

	@Override
	public void defineTags(HashMap<String, String> tags) {
		return;
	}

	@Override
	public void connect() {
		
		isConnected = true;
		
	}

	@Override
	public boolean isConnect() {
		return isConnected;
	}

	@Override
	public void dispense() {
		Response     response  = null;
		OkHttpClient client    = new OkHttpClient()
				.newBuilder()
				.connectTimeout(90, TimeUnit.SECONDS)
				.readTimeout(90, TimeUnit.SECONDS)
				.build();
		String       result    = "";
		MediaType    mediaType = null;
		long         ts        = System.currentTimeMillis();
		String       sign      = calcSign(token, secret, ts);
		String       url       = machineIp; // + ":" + machinePort + "/api/" + apiReq;
		RequestBody  body      = null;
		
		/*
		 * Set bit info sullo stato della connessione
		 */
		commError = false;
		commOk    = false;
		commErrorCode = 0;
		commErrorMsg = "";
		
		/*
		 * interrompe la funzione 
		 */
		if ( !deviceActive ) {
			
			return;
			
		}
		
		if ( machinePort != null && !machinePort.equals("") )
			url += ":" + machinePort + "/" + apiReq;
		else
			url += "/" + apiReq;
		
		//System.out.println( "avvio richiesta " + url );
		
		/*
		 * verifica che i parametri siano corretti
		 */
		if ( method == null || method.equals("") ) {
			isConnected = false;
			commError = true;
			commErrorCode = 100;
			return;
		}
		
		if ( apiReq == null || apiReq.equals("") ) {
			isConnected = false;
			commError = true;
			commErrorCode = 101;
			return;
		}
		
		if ( mt == null || mt.equals("") ) {
			mt = "application/json";
		}

		mediaType = MediaType.parse(mt);
		
		if (confParams == null ) {
			isConnected = false;
			commError = true;
			commErrorCode = 102;
			return;
		}
		
		/*
		 * viene generata la richiesta da fare al server
		 */
		if ( method.equals("POST") ) {
			
			File sourceFile = null;
			String filePath = confParams.get( "taskFile" );
			
			if ( mt.equals("multipart/form-data") && filePath != null && !filePath.equals("") ) {
				
				sourceFile = new File( filePath );
				String fileName = sourceFile.getName();
				String targetMachineIp = "";
				
				if ( confParams.get( "targetMachineIp" ) != null )
					targetMachineIp = confParams.get( "targetMachineIp" );
				
				MultipartBody requestBody = new MultipartBody.Builder().setType(MultipartBody.FORM)
		                .addFormDataPart("taskFile", fileName, RequestBody.create(sourceFile, mediaType))
		                .addFormDataPart("targetMachineIp", targetMachineIp)
		                .addFormDataPart("material", confParams.get( "material" ))
		                .addFormDataPart("thickness", confParams.get( "thickness" ))
		                .addFormDataPart("taskIdentifier", confParams.get( "taskIdentifier" ))
		                .addFormDataPart("count", confParams.get( "count" ))
		                .addFormDataPart("taskName", confParams.get( "taskName" ))
		                .build();
				 
				request = new Request.Builder()
			            .url(url)
						.header("token", token)
						.addHeader("sign", sign)
						.addHeader("timestamp", Long.toString(ts) )
						.addHeader("Content-Type", mt)
			            .post(requestBody)
			            .build();
				
			} else {
				
				body = RequestBody.create( new JSONObject(confParams).toString(), mediaType );
				
				if ( body != null )
					request = new Request.Builder()
							.url(url)
							.method(method, body)
							.header("token", token)
							.addHeader("sign", sign)
							.addHeader("timestamp", Long.toString(ts) )
							.addHeader("Content-Type", mt)
							.build();
			}
		}
		
		if ( method.equals("GET") ) {
			
			Builder urlBuild = HttpUrl.parse( url ).newBuilder();
			
			for (Entry<String, String> entry : confParams.entrySet()) {
			    
				urlBuild.addQueryParameter(entry.getKey(), entry.getValue());
				
			}
			
			HttpUrl urlGET = urlBuild.build();
			
			request = new Request.Builder()
					.url(urlGET)
					.method(method, null)
					.header("token", token)
					.addHeader("sign", sign)
					.addHeader("timestamp", Long.toString(ts) )
					.addHeader("Content-Type", mt)
					.build();
		}
		
		//System.out.println( request );
		
		if ( request == null ) {
			isConnected = false;
			commError = true;
			commErrorCode = 103;
			return;
		}
		
		/*
		 * viene inviata la richiesta
		 */
		try {
			response = client.newCall(request).execute();
		} catch (IOException e) {
			Error_handler.handler("apiRequest errore nell'invio della richiesta al server: ", 0, e.getStackTrace(), false);
			isConnected = false;
			commError = true;
			commErrorCode = 104;
			commErrorMsg = "Time Out";
			return;
		}
		
		if (!response.isSuccessful()) {
		    response.close();
		}
		
		/*
		 * attesa risposta dal server
		 */
		if (response == null || response.code() != 200 ) {
			isConnected = false;
			commError = true;
			commErrorCode = 105;
			commErrorMsg = "Errore di comunicazione";
			return;
		} else {
			try {
				result = response.body().string();
			} catch (IOException e) {
				Error_handler.handler("apiRequest errore nella ricezione della risposta dal server: ", 0, e.getStackTrace(), false);
			}
		}
		
		/*
		 * lettura dati d Json
		 */
		JSONObject object = new JSONObject(result);
		
		/*
		 * lettura di tutti i campi
		 */
		parseJSON( object, fields );
		
		/*
		 * Verifica codice di ritorno
		 */
		if ( fields.get( "status" ) == null || fields.get( "msg" ) == null  ) {
			
			commError = true;
			commErrorCode = 106;
			return;
			
		}
		
		String sts = fields.get( "status" ).toString();
		String msg = fields.get( "msg" ).toString();
		
		if ( !sts.equals("0") || !msg.equals("OK") ) {
			
			commError = true;
			commErrorCode = Integer.parseInt( sts );
			commErrorMsg = msg;
			return;
			
		}
		
		/*
		 * dati ricevuti correttamente
		 */
		commOk = true;
		
		// una volta ricevuti i dati viene resettato il bit di connessione avvenuta
		isConnected = false;

	}

	@Override
	public int getUpdateTime() {
		return updateTime;
	}

	@Override
	public Object getTagValue(String TagName) {
		
 		if ( deviceActive == true && fields != null && fields.get(TagName) != null && !TagName.equals("") )
			return fields.get(TagName);
		
		return null;
	}

	@Override
	public void setTagValue(String TagName, Object value) {
		
	}

	@Override
	public void close() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void activateDevice() {
		
		deviceActive = true;
		
	}

	@Override
	public void deactivateDevice() {
		
		deviceActive = false;
		
	}

	@Override
	public boolean isActive() {

		return deviceActive;
		
	}

	@Override
	public void setParams( Object params ) {
		
		if ( params != null )
			confParams = (Map<String, String>) params;
		
	}
	
	@Override
	public boolean getErrorStatus() {
		boolean retVal = false;
		
		if ( deviceActive )
			retVal = commError;
		
		return retVal;
	}
	
	@Override
	public int getErrorCode() {
		int retVal = 0;
		
		if ( deviceActive )
			retVal = commErrorCode;
		
		return retVal;
	}
	
	@Override
	public String getErrorMsg() {
		String retVal = "";
		
		if ( deviceActive )
			retVal = commErrorMsg;
		
		return retVal;
	}
	
	public boolean getDispenseDone() {
		
		return commOk;
		
	}
	
	/*
	 * genera la firma da mandare al server
	 */
	private String calcSign(String tk, String sc, long ts) {
		String signStr = "timestamp=" + ts + "&token=" + tk + "&secret=" + sc;
		
		return DigestUtils.md5Hex(signStr.getBytes());
	}
	
	/*
	 * funzione che fa i parse dei dati nel JSON
	 */
	private Map<String,Object> parseJSON (JSONObject json, Map<String,Object> out ) throws JSONException {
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

}
