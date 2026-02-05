package it.RayBoxData.Alarms;

import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableModel;

import it.RayBoxData.Utils.MyProperties;

import java.awt.Color;
import java.awt.Font;

public class alarmsPanel extends JPanel implements Runnable {
	private int               almTabWidth  = 800;
	private int               almTabHeight = 600;
	private JTable            alarmsTable  = new JTable();
	private DefaultTableModel almTableModel;
	private JScrollPane       almSP;
	private Alarms[]          alarms = new Alarms[100];
	private MyProperties      alarmsP = new MyProperties("config/defineAlarms.properties");
	
	@SuppressWarnings("serial")
	public alarmsPanel( int wWidth, int wHeight) {
		
		almTabWidth  = wWidth;
		almTabHeight = wHeight;
		
		setLayout(null);
		alarmsTable.setFont( new Font( "Arial Unicode", Font.PLAIN, 18 ) );
		
		almTableModel = new DefaultTableModel(
			new Object[][] {
			},
			new String[] {
				"ID", "Nome", "Descrizione", "Codice", "Messaggio", "Inizio"
			}
		) {
			boolean[] columnEditables = new boolean[] {
				false, false, false, false
			};
			public boolean isCellEditable(int row, int column) {
				return columnEditables[column];
			}
		};
		
		alarmsTable.getTableHeader().setResizingAllowed( false );
		alarmsTable.getTableHeader().setBackground( Color.GRAY );
		alarmsTable.setModel( almTableModel );
		alarmsTable.getColumnModel().getColumn(0).setResizable(false);
		alarmsTable.getColumnModel().getColumn(0).setPreferredWidth(50);
		alarmsTable.getColumnModel().getColumn(0).setMaxWidth(50);
		
		alarmsTable.getColumnModel().getColumn(1).setResizable(false);
		alarmsTable.getColumnModel().getColumn(1).setPreferredWidth(150);
		alarmsTable.getColumnModel().getColumn(1).setMaxWidth(250);
		
		alarmsTable.getColumnModel().getColumn(3).setResizable(false);
		alarmsTable.getColumnModel().getColumn(3).setPreferredWidth(400);
		alarmsTable.getColumnModel().getColumn(3).setMaxWidth(400);
		
		alarmsTable.setBounds( 10, 11, almTabWidth, almTabHeight );
		
		almSP = new JScrollPane( alarmsTable );
		almSP.setSize( almTabWidth, almTabHeight );
		
		add( almSP );
		
		// inizializzazione allarmi
		initAlms();
		
	}
	
	/*
	 * Inizializza allarmi
	 */
	private void initAlms() {
		String[] almSplit;
		
		boolean wGo = true;
		int     i   = 0;
		
		while ( wGo ) {
			
			String tmpStr = alarmsP.getString( "Alarm" + i );
			
			almSplit = null;
			
			if ( tmpStr != null )
				almSplit = tmpStr.split( "####" );
			
			if ( almSplit != null )
				alarms[i] = new Alarms( almSplit[0], almSplit[1] );
			else
				wGo = false;
			
			i++;
			
		}
	}
	
	/*
	 * set allarme
	 */
	public void setAlarm( int almIndex, String code, String msg ) {
		
		if ( alarms[almIndex] != null ) {
			
			alarms[almIndex].setAlarm( code, msg );
			
		}
		
	}
	
	/*
	 * reset allarme
	 */
	public void resetAlarm( int almIndex ) {
		
		if ( alarms[almIndex] != null ) {
			
			alarms[almIndex].resetAlarm();
			
		}
		
	}
	
	/*
	 * reset tutti gli allarme
	 */
	public void resetAllAlarm() {
		
		for ( int i = 0; i < 100; i++) {
			
			if ( alarms[i] != null ) {
				
				alarms[i].resetAlarm();
				
			}
			
		}
		
	}

	@Override
	public void run() {
		
		// avvio loop infinito
		while (true) {
			
			for ( int i = 0; i < 100; i++) {
				
				if ( alarms[i] != null && alarms[i].isActive() ) {
					
					if ( !alarms[i].inserted ) {
						
						almTableModel.addRow( new Object[]{ i, alarms[i].Name, alarms[i].Description,alarms[i].Code,alarms[i].Msg,alarms[i].OnTime } );
						alarms[i].inserted  = true;
						alarms[i].rowId = i;
					
					}
					
				}
				
				if ( alarms[i] != null && !alarms[i].isActive() && alarms[i].inserted ) {
					
					int countRow = almTableModel.getRowCount();
					
					for ( int j = 0; j < countRow; j++ ) {
						
						int val = (int) almTableModel.getValueAt( j, 0 );
						
						if ( val == alarms[i].rowId ) {
							
							almTableModel.removeRow(j);
							alarms[i].inserted = false;
							
							break;
							
						}
						
					}
					
				}
				
			}
			
			// mette il thread a riposo per 1000 ms
			try {
				
				Thread.sleep(1000);
				
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
			
		}
	}

}
