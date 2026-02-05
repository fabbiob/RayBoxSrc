package it.RayBoxData.DB;

import java.io.File;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.HashMap;
import java.util.Map;

import it.RayBoxData.Utils.Error_handler;
import it.RayBoxData.Utils.MyProperties;

public class manageDB {
	private static  Connection DBconn = null;
	private boolean DBconnOK          = true;
	
	/*
	 * costruttore
	 */
	public manageDB() {
		
		MyProperties devicePrps = new MyProperties( "config/DB/DBInit" );
		String DBUrl         = devicePrps.getString( "Info.DBUrl" );
		String DBIstance     = devicePrps.getString( "Info.DBIstance" );
		String DBName        = devicePrps.getString( "Info.DBName" );
		String DBUserName    = devicePrps.getString( "Info.DBUserName" );
		String DBPassword    = devicePrps.getString( "Info.DBPassword" );
		String driver        = "";
		String connectionURL = "";
		
		driver        = "com.microsoft.sqlserver.jdbc.SQLServerDriver";
		connectionURL = "jdbc:sqlserver://" + DBUrl + "\\" + DBIstance + ";databaseName=" + DBName;
		
		/*
		 * caricamento driver database
		 */
		try {
			Class.forName(driver);
		} catch (ClassNotFoundException e) {
			DBconnOK = false;
			Error_handler.handler("DB costruttore, errore durante il caricamento del driver", 0, e.getStackTrace(), false);
		}
		
		/*
		 * connessione al database
		 */
		try {
			if (DBconnOK)
				DBconn = DriverManager.getConnection(connectionURL, DBUserName, DBPassword);
		} catch (SQLException e) {
			DBconnOK = false;
			Error_handler.handler("DB costruttore, errore durante la connessione al DB", 0, e.getStackTrace(), false);
		}
		
	}
	
	/*
	 * costruttore
	 */
	public manageDB(String DBUrl, String DBIstance, String DBName, String DBUserName, String DBPassword) {
		
		String driver        = "";
		String connectionURL = "";
		
		driver        = "com.microsoft.sqlserver.jdbc.SQLServerDriver";
		connectionURL = "jdbc:sqlserver://" + DBUrl + "\\" + DBIstance + ";databaseName=" + DBName;
		
		/*
		 * caricamento driver database
		 */
		try {
			Class.forName(driver);
		} catch (ClassNotFoundException e) {
			DBconnOK = false;
			Error_handler.handler("DB costruttore, errore durante il caricamento del driver", 0, e.getStackTrace(), false);
		}
		
		/*
		 * connessione al database
		 */
		try {
			if (DBconnOK)
				DBconn = DriverManager.getConnection(connectionURL, DBUserName, DBPassword);
		} catch (SQLException e) {
			DBconnOK = false;
			Error_handler.handler("DB costruttore, errore durante la connessione al DB", 0, e.getStackTrace(), false);
		}
		
	}
	
	/*
	 * inserimento dati nelle tabelle del db
	 */
	public Integer insertData(String tableName, Map<String, Object> vk)
	{
		String    query        = "INSERT INTO " + tableName + " ";
		String    columns      = "";
		String    values       = "";
		boolean   isFirst      = true;
		ResultSet lastID       = null;
		Integer   lID          = null;
		boolean   waitSqlRight = true;
		Statement s            = null;
		
		/*
		 * viene creato lo statment per interrogare il DB
		 */
		try {
			s = DBconn.createStatement();
		} catch (SQLException e) {
			lID = null;
			Error_handler.handler("DB insertData, errore durante la creazione dello statement", 0, e.getStackTrace(), false);
		}
		
		for (Map.Entry<String, Object> entry : vk.entrySet())
		{
			if (isFirst)
			{
				columns += entry.getKey();
				if (entry.getValue().getClass().equals(String.class))
				{
					values += "'" + entry.getValue() + "'";
				}
				else
				{
					values +=  entry.getValue();
				}
				
				isFirst = false;
			}
			else
			{
				columns += ", " + entry.getKey();
				if (entry.getValue().getClass().equals(String.class))
				{
					values += ", '" + entry.getValue() + "'";
				}
				else
				{
					values += ", " + entry.getValue();
				}
			}
		}
		
		query += "(" + columns + ") VALUES (" + values + ")";
		
		int tryNum = 0;
		while (waitSqlRight)
		{
			try {
				//System.out.println(query);
				
				s.execute(query);
				waitSqlRight = false;
			} catch (SQLException e) {
				e.printStackTrace();
				tryNum++;
			}
			
			/*
			 * dopo 5 tentativi esce
			 */
			if ( tryNum >= 5 ) {
				waitSqlRight = false;
			}
		}
		
		query = "SELECT max(ID) AS ID from " + tableName;
		
		waitSqlRight = true;
		while (waitSqlRight)
		{
			try {
				lastID = s.executeQuery(query);
			} catch (SQLException e) {
				e.printStackTrace();
			}
			
			try {
				lastID.next();
				lID =  lastID.getInt("ID");
				waitSqlRight = false;
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
		
		/*
		 * viene creato lo statment per interrogare il DB
		 */
		try {
			s.close();
		} catch (SQLException e) {
			lID = null;
			Error_handler.handler("DB insertData, errore durante la chiusura dello statement", 0, e.getStackTrace(), false);
		}
		
		return lID;
	}
	
	public Map<Integer, Map<String, Object>> execSql (String SqlStr)
	{

		Map<Integer, Map<String, Object>> resultArr = new HashMap<Integer, Map<String, Object>>();
		Map<String, Object> resultRow = null;
		ResultSet result = null;
		ResultSetMetaData row;
		int cNum = 0;
		int index = 0;
		String cName = "";
		String cValue = "";
		Statement s = null;
		
		if ( DBconn == null )
			return null;
		
		//System.out.println(SqlStr);
		
		/*
		 * viene creato lo statment per interrogare il DB
		 */
		try {
			s = DBconn.createStatement();
		} catch (SQLException e) {
			resultArr = null;
			Error_handler.handler("DB execSql, errore durante la creazione dello statement", 0, e.getStackTrace(), false);
		}
		
		try {
			result = s.executeQuery(SqlStr);
		} catch (SQLException e) {
			resultArr = null;
			Error_handler.handler("DB execSql, errore durante l'esecuzione della query", 0, e.getStackTrace(), false);
		}
		
		try {
			while ( result != null && result.next() )
			{
				row = result.getMetaData();
				cNum = row.getColumnCount();
				
				resultRow = new HashMap<String, Object>();
				for ( int i = 1 ; i<=cNum ; i++ )
				{
					cName = row.getColumnName(i);
					cValue = result.getString(cName);
					resultRow.put(cName, cValue);
				}
				
				resultArr.put( index, resultRow );
				
				index++;
			}
		} catch (SQLException e) {
			resultArr = null;
			Error_handler.handler("DB execSql, errore durante la creazione della struttura dati map", 0, e.getStackTrace(), false);
		}
		
		/*
		 * viene creato lo statment per interrogare il DB
		 */
		try {
			s.close();
		} catch (SQLException e) {
			resultArr = null;
			Error_handler.handler("DB execSql, errore durante la chiusura dello statement", 0, e.getStackTrace(), false);
		}
		
		return resultArr;
	}
	
	/*
	 * restituisce lo stato della connessione
	 */
	public boolean isConnected() {
		
		return DBconnOK;
				
	}
	
	/*
	 * chiude la connessione al DB
	 */
	public void shutdown_db() {
		boolean gotSQLExc = false;
        try {
            DriverManager.getConnection("jdbc:sqlserver:;shutdown=true");
         } catch (SQLException se)  {	
            if ( se.getSQLState().equals("XJ015") ) {		
               gotSQLExc = true;
            }
         }
         if (!gotSQLExc) {
        	 Error_handler.handler("DB connessione al database chiusa con errori", 2, null, false);
         }  else  {
        	 Error_handler.handler("DB connessione al database chiusa correttamente", 2, null, false);
         }
	}
	
}
