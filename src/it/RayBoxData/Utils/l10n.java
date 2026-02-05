package it.RayBoxData.Utils;

public class l10n {
	private static MyProperties Gui = new MyProperties( "config/Gui.properties" );
	private static MyProperties Lang = new MyProperties( "lang/" + Gui.getString( "general.language" ) + ".properties" );
	
	public static String getText(String txt) {
		return Lang.getString(txt);
	}
}
