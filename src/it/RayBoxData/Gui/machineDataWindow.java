package it.RayBoxData.Gui;

import java.awt.Toolkit;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.UnsupportedLookAndFeelException;

import it.RayBoxData.Utils.l10n;
import javax.swing.JPanel;
import javax.swing.GroupLayout;
import javax.swing.GroupLayout.Alignment;

public class machineDataWindow extends JFrame  {
	private JPanel mainPanel = new JPanel();

	/*
	 * costruttore
	 */
	public machineDataWindow() {
		
		super();
		setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
		
    	try {
			UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (InstantiationException e) {
			e.printStackTrace();
		} catch (IllegalAccessException e) {
			e.printStackTrace();
		} catch (UnsupportedLookAndFeelException e) {
			e.printStackTrace();
		}
    	
    	addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent ev) {
            	
				int dialogResult = JOptionPane.showConfirmDialog (null,  l10n.getText( "MainPanel.askClose" ) ,"Warning", JOptionPane.YES_NO_OPTION);
				if(dialogResult == JOptionPane.YES_OPTION){
					setVisible(false);
				}
				
            }
        });
    	
		SwingUtilities.invokeLater(new Runnable() {
            public void run() {
            	drawWindow();
            }
        });
		
	}
	
	/*
	 * restituiece false se la finestra è stata chiusa 
	 */
	public boolean isRunning() {
		return this.isVisible();
	}
	
	/*
	 * crea la finestra
	 */
	private void drawWindow() {
		setTitle( l10n.getText( "MainPanel.title" ) );
		setIconImage( Toolkit.getDefaultToolkit().getImage("images\\logo.png") );
		setMaximizedBounds( getMaximizedBounds() );
		setExtendedState(JFrame.MAXIMIZED_BOTH); 
		
		GroupLayout groupLayout = new GroupLayout(this.getContentPane());
		groupLayout.setHorizontalGroup(
			groupLayout.createParallelGroup(Alignment.LEADING)
				.addComponent(mainPanel, GroupLayout.PREFERRED_SIZE, 1920, GroupLayout.PREFERRED_SIZE)
		);
		groupLayout.setVerticalGroup(
			groupLayout.createParallelGroup(Alignment.LEADING)
				.addComponent(mainPanel, GroupLayout.PREFERRED_SIZE, 1080, GroupLayout.PREFERRED_SIZE)
		);
		this.getContentPane().setLayout(groupLayout);
		
		/*
		 * viene visualizzata la finestra
		 */
		 this.pack();
		 this.setVisible(true);
	}
}
