/* Developed by Digitcon srls www.digitcon.it
 * Developer: Fabio Baldo ( fabio.baldo@digitcon.it )
 * 
 * This class create the splash screen
*/

package it.RayBoxData.Gui;

import java.awt.Dimension;
import java.awt.Toolkit;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.File;

import javax.swing.JWindow;
import javax.swing.GroupLayout;
import javax.swing.GroupLayout.Alignment;
import javax.swing.JLabel;
import javax.swing.ImageIcon;

@SuppressWarnings("serial")
public class splashScreen extends JWindow {
	public splashScreen()
	{
		Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
		double width = screenSize.getWidth();
		double height = screenSize.getHeight();
		Double halfWidth = (width/2)-200;
		Double halfHeight = (height/2)-200;

		setBounds(halfWidth.intValue(), halfHeight.intValue(), 400, 225);
		
		JLabel spLabel = new JLabel("");
		spLabel.setIcon(new ImageIcon("images" + File.separator + "splashScreen.jpg"));
		
		GroupLayout groupLayout = new GroupLayout(getContentPane());
		groupLayout.setHorizontalGroup(
			groupLayout.createParallelGroup(Alignment.LEADING)
				.addComponent(spLabel, GroupLayout.DEFAULT_SIZE, 400, Short.MAX_VALUE)
		);
		groupLayout.setVerticalGroup(
			groupLayout.createParallelGroup(Alignment.LEADING)
				.addComponent(spLabel, GroupLayout.DEFAULT_SIZE, 300, Short.MAX_VALUE)
		);
		getContentPane().setLayout(groupLayout);
		addWindowListener(new WindowAdapter() {

			public void windowClosing(WindowEvent e) {
				System.exit(0); // An Exit Listener
			}
		});
		
		setVisible(true);
	}
}
