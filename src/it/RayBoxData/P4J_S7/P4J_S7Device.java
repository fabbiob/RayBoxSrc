package it.RayBoxData.P4J_S7;

import java.util.HashMap;
import java.util.Map.Entry;
import java.util.concurrent.ExecutionException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.apache.plc4x.java.PlcDriverManager;
import org.apache.plc4x.java.api.PlcConnection;
import org.apache.plc4x.java.api.exceptions.PlcConnectionException;
import org.apache.plc4x.java.api.messages.PlcReadRequest;
import org.apache.plc4x.java.api.messages.PlcReadResponse;
import org.apache.plc4x.java.api.messages.PlcWriteRequest;
import it.RayBoxData.Device.device;

public class P4J_S7Device implements device {
	private PlcConnection connector;
	private PlcReadRequest.Builder builder = null;
	private PlcReadRequest readRequest = null;
	private PlcReadResponse response = null;
	private HashMap<String, String> S7Tags = new HashMap<String, String>();
	private HashMap<String, P4J_S7Tag> P4J_S7Tags = new HashMap<String, P4J_S7Tag>();
	private String host;
	private int Rack;
	private int Slot;
	private int UpdateTime = 500;
	
	public P4J_S7Device( Object[] conData ) {
		
		host = (String) conData[0];
		Rack = (int) conData[1];
		Slot = (int) conData[2];
		
		if ( conData[3] != null && (int) conData[3] > 0 ) {
			
			UpdateTime = (int) conData[3];
			
		}
		
	}

	@Override
	public void defineTags(HashMap<String, String> tags) {
		
		S7Tags = tags;
		
	}

	@Override
	public void connect() {
		
		String connectionString = "s7://" + host + "?remote-rack=" + Rack + "&remote-slot=" + Slot;
		//String connectionString = "s7://" + host + "/" + Rack + "/" + Slot;

		try {
			
			connector = new PlcDriverManager().getConnection( connectionString );
			
		} catch (PlcConnectionException e) {
			
			e.printStackTrace();
			
		}
		
		if ( connector.isConnected() ) {
			
			/*
			 * creazione builder
			 */
			builder = connector.readRequestBuilder();
			
			for (Entry<String, String> tag : S7Tags.entrySet()) {
		    	String tagName  = tag.getKey();
		    	String tagValue = tag.getValue();
		    	String tagDT    = null;
		    	Integer DB      = null;
		    	Integer DBByte  = null;
		    	Integer DBBit   = 0;
	    		Pattern p;
	    		Matcher m;
	    		
	    		/*
	    		 * lettura DB
	    		 */
	    		p = Pattern.compile( "^DB(.*?)\\.DB" );
	    		m = p.matcher(tagValue);  
	    		
	            if ( m.find() ) {
	            	
	                DB = Integer.parseInt( m.group( 1 ) );
	                
	            }
	            
	            /*
	             * lettura tipo di dato
	             */
	    		p = Pattern.compile( "\\.DB([a-zA-Z])[0-9]" );
	    		m = p.matcher(tagValue); 
	    		
	            if ( m.find() ) {
	            	
	            	tagDT = m.group( 1 );
	                
	            }
	            
	            /*
	             * lettura Byte e bit
	             */
	            if ( tagDT.equals( "X" ) ) {
	            	
		    		p = Pattern.compile( "\\.DBX(.*)\\." );
		    		m = p.matcher(tagValue); 
		    		
		            if ( m.find() ) {
		            	
		            	DBByte = Integer.parseInt( m.group( 1 ) );
		                
		            }
		            
		    		p = Pattern.compile( "\\.DBX(.*)\\." );
		    		m = p.matcher(tagValue); 
		    		
		            if ( m.find() ) {
		            	
		            	DBBit =Integer.parseInt( tagValue.substring(tagValue.length() - 1) );
		                
		            }
	            	
	            }
	            else {
	            	
		    		p = Pattern.compile( "\\.DB" + tagDT + "(.*)$" );
		    		m = p.matcher(tagValue); 
		    		
		            if ( m.find() ) {
		            	
		            	DBByte = Integer.parseInt( m.group( 1 ) );
		                
		            }
	            	
	            }
	            
	            /*
	             * Memorizzazione dati tag
	             */
	            if ( tagName != null && DB != null && DBByte != null && connector != null ) {
	            	
	            	P4J_S7Tag tmpTag = new P4J_S7Tag();
		            tmpTag.tagName     = tagName;
		            tmpTag.tagDataType = tagDT;
		            tmpTag.DB          = DB;
		            tmpTag.DBByte      = DBByte;
		            tmpTag.DBBit       = DBBit;
	            	
	            	switch ( tagDT ) {
	                case "X":
	                	
	                	tmpTag.S7Tag = "%DB" + DB + ".DBX" + DBByte + "." + DBBit + ":BOOL";
	            		builder.addItem( tagName, "%DB" + DB + ".DBX" + DBByte + "." + DBBit + ":BOOL" );
	            		
	            		break;
	                case "B":
	                	
	                	tmpTag.S7Tag = "%DB" + DB + ".DBB" + DBByte + ":BYTE";
	                	builder.addItem( tagName, "%DB" + DB + ".DBB" + DBByte + ":BYTE" );
	                	
	                	break;
	                case "C":
	                	
	                	tmpTag.S7Tag = "%DB" + DB + ".DBB" + DBByte + ":CHAR";
	                	builder.addItem( tagName, "%DB" + DB + ".DBB" + DBByte + ":CHAR" );
	                	
	                	break;
	                case "W":
	                	
	                	tmpTag.S7Tag = "%DB" + DB + ".DBW" + DBByte + ":WORD";
	                	builder.addItem( tagName, "%DB" + DB + ".DBW" + DBByte + ":WORD" );
	                	
	                	break;
	                case "D":
	                	
	                	tmpTag.S7Tag = "%DB" + DB + ".DBD" + DBByte + ":DWORD";
	                	builder.addItem( tagName, "%DB" + DB + ".DBD" + DBByte + ":DWORD" );
	                	
	                	break;
	                case "I":
	                	
	                	tmpTag.S7Tag = "%DB" + DB + ".DBW" + DBByte + ":INT";
	                	builder.addItem( tagName, "%DB" + DB + ".DBW" + DBByte + ":INT" );
	                	
	                	break;
	                case "R":
	                	
	                	tmpTag.S7Tag = "%DB" + DB + ".DBD" + DBByte + ":REAL"; 
	                	builder.addItem( tagName, "%DB" + DB + ".DBD" + DBByte + ":REAL" );
	                	
	                	break;
	            	}
	            	
	            	P4J_S7Tags.put( tagName, tmpTag );
	            
	            }
				
			}
			
        	/*
        	 * lettura tags
        	 */
        	readRequest = builder.build();
			
		}
		
	}

	@Override
	public boolean isConnect() {
		
		if ( connector != null)
			
			return connector.isConnected();
		
		return false;
		
	}

	@Override
	public void dispense() {
		
		if ( readRequest != null ) {
			
			try {
				response = readRequest.execute().get();
			} catch (InterruptedException e) {
				
				e.printStackTrace();
			} catch (ExecutionException e) {
				
				e.printStackTrace();
			}
			
		}
		
	}

	@Override
	public int getUpdateTime() {

		return UpdateTime;
		
	}

	@Override
	public Object getTagValue(String TagName) {
		
		if ( response != null ) {
			
			return response.getObject( TagName );
			
		}
		
		return null;
		
	}

	@Override
	public void setTagValue(String TagName, Object value) {
		
		if ( connector != null ) {
			
			PlcWriteRequest.Builder rBuilder = connector.writeRequestBuilder();
			rBuilder.addItem( TagName, P4J_S7Tags.get( TagName ).S7Tag, value);
			PlcWriteRequest writeRequest = rBuilder.build();
			
			try {
				writeRequest.execute().get();
			} catch (InterruptedException e) {
	
				e.printStackTrace();
				
			} catch (ExecutionException e) {
	
				e.printStackTrace();
				
			}
			
		}
		
	}

	@Override
	public void close() {
		
		try {
			connector.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}

	@Override
	public void activateDevice() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void deactivateDevice() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public boolean isActive() {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public void setParams(Object params) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public boolean getErrorStatus() {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public int getErrorCode() {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public boolean getDispenseDone() {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public String getErrorMsg() {
		// TODO Auto-generated method stub
		return null;
	}

}
