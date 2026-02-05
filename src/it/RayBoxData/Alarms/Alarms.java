package it.RayBoxData.Alarms;

import java.util.Date;

/*
 * Classe che definisce gli allarmi
 */
public class Alarms {
	
	public int     rowId;
	public String  Name;
	public String  Description;
	public String  Code;
	public String  Msg;
	public Date    OnTime;
	public Date    OffTime;
	public Date    ACKTime;
	public boolean inserted = false;
	private boolean AlarmOn = false;

	public Alarms(String n, String d) {
		
		Name        = n;
		Description = d;
		Code = "";
		Msg = "";
		
	}
	
	/*
	 * attiva l'allarme
	 */
	public void setAlarm( String c, String m ) {
		
		if ( AlarmOn == false ) {
			
			AlarmOn = true;
			OnTime  = new Date();
			Code = c;
			Msg = m;
			
		}
		
	}
	
	/*
	 * disattiva l'allarme
	 */
	public void resetAlarm() {
		
		if ( AlarmOn == true ) {
			
			AlarmOn = false;
			OffTime = new Date();
			Code = "";
			Msg = "";
			
		}
		
	}
	
	/*
	 * acquisisce l'allarme
	 */
	public void ackAlarm() {
		
		if ( AlarmOn == true ) {
			
			AlarmOn = false;
			ACKTime = new Date();
			
		}
		
	}
	
	/*
	 * acquisisce l'allarme
	 */
	public boolean isActive() {
		
		return AlarmOn;
		
	}
	
}
