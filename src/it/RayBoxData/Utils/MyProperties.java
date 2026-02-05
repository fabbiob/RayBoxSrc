/* Developed by Digitcon srls www.digitcon.it
 * Developer: Fabio Baldo ( fabio.baldo@digitcon.it )
 * 
 * This is class extend Properties class
*/

package it.RayBoxData.Utils;

import java.io.BufferedOutputStream;
import java.io.DataOutputStream;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Properties;
import java.util.Set;

public class MyProperties {
	private Properties defaultProps = new Properties();
	private String pPath = "";
	private boolean propFileExists = true;
	
	public MyProperties(String propertiesPath)
	{
		
		if ( propertiesPath.endsWith(".properties") ) {
			
			pPath = propertiesPath;
			
		}
		else {
			
			pPath = propertiesPath + ".properties";
		
		}
		FileInputStream in = null;
		try {
			in = new FileInputStream(pPath);
			defaultProps.load(in);
			in.close();
		} catch (FileNotFoundException e) {
			propFileExists = false;
			e.printStackTrace();
		} catch (IOException e) {
			propFileExists = false;
			e.printStackTrace();
		}
		
	}
	
	public String getString(String prop)
	{
		return defaultProps.getProperty(prop);
	}
	
	public Integer getInt(String prop)
	{
		if ( defaultProps.getProperty(prop) != null ) {
			
			try {
				
				return Integer.parseInt( defaultProps.getProperty(prop) );
				
			} catch(NumberFormatException e) {
				
			    return null;
			    
			}
			
		}
		
		return null;
	}
	
	public Float getFloat(String prop)
	{

		if ( defaultProps.getProperty(prop) != null ) {
			
			try {
				
				return Float.parseFloat( defaultProps.getProperty(prop) );
				
			} catch(NumberFormatException e){
				
			    return null;
			    
			}
			
		}
		
		return null;
	}
	
	public void set(String prop, String propValue)
	{
		OutputStream fileServiceOut = null;
		
		defaultProps.setProperty(prop, propValue);
		
		try {
			fileServiceOut = new DataOutputStream(new BufferedOutputStream(new
			        FileOutputStream(pPath)));
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
		
        try {
        	defaultProps.store(fileServiceOut, null);
        	fileServiceOut.close();
		} catch (IOException e1) {
			e1.printStackTrace();
		}
	}
	
	public boolean prpExists() {
		
		return propFileExists;
		
	}
	
	public Set<Object> getAllKeys()
	{
		return defaultProps.keySet();
	}
}
