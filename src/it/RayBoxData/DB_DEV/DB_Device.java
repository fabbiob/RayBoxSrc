package it.RayBoxData.DB_DEV;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.HashMap;
import it.RayBoxData.Device.device;

public class DB_Device implements device {
	
	private String jdbcDriver = "";
	private String dbUrl      = "";
	private String un = "";
	private String pw = "";
	private Connection conn = null;
	private Statement stmt = null;
	private HashMap<String, String> DBTags = new HashMap<String, String>();
	private HashMap<String, DBTag> Tags = new HashMap<String, DBTag>();
	private boolean isConnect = false;
	private int updateTime = 100;
	private int errorCode = 0;
	
	public DB_Device( Object[] conData ) {
		
		jdbcDriver = (String) conData[0];
		dbUrl      = (String) conData[1];
		un         = (String) conData[2];
		pw         = (String) conData[3];
		updateTime = Integer.parseInt( (String) conData[4] );
		
	}

	@Override
	public void defineTags(HashMap<String, String> tags) {
		
		DBTags = tags;
		
	}

	@Override
	public void connect() {
		String KeyTmp = "";
		String ValTmp = "";
		
		try {
			
			Class.forName( jdbcDriver );
			conn = DriverManager.getConnection( dbUrl, un, pw );
			stmt = conn.createStatement();
			
			isConnect = true;
			
		} catch (ClassNotFoundException e) {

			e.printStackTrace();
			
		} catch (SQLException e) {

			e.printStackTrace();
			
		}
		
		if ( isConnect ) {
			
			for (var tag : DBTags.entrySet()) {
				DBTag tmpTag = new DBTag();
				
				KeyTmp = tag.getKey();
				ValTmp = tag.getValue();
				 
				tmpTag.tableName = ValTmp.split( "\\." )[0] != null ? ValTmp.split( "\\." )[0] : "";
				tmpTag.fieldName = ValTmp.split( "\\." )[1] != null ? ValTmp.split( "\\." )[1] : "";
				tmpTag.tagName = KeyTmp;
				
				Tags.put( KeyTmp, tmpTag );
				
			}
			
		}
		
	}

	@Override
	public boolean isConnect() {
		
		return isConnect;
		
	}

	@Override
	public void dispense() {
		String KeyTmp = "";
		ResultSet result = null;
		
        for ( var tag : Tags.entrySet() ) {
        	
        	String query = "SELECT * FROM ##TABLE##";
        	String tv = tag.getValue().fieldName;
        	
        	query = query.replace( "##FIELD##", tv );
        	query = query.replace( "##TABLE##",tag.getValue().tableName );

        	try {
        		int cNum = 0;
        		int index = 0;
        		String cName = "";
        		String cValue = "";
        		ResultSetMetaData row;
        		
				result = stmt.executeQuery( query );
				
				result.next();
				
				tag.getValue().value = result.getString( tv );
				
			} catch (SQLException e) {
				
				e.printStackTrace();
				
			}
 
        }
		
	}

	@Override
	public int getUpdateTime() {

		return updateTime;
		
	}

	@Override
	public Object getTagValue(String TagName) {
		Object retVal = null;
		
		if ( Tags != null && Tags.get( TagName ) != null )
			retVal = Tags.get( TagName ).value;
		
		return retVal;
		
	}

	@Override
	public void setTagValue(String TagName, Object value) {
		
		
		String query = TagName;
		
		errorCode = 100;
		
		try {
			
			if ( stmt != null ) {
				
				stmt.executeQuery( query );
				errorCode = 0;
				
			}
				
			
		} catch (SQLException e) {
			
			e.printStackTrace();
			
		}
		
	}

	@Override
	public void setParams(Object params) {
		// TODO Auto-generated method stub
		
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
	public boolean getErrorStatus() {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public int getErrorCode() {

		return errorCode;
	}

	@Override
	public String getErrorMsg() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public boolean getDispenseDone() {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean isActive() {
		
		return false;
		
	}

	@Override
	public void close() {
		// TODO Auto-generated method stub
		
	}

}
