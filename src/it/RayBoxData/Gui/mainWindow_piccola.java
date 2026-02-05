package it.RayBoxData.Gui;

import java.awt.Toolkit;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.File;
import java.net.MalformedURLException;
import java.net.URL;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.Map;

import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.UnsupportedLookAndFeelException;

import it.RayBoxData.Alarms.alarmsPanel;
import it.RayBoxData.DB.manageDB;
import it.RayBoxData.Utils.dualAxisChart;
import it.RayBoxData.Utils.l10n;
import javax.swing.JPanel;
import javax.swing.ButtonGroup;
import javax.swing.GroupLayout;
import javax.swing.GroupLayout.Alignment;
import javax.swing.JTextField;
import java.awt.Font;
import javax.swing.JLabel;

import java.awt.Color;
import java.awt.Component;
import java.awt.SystemColor;
import javax.swing.border.TitledBorder;
import javax.swing.event.HyperlinkEvent;
import javax.swing.event.HyperlinkListener;
import javax.swing.text.html.HTMLDocument;
import javax.swing.text.html.HTMLEditorKit;

import com.toedter.calendar.JDateChooser;

import javax.swing.border.EtchedBorder;
import javax.swing.JTabbedPane;
import javax.swing.SwingConstants;
import javax.swing.JButton;
import javax.swing.JFileChooser;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JScrollPane;
import javax.swing.JEditorPane;
import javax.swing.JTextArea;
import javax.swing.JMenuBar;
import javax.swing.JMenu;
import javax.swing.JMenuItem;
import javax.swing.JTextPane;
import java.awt.Dimension;
import javax.swing.JRadioButton;
import java.awt.Label;

public class mainWindow_piccola extends JFrame  {
	private boolean pushTask = false;
	private boolean assignTask = false;
	private boolean deleteTask = false;
	private boolean findHistDate = true;
	private Map<String, Object> textFields = new HashMap<String, Object>();
	private alarmsPanel almScrolPanel = new alarmsPanel(1850, 600);
	private String histDate = "";
	private String idIdentifier = "";
	
	private JPanel      mainPanel               = new JPanel();
	private JTabbedPane machineInfoPane         = new JTabbedPane(JTabbedPane.TOP);
	private JLabel      srvNameLabel            = new JLabel("Nome Server:");
	private JLabel      srvAdrLabel             = new JLabel("Indirizzo IP:");
	private JLabel      gmidLabel               = new JLabel("gmid:");
	private JLabel      macLabel                = new JLabel("Indirizzo MAC:");
	private JLabel      aliveTimeLabel          = new JLabel("Data funzionamento:");
	private JLabel      swLabel                 = new JLabel("Software:");
	private JLabel      swVerLabel              = new JLabel("Versione Software:");
	private JLabel      typeLabel               = new JLabel("Tipo Software:");
	private JLabel      cutLengthLabel          = new JLabel ("Lunghezza taglio:");
	private JLabel      workSpeedLabel          = new JLabel("Velocita' lavoro:");
	private JLabel      laserPowerLabel         = new JLabel("Potenza Laser:");
	private JLabel      workStateLabel          = new JLabel("Stato:");
	private JLabel      diodeCurrentLabel       = new JLabel("Corrente:");
	private JLabel      totalCutLengthLabel     = new JLabel("Lunghezza taglio:");
	private JLabel      gasTimeLabel            = new JLabel("Gas:");
	private JLabel      moveLengthLabel         = new JLabel("Lunghezza:");
	private JLabel      startRateLabel          = new JLabel("Start:");
	private JLabel      cutRateLabel            = new JLabel("Taglio:");
	private JLabel      workTimeLabel           = new JLabel("Tempo Lavoro:");
	private JLabel      laserTimeLabel          = new JLabel("Tempo Laser:");
	private JLabel      idleTimeLabel           = new JLabel("Fermo macchina:");
	private JLabel      pierceCountLabel        = new JLabel("Contatore:");
	private JLabel      IsFollowingLabel        = new JLabel("IsFollowing:");
	private JLabel      PwmFreqLabel            = new JLabel("PwmFreq:");
	private JLabel      IsEmissionOnLabel       = new JLabel("IsEmissionOn:");
	private JLabel      GasTypeLabel            = new JLabel("GasType:");
	private JLabel      CurrentZLabel           = new JLabel("CurrentZ:");
	private JLabel      CurrentHLabel           = new JLabel("CurrentH:");
	private JLabel      GasPressureLabel        = new JLabel("GasPressure:");
	private JLabel      IsLaserOnLabel          = new JLabel("IsLaserOn:");
	private JLabel      PwmRatioLabel           = new JLabel("PwmRatio:");
	private JLabel      IsGasOnLabel            = new JLabel("IsGasOn:");
	private JLabel      TargetHeightTimeLabel   = new JLabel("TargetHeight:");
	private JLabel      IsAimingOnLabel         = new JLabel("IsAimingOn:");
	private JLabel      DiodeCurrentLabel       = new JLabel("DiodeCurrent:");
	private JLabel      CutRatioLabel           = new JLabel("CutRatio:");
	private JLabel      taskNameLabel           = new JLabel("taskName:");
	private JLabel      taskFileLabel           = new JLabel("taskFile:");
	private JLabel      taskIdentifierLabel     = new JLabel("taskIdentifier:");
	private JLabel      materialLaben           = new JLabel("material:");
	private JLabel      thicknessLaben          = new JLabel("thickness:");
	private JLabel      countLaben              = new JLabel("count:");
	private JLabel      appInfoLabel            = new JLabel("Informazioni Applicazione:");
	private JLabel      minGasTimeLabel         = new JLabel("Min Tempo Gas:");
	private JLabel      maxGasTimeLabel         = new JLabel("Man Tempo Gas:");
	private JLabel      minCutLengthLabel       = new JLabel("Min Lunghezza Taglio:");
	private JLabel      maxCutlengthLabel       = new JLabel("Max Lunghezza Taglio:");
	private JLabel      minWorkTimeLabel        = new JLabel("Min Tempo Taglio:");
	private JLabel      maxWorkTimeLabel        = new JLabel("Max Tempo Taglio:");
	private JLabel      minMoveLengthLabel      = new JLabel("Min Movimento:");
	private JLabel      maxMoveLengthLabel      = new JLabel("Max Movimento:");
	private JLabel      minIdleTimeLabel        = new JLabel("Min Tempo Inattivita':");
	private JLabel      maxIdleTimeLabel        = new JLabel("Max Tempo Inattivita':");
	private JLabel      minLaserTimeLabel       = new JLabel("Min Tempo Laser:");
	private JLabel      maxLaserTimeLabel       = new JLabel("Max Tempo laser:");
	private JLabel      minPierceCountLabel     = new JLabel("Min Tempo Pierce:");
	private JLabel      maxPierceCountLabel     = new JLabel("Max Tempo Pierce:");
	private JLabel      dailyCuttingLabel       = new JLabel("Dati taglio:");
	private JLabel      dailyPiercingLabel      = new JLabel("Dati piercing:");
	private JLabel      dailyLaserLabel         = new JLabel("Dati laser:");
	private JLabel      dailyGasopenLabel       = new JLabel("Dati gas:");
	private JLabel      runTimeLabel            = new JLabel("Dati lavoro:");
	private JTextField  gmidTextField           = new JTextField();
	private JTextField  macTextField            = new JTextField();
	private JTextField  aliveTimeTextField      = new JTextField();
	private JTextField  swTextField             = new JTextField();
	private JTextField  swVerTextField          = new JTextField();
	private JTextField  typeTextField           = new JTextField();
	private JTextField  srvNameTextField        = new JTextField();
	private JTextField  srvAdrTextField         = new JTextField();
	private JTextField  workSpeedTextField      = new JTextField();
	private JTextField  laserPowerTextField     = new JTextField();
	private JTextField  workStateTextField      = new JTextField();
	private JTextField  diodeCurrentTextField   = new JTextField();
	private JTextField  totalCutLengthTextField = new JTextField();
	private JTextField  gasTimeTextField        = new JTextField();
	private JTextField  moveLengthTextField     = new JTextField();
	private JTextField  startRateTextField      = new JTextField();
	private JTextField  cutRateTextField        = new JTextField();
	private JTextField  workTimeTextField       = new JTextField();
	private JTextField  laserTimeTextField      = new JTextField();
	private JTextField  idleTimeTextField       = new JTextField();
	private JTextField  pierceCountTextField    = new JTextField();
	private JTextField  cutLengthTextField      = new JTextField();
	private JTextField  statusColorField        = new JTextField();
	private JTextField  IsFollowingTextField    = new JTextField();
	private JTextField  PwmFreqTextField        = new JTextField();
	private JTextField  IsEmissionOnTextField   = new JTextField();
	private JTextField  GasTypeTextField        = new JTextField();
	private JTextField  CurrentZTextField       = new JTextField();
	private JTextField  CurrentHTextField       = new JTextField();
	private JTextField  GasPressureTxtField     = new JTextField();
	private JTextField  IsLaserOnTextField      = new JTextField();
	private JTextField  PwmRatioTextField       = new JTextField();
	private JTextField  IsGasOnTextField        = new JTextField();
	private JTextField  TargetHeightTextField   = new JTextField();
	private JTextField  IsAimingOnTextField     = new JTextField();
	private JTextField  DiodeCurrentTextField   = new JTextField();
	private JTextField  CutRatioTextField       = new JTextField();
	private JTextField  taskNameTextField       = new JTextField();
	private JTextField  taskFileTextField       = new JTextField();
	private JTextField  taskIdentifierTextField = new JTextField();
	private JTextField  materialTextField       = new JTextField();
	private JTextField  thicknessTextField      = new JTextField();
	private JTextField  countTextField          = new JTextField();
	private JTextField  minGasTimeField         = new JTextField();
	private JTextField  maxGasTimeTextField     = new JTextField();
	private JTextField  minCutLengthTextField   = new JTextField();
	private JTextField  maxCutlengthTextField   = new JTextField();
	private JTextField  minWorkTimeTextField    = new JTextField();
	private JTextField  maxWorkTimeTextField    = new JTextField();
	private JTextField  minMoveLengthTextField  = new JTextField();
	private JTextField  maxMoveLengthTextField  = new JTextField();
	private JTextField  minIdleTimeTextField    = new JTextField();
	private JTextField  maxIdleTimeTextField    = new JTextField();
	private JTextField  minLaserTimeTextField   = new JTextField();
	private JTextField  maxLaserTimeTextField   = new JTextField();
	private JTextField  minPierceCountTextField = new JTextField();
	private JTextField  maxPierceCountTextField = new JTextField();
	private JButton     sendTaskButton          = new JButton("INVIA");
	private JButton     selectTaskButton        = new JButton("File");
	private JPanel      machineStatus           = new JPanel();
	private JPanel      machineStats            = new JPanel();
	private JPanel      machineTask             = new JPanel();
	private JPanel      uploadTaskPanel         = new JPanel();
	private JPanel      alarmPabel              = new JPanel();
	private JTextArea   appInfoArea             = new JTextArea();
	private JEditorPane dailyCuttingPanel       = new JEditorPane();
	private JEditorPane dailyPiercingPanel      = new JEditorPane();
	private JEditorPane dailyLaserPanel         = new JEditorPane();
	private JEditorPane dailyGasopenPanel       = new JEditorPane();
	private JEditorPane runTimePanel            = new JEditorPane();
	private JScrollPane dailyCuttingScrollPane;
	private JScrollPane dailyPiercingScrollPane;
	private JScrollPane dailyLaserScrollPane;
	private JScrollPane dailyGasopenScrollPane;
	private JScrollPane runTimeScrollPane;
	private JMenuBar menuBar;
	private JMenu selectMenu;
	private JMenuItem emptyMenuItem;
	private String machineIP = null;
	private JTextField uploadResultField = new JTextField();
	private JPanel historyTaskPanel = new JPanel();
	private JTextPane historyPane = new JTextPane();
	private JDateChooser historyDay = new JDateChooser();
	private JButton trovaButton = new JButton("VEDI");
	private DateFormat dateFormat = new SimpleDateFormat("yyyyMMdd");
	private final JScrollPane historyScrollPane = new JScrollPane();
	private JTextField startTimeTextField;
	private JTextField stopTimeTextField;
	private JTextField standbyTimeTextField;
	private JTextField altroTimeTextField;
	private JTextField pezziProdTextField;
	private JTextField startTimeWTextField;
	private JTextField stopTimeWTextField;
	private JTextField standbyTimeWTextField;
	private JTextField altroTimeWTextField;
	private JTextField pezziProdWTextField;
	private JTextField startTimeMTextField;
	private JTextField stopTimeMTextField;
	private JTextField standbyTimeMTextField;
	private JTextField altroTimeMTextField;
	private JTextField pezziProdMTextField;
	private JLabel startTimeLabel = new JLabel("Tempo utilizzo GAS (s):");
	private JLabel stopTimeLabel = new JLabel("Tempo macchina in lavoro (s):");
	private JLabel standbyTimeLabel = new JLabel("Tempo utilizzo LASER (s):");
	private JLabel altroTimeLabel = new JLabel("Tempo inattivita' (s):");
	private JLabel pezziPLabel = new JLabel("Contatore:");
	private JPanel weekStatPanel = new JPanel();
	private JLabel startTimeWLabel = new JLabel("Tempo utilizzo GAS (s):");
	private JLabel stopTimeWLabel = new JLabel("Tempo macchina in lavoro (s):");
	private JLabel standbyWTimeLabel = new JLabel("Tempo utilizzo LASER (s):");
	private JLabel altroWTimeLabel = new JLabel("Tempo inattivita' (s):");
	private JLabel pezziPWLabel = new JLabel("Contatore:");
	private JPanel monthStatPanel = new JPanel();
	private JLabel startTimeMLabel = new JLabel("Tempo utilizzo GAS (s):");
	private JLabel stopTimeMLabel = new JLabel("Tempo macchina in lavoro (s):");
	private JLabel standbyMTimeLabel = new JLabel("Tempo utilizzo LASER (s):");
	private JLabel altroMTimeLabel = new JLabel("Tempo inattivita' (s):");
	private JLabel pezziPMLabel = new JLabel("Contatore:");
	private JPanel chartPanel = new JPanel();
	private JLabel dataPresuntaLavorazioneLabel = new JLabel("Data presunta lavorazione:");
	private JDateChooser dataPresuntaLavorazione = new JDateChooser();
	private JTextField tempoTotaleTextField;
	private JTextField tempoTotaleWTextField;
	private JTextField tempoTotaleMTextField;
	private ButtonGroup orderButtonGroup = new ButtonGroup();
	private JRadioButton secondiRB = new JRadioButton("Secondi");
	private JRadioButton minutiRB = new JRadioButton("Minuti");
	public dualAxisChart dacD = new dualAxisChart("Produzione Giornaliera");
	public dualAxisChart dacW = new dualAxisChart("Produzione Settimanale");
	public dualAxisChart dacM = new dualAxisChart("Produzione Mensile");
	private JTextField nonConnessoField;
	private JTextField commessa_1Field;
	private JTextField commessa_2Field;
	private JTextField commessa_3Field;
	private JTextField nPezzi_1Field;
	private JTextField nPezzi_2Field;
	private JTextField nPezzi_3Field;
	private JTextField macchianaNonConnessa;
	private final JLabel lblNLastre = new JLabel("N. Lastre:");
	private final JTextField nLastreField = new JTextField();
	
	/*
	 * costruttore
	 */
	public mainWindow_piccola() {
		
		super();
		getContentPane().setBackground(Color.WHITE);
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
	 * restituiece false se la finestra Ã¯Â¿Â½ stata chiusa 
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
				.addComponent(mainPanel, GroupLayout.PREFERRED_SIZE, 1440, GroupLayout.PREFERRED_SIZE)
		);
		
		groupLayout.setVerticalGroup(
			groupLayout.createParallelGroup(Alignment.LEADING)
				.addComponent(mainPanel, GroupLayout.PREFERRED_SIZE, 800, GroupLayout.PREFERRED_SIZE)
		);
		
		menuBar = new JMenuBar();
		setJMenuBar(menuBar);
		
		selectMenu = new JMenu("SELEZIONA MACCHINA");
		selectMenu.setFont(new Font("Arial Unicode", Font.BOLD, 14));
		menuBar.add(selectMenu);
		
		emptyMenuItem = new JMenuItem(" ");
		selectMenu.add(emptyMenuItem);
		
		mainPanel.setBackground(SystemColor.activeCaption);
		mainPanel.setLayout(null);
		
		/*
		 * DATI MACCHINA
		 */
		srvNameLabel.setFont(new Font("Arial Unicode", Font.BOLD, 14));
		srvNameLabel.setBounds(10, 11, 150, 20);
		mainPanel.add(srvNameLabel);
		srvNameTextField.setEditable(false);
		
		srvNameTextField.setFont(new Font("Arial Unicode", Font.PLAIN, 14));
		srvNameTextField.setColumns(20);
		srvNameTextField.setBounds(161, 11, 250, 20);
		mainPanel.add(srvNameTextField);
		
		srvAdrLabel.setFont(new Font("Arial Unicode", Font.BOLD, 14));
		srvAdrLabel.setBounds(10, 104, 150, 20);
		mainPanel.add(srvAdrLabel);
		srvAdrTextField.setEditable(false);
		
		srvAdrTextField.setFont(new Font("Arial Unicode", Font.PLAIN, 14));
		srvAdrTextField.setColumns(20);
		srvAdrTextField.setBounds(161, 104, 250, 20);
		mainPanel.add(srvAdrTextField);
		
		machineInfoPane.setBounds(10, 141, 1420, 759);
		mainPanel.add(machineInfoPane);
		
		machineInfoPane.addTab("Task", null, machineTask, null);
		machineTask.setLayout(null);
		machineTask.setBackground(SystemColor.inactiveCaption);
		
		uploadTaskPanel.setBackground(SystemColor.inactiveCaption);
		uploadTaskPanel.setBorder(new TitledBorder(null, "Upload Task", TitledBorder.LEADING, TitledBorder.TOP, null, null));
		uploadTaskPanel.setBounds(30, 0, 1855, 252);
		machineTask.add(uploadTaskPanel);
		uploadTaskPanel.setLayout(null);
		taskNameLabel.setBounds(15, 25, 120, 17);
		uploadTaskPanel.add(taskNameLabel);
		taskNameLabel.setFont(new Font("Arial Unicode", Font.BOLD, 14));
		taskNameTextField.setBounds(145, 22, 250, 23);
		uploadTaskPanel.add(taskNameTextField);
		taskNameTextField.setFont(new Font("Arial Unicode", Font.PLAIN, 14));
		taskNameTextField.setColumns(20);
		
		taskFileLabel.setBounds(15, 50, 120, 17);
		uploadTaskPanel.add(taskFileLabel);
		taskFileLabel.setFont(new Font("Arial Unicode", Font.BOLD, 14));
		taskFileTextField.setBounds(145, 47, 250, 23);
		uploadTaskPanel.add(taskFileTextField);
		taskFileTextField.setEditable(false);
		taskFileTextField.setFont(new Font("Arial Unicode", Font.PLAIN, 14));
		taskFileTextField.setColumns(20);
		
		selectTaskButton.setBounds(401, 47, 89, 23);
		uploadTaskPanel.add(selectTaskButton);
		taskIdentifierLabel.setBounds(15, 75, 120, 17);
		uploadTaskPanel.add(taskIdentifierLabel);
		taskIdentifierLabel.setFont(new Font("Arial Unicode", Font.BOLD, 14));
		taskIdentifierTextField.setEditable(false);
		taskIdentifierTextField.setBounds(145, 72, 250, 23);
		uploadTaskPanel.add(taskIdentifierTextField);
		taskIdentifierTextField.setFont(new Font("Arial Unicode", Font.PLAIN, 14));
		taskIdentifierTextField.setColumns(20);
		
		materialLaben.setBounds(15, 100, 120, 17);
		uploadTaskPanel.add(materialLaben);
		materialLaben.setFont(new Font("Arial Unicode", Font.BOLD, 14));
		materialTextField.setBounds(145, 97, 250, 23);
		uploadTaskPanel.add(materialTextField);
		materialTextField.setFont(new Font("Arial Unicode", Font.PLAIN, 14));
		materialTextField.setColumns(20);
		
		thicknessLaben.setBounds(15, 125, 120, 17);
		uploadTaskPanel.add(thicknessLaben);
		thicknessLaben.setFont(new Font("Arial Unicode", Font.BOLD, 14));
		thicknessTextField.setBounds(145, 122, 250, 23);
		uploadTaskPanel.add(thicknessTextField);
		thicknessTextField.setFont(new Font("Arial Unicode", Font.PLAIN, 14));
		thicknessTextField.setColumns(20);
		
		countLaben.setBounds(15, 150, 120, 17);
		uploadTaskPanel.add(countLaben);
		countLaben.setFont(new Font("Arial Unicode", Font.BOLD, 14));
		countTextField.setBounds(145, 147, 250, 23);
		uploadTaskPanel.add(countTextField);
		countTextField.setFont(new Font("Arial Unicode", Font.PLAIN, 14));
		countTextField.setColumns(20);
		
		sendTaskButton.setBounds(208, 181, 90, 30);
		uploadTaskPanel.add(sendTaskButton);
		
		sendTaskButton.setFont(new Font("Tahoma", Font.PLAIN, 18));
		uploadResultField.setEditable(false);
		uploadResultField.setForeground(Color.BLACK);
		uploadResultField.setFont(new Font("Dialog", Font.BOLD, 16));
		uploadResultField.setColumns(20);
		uploadResultField.setBounds(15, 222, 480, 23);
		uploadTaskPanel.add(uploadResultField);
		
		dataPresuntaLavorazioneLabel.setFont(new Font("Dialog", Font.BOLD, 14));
		dataPresuntaLavorazioneLabel.setBounds(512, 29, 200, 17);
		uploadTaskPanel.add(dataPresuntaLavorazioneLabel);
		
		dataPresuntaLavorazione.setPreferredSize(new Dimension(150, 25));
		dataPresuntaLavorazione.setBounds(708, 22, 186, 30);
		uploadTaskPanel.add(dataPresuntaLavorazione);
		
		JLabel lblCommessa_1 = new JLabel("Commessa 1:");
		lblCommessa_1.setHorizontalAlignment(SwingConstants.LEFT);
		lblCommessa_1.setFont(new Font("Dialog", Font.BOLD, 14));
		lblCommessa_1.setBounds(512, 97, 100, 25);
		uploadTaskPanel.add(lblCommessa_1);
		
		JLabel lblCommessa_2 = new JLabel("Commessa 2:");
		lblCommessa_2.setHorizontalAlignment(SwingConstants.LEFT);
		lblCommessa_2.setFont(new Font("Dialog", Font.BOLD, 14));
		lblCommessa_2.setBounds(512, 132, 100, 25);
		uploadTaskPanel.add(lblCommessa_2);
		
		JLabel lblCommessa_3 = new JLabel("Commessa 3:");
		lblCommessa_3.setHorizontalAlignment(SwingConstants.LEFT);
		lblCommessa_3.setFont(new Font("Dialog", Font.BOLD, 14));
		lblCommessa_3.setBounds(512, 168, 100, 25);
		uploadTaskPanel.add(lblCommessa_3);
		
		commessa_1Field = new JTextField();
		commessa_1Field.setFont(new Font("Dialog", Font.PLAIN, 14));
		commessa_1Field.setColumns(20);
		commessa_1Field.setBounds(622, 97, 546, 25);
		uploadTaskPanel.add(commessa_1Field);
		
		commessa_2Field = new JTextField();
		commessa_2Field.setFont(new Font("Dialog", Font.PLAIN, 14));
		commessa_2Field.setColumns(20);
		commessa_2Field.setBounds(622, 132, 546, 25);
		uploadTaskPanel.add(commessa_2Field);
		
		commessa_3Field = new JTextField();
		commessa_3Field.setFont(new Font("Dialog", Font.PLAIN, 14));
		commessa_3Field.setColumns(20);
		commessa_3Field.setBounds(622, 168, 546, 25);
		uploadTaskPanel.add(commessa_3Field);
		
		JLabel lblNPezzi_1 = new JLabel("N. Pezzi 1:");
		lblNPezzi_1.setHorizontalAlignment(SwingConstants.LEFT);
		lblNPezzi_1.setFont(new Font("Dialog", Font.BOLD, 14));
		lblNPezzi_1.setBounds(1178, 97, 85, 25);
		uploadTaskPanel.add(lblNPezzi_1);
		
		JLabel lblNPezzi_2 = new JLabel("N. Pezzi 2:");
		lblNPezzi_2.setHorizontalAlignment(SwingConstants.LEFT);
		lblNPezzi_2.setFont(new Font("Dialog", Font.BOLD, 14));
		lblNPezzi_2.setBounds(1178, 132, 85, 25);
		uploadTaskPanel.add(lblNPezzi_2);
		
		JLabel lblNPezzi_3 = new JLabel("N. Pezzi 3:");
		lblNPezzi_3.setHorizontalAlignment(SwingConstants.LEFT);
		lblNPezzi_3.setFont(new Font("Dialog", Font.BOLD, 14));
		lblNPezzi_3.setBounds(1178, 168, 85, 25);
		uploadTaskPanel.add(lblNPezzi_3);
		
		nPezzi_1Field = new JTextField();
		nPezzi_1Field.setFont(new Font("Dialog", Font.PLAIN, 14));
		nPezzi_1Field.setColumns(20);
		nPezzi_1Field.setBounds(1273, 97, 100, 25);
		uploadTaskPanel.add(nPezzi_1Field);
		
		nPezzi_2Field = new JTextField();
		nPezzi_2Field.setFont(new Font("Dialog", Font.PLAIN, 14));
		nPezzi_2Field.setColumns(20);
		nPezzi_2Field.setBounds(1273, 132, 100, 25);
		uploadTaskPanel.add(nPezzi_2Field);
		
		nPezzi_3Field = new JTextField();
		nPezzi_3Field.setFont(new Font("Dialog", Font.PLAIN, 14));
		nPezzi_3Field.setColumns(20);
		nPezzi_3Field.setBounds(1273, 168, 100, 25);
		uploadTaskPanel.add(nPezzi_3Field);
		lblNLastre.setHorizontalAlignment(SwingConstants.LEFT);
		lblNLastre.setFont(new Font("Dialog", Font.BOLD, 14));
		lblNLastre.setBounds(1178, 204, 85, 25);
		
		uploadTaskPanel.add(lblNLastre);
		nLastreField.setFont(new Font("Dialog", Font.PLAIN, 14));
		nLastreField.setColumns(20);
		nLastreField.setBounds(1273, 204, 100, 25);
		
		uploadTaskPanel.add(nLastreField);
		
		historyTaskPanel.setLayout(null);
		historyTaskPanel.setBorder(new TitledBorder(new EtchedBorder(EtchedBorder.LOWERED, new Color(255, 255, 255), new Color(160, 160, 160)), "Storico Task", TitledBorder.LEADING, TitledBorder.TOP, null, new Color(0, 0, 0)));
		historyTaskPanel.setBackground(SystemColor.inactiveCaption);
		historyTaskPanel.setBounds(30, 452, 1385, 268);
		machineTask.add(historyTaskPanel);
		
		historyDay.setBounds(10, 23, 186, 30);
		historyDay.setPreferredSize(new java.awt.Dimension(150, 25));
		historyTaskPanel.add(historyDay);
		
		trovaButton.setFont(new Font("Tahoma", Font.PLAIN, 18));
		trovaButton.setBounds(206, 23, 90, 30);
		historyTaskPanel.add(trovaButton);
		historyScrollPane.setBounds(10, 64, 1365, 193);
		
		historyTaskPanel.add(historyScrollPane);
		historyScrollPane.setViewportView(historyPane);
		historyPane.setFont(new Font("Dialog", Font.PLAIN, 14));
		historyPane.setContentType("text/html");
	    HTMLEditorKit kit = (HTMLEditorKit) historyPane.getEditorKit();
	    HTMLDocument doc = (HTMLDocument) historyPane.getDocument();
	    try {
	    	
			doc.setBase( new URL( "http://fakeurl.com" ) );
			
		} catch (MalformedURLException e1) {

			e1.printStackTrace();
			
		}
	    kit.setAutoFormSubmission(false);
	    
	    historyPane.addHyperlinkListener(new HyperlinkListener() {
	        public void hyperlinkUpdate(HyperlinkEvent e) {
	        	
	        	int d = JOptionPane.showConfirmDialog(null,
						"Eliminare Task?",
					    "Cancella",
					    JOptionPane.YES_NO_OPTION);
	            
	        	if ( d == 0 ) {
	        		
	        		idIdentifier = String.valueOf( e.getURL().getPort() );
	        		
		        	manageDB mDB = new manageDB();
					
					String query = "UPDATE tasks SET deleted = 1 WHERE ID = " + idIdentifier;
					
					mDB.execSql( query );
					
					mDB.shutdown_db();
					
					findHistDate = true;
					deleteTask = true;

	        	}
	        	
	        }
	    });
		
		JPanel daylyStatPanel = new JPanel();
		daylyStatPanel.setBorder(new TitledBorder(new EtchedBorder(EtchedBorder.LOWERED, new Color(255, 255, 255), new Color(160, 160, 160)), "Statistiche Giornaliere Tasks", TitledBorder.LEADING, TitledBorder.TOP, null, new Color(0, 0, 0)));
		daylyStatPanel.setBackground(SystemColor.inactiveCaption);
		daylyStatPanel.setBounds(30, 252, 384, 200);
		machineTask.add(daylyStatPanel);
		daylyStatPanel.setLayout(null);
		
		startTimeLabel.setBounds(10, 19, 235, 19);
		startTimeLabel.setFont(new Font("Dialog", Font.BOLD, 14));
		daylyStatPanel.add(startTimeLabel);
		
		startTimeTextField = new JTextField();
		startTimeTextField.setBounds(254, 14, 100, 25);
		startTimeTextField.setFont(new Font("Dialog", Font.PLAIN, 14));
		startTimeTextField.setColumns(20);
		daylyStatPanel.add(startTimeTextField);
		
		stopTimeLabel.setFont(new Font("Dialog", Font.BOLD, 14));
		stopTimeLabel.setBounds(10, 77, 235, 19);
		daylyStatPanel.add(stopTimeLabel);
		
		stopTimeTextField = new JTextField();
		stopTimeTextField.setFont(new Font("Dialog", Font.PLAIN, 14));
		stopTimeTextField.setColumns(20);
		stopTimeTextField.setBounds(254, 74, 100, 25);
		daylyStatPanel.add(stopTimeTextField);
		
		standbyTimeLabel.setFont(new Font("Dialog", Font.BOLD, 14));
		standbyTimeLabel.setBounds(10, 48, 235, 19);
		daylyStatPanel.add(standbyTimeLabel);
		
		standbyTimeTextField = new JTextField();
		standbyTimeTextField.setFont(new Font("Dialog", Font.PLAIN, 14));
		standbyTimeTextField.setColumns(20);
		standbyTimeTextField.setBounds(254, 44, 100, 25);
		daylyStatPanel.add(standbyTimeTextField);
		
		altroTimeLabel.setFont(new Font("Dialog", Font.BOLD, 14));
		altroTimeLabel.setBounds(10, 106, 235, 19);
		daylyStatPanel.add(altroTimeLabel);
		
		altroTimeTextField = new JTextField();
		altroTimeTextField.setFont(new Font("Dialog", Font.PLAIN, 14));
		altroTimeTextField.setColumns(20);
		altroTimeTextField.setBounds(254, 104, 100, 25);
		daylyStatPanel.add(altroTimeTextField);
		
		pezziPLabel.setFont(new Font("Dialog", Font.BOLD, 14));
		pezziPLabel.setBounds(10, 164, 235, 19);
		daylyStatPanel.add(pezziPLabel);
		
		pezziProdTextField = new JTextField();
		pezziProdTextField.setFont(new Font("Dialog", Font.PLAIN, 14));
		pezziProdTextField.setColumns(20);
		pezziProdTextField.setBounds(254, 164, 100, 25);
		daylyStatPanel.add(pezziProdTextField);
		
		JLabel tempoTotaleLabel = new JLabel("Tempo totale (s):");
		tempoTotaleLabel.setFont(new Font("Dialog", Font.BOLD, 14));
		tempoTotaleLabel.setBounds(10, 135, 235, 19);
		daylyStatPanel.add(tempoTotaleLabel);
		
		tempoTotaleTextField = new JTextField();
		tempoTotaleTextField.setFont(new Font("Dialog", Font.PLAIN, 14));
		tempoTotaleTextField.setColumns(20);
		tempoTotaleTextField.setBounds(254, 134, 100, 25);
		daylyStatPanel.add(tempoTotaleTextField);
		
		weekStatPanel.setLayout(null);
		weekStatPanel.setBorder(new TitledBorder(new EtchedBorder(EtchedBorder.LOWERED, new Color(255, 255, 255), new Color(160, 160, 160)), "Statistiche Settimanali Tasks", TitledBorder.LEADING, TitledBorder.TOP, null, new Color(0, 0, 0)));
		weekStatPanel.setBackground(SystemColor.inactiveCaption);
		weekStatPanel.setBounds(434, 252, 369, 200);
		machineTask.add(weekStatPanel);
		
		startTimeWLabel.setFont(new Font("Dialog", Font.BOLD, 14));
		startTimeWLabel.setBounds(10, 19, 235, 19);
		weekStatPanel.add(startTimeWLabel);
		
		startTimeWTextField = new JTextField();
		startTimeWTextField.setFont(new Font("Dialog", Font.PLAIN, 14));
		startTimeWTextField.setColumns(20);
		startTimeWTextField.setBounds(242, 14, 100, 25);
		weekStatPanel.add(startTimeWTextField);
		
		stopTimeWLabel.setFont(new Font("Dialog", Font.BOLD, 14));
		stopTimeWLabel.setBounds(10, 77, 235, 19);
		weekStatPanel.add(stopTimeWLabel);
		
		stopTimeWTextField = new JTextField();
		stopTimeWTextField.setFont(new Font("Dialog", Font.PLAIN, 14));
		stopTimeWTextField.setColumns(20);
		stopTimeWTextField.setBounds(242, 74, 100, 25);
		weekStatPanel.add(stopTimeWTextField);
		
		standbyWTimeLabel.setFont(new Font("Dialog", Font.BOLD, 14));
		standbyWTimeLabel.setBounds(10, 47, 235, 19);
		weekStatPanel.add(standbyWTimeLabel);
		
		standbyTimeWTextField = new JTextField();
		standbyTimeWTextField.setFont(new Font("Dialog", Font.PLAIN, 14));
		standbyTimeWTextField.setColumns(20);
		standbyTimeWTextField.setBounds(242, 44, 100, 25);
		weekStatPanel.add(standbyTimeWTextField);
		
		altroWTimeLabel.setFont(new Font("Dialog", Font.BOLD, 14));
		altroWTimeLabel.setBounds(10, 107, 235, 19);
		weekStatPanel.add(altroWTimeLabel);
		
		altroTimeWTextField = new JTextField();
		altroTimeWTextField.setFont(new Font("Dialog", Font.PLAIN, 14));
		altroTimeWTextField.setColumns(20);
		altroTimeWTextField.setBounds(242, 104, 100, 25);
		weekStatPanel.add(altroTimeWTextField);
		
		pezziPWLabel.setFont(new Font("Dialog", Font.BOLD, 14));
		pezziPWLabel.setBounds(10, 167, 235, 19);
		weekStatPanel.add(pezziPWLabel);
		
		pezziProdWTextField = new JTextField();
		pezziProdWTextField.setFont(new Font("Dialog", Font.PLAIN, 14));
		pezziProdWTextField.setColumns(20);
		pezziProdWTextField.setBounds(242, 164, 100, 25);
		weekStatPanel.add(pezziProdWTextField);
		
		JLabel tempoWTotaleLabel = new JLabel("Tempo totale (s):");
		tempoWTotaleLabel.setFont(new Font("Dialog", Font.BOLD, 14));
		tempoWTotaleLabel.setBounds(10, 137, 235, 19);
		weekStatPanel.add(tempoWTotaleLabel);
		
		tempoTotaleWTextField = new JTextField();
		tempoTotaleWTextField.setFont(new Font("Dialog", Font.PLAIN, 14));
		tempoTotaleWTextField.setColumns(20);
		tempoTotaleWTextField.setBounds(242, 134, 100, 25);
		weekStatPanel.add(tempoTotaleWTextField);
		
		monthStatPanel.setLayout(null);
		monthStatPanel.setBorder(new TitledBorder(new EtchedBorder(EtchedBorder.LOWERED, new Color(255, 255, 255), new Color(160, 160, 160)), "Statistiche Mensili Tasks", TitledBorder.LEADING, TitledBorder.TOP, null, new Color(0, 0, 0)));
		monthStatPanel.setBackground(SystemColor.inactiveCaption);
		monthStatPanel.setBounds(813, 252, 369, 200);
		machineTask.add(monthStatPanel);
		
		startTimeMLabel.setFont(new Font("Dialog", Font.BOLD, 14));
		startTimeMLabel.setBounds(10, 19, 235, 19);
		monthStatPanel.add(startTimeMLabel);
		
		startTimeMTextField = new JTextField();
		startTimeMTextField.setFont(new Font("Dialog", Font.PLAIN, 14));
		startTimeMTextField.setColumns(20);
		startTimeMTextField.setBounds(244, 14, 100, 25);
		monthStatPanel.add(startTimeMTextField);
		
		stopTimeMLabel.setFont(new Font("Dialog", Font.BOLD, 14));
		stopTimeMLabel.setBounds(10, 76, 235, 19);
		monthStatPanel.add(stopTimeMLabel);
		
		stopTimeMTextField = new JTextField();
		stopTimeMTextField.setFont(new Font("Dialog", Font.PLAIN, 14));
		stopTimeMTextField.setColumns(20);
		stopTimeMTextField.setBounds(244, 73, 100, 25);
		monthStatPanel.add(stopTimeMTextField);
		
		standbyMTimeLabel.setFont(new Font("Dialog", Font.BOLD, 14));
		standbyMTimeLabel.setBounds(10, 46, 235, 19);
		monthStatPanel.add(standbyMTimeLabel);
		
		standbyTimeMTextField = new JTextField();
		standbyTimeMTextField.setFont(new Font("Dialog", Font.PLAIN, 14));
		standbyTimeMTextField.setColumns(20);
		standbyTimeMTextField.setBounds(244, 43, 100, 25);
		monthStatPanel.add(standbyTimeMTextField);
		
		altroMTimeLabel.setFont(new Font("Dialog", Font.BOLD, 14));
		altroMTimeLabel.setBounds(10, 106, 235, 19);
		monthStatPanel.add(altroMTimeLabel);
		
		altroTimeMTextField = new JTextField();
		altroTimeMTextField.setFont(new Font("Dialog", Font.PLAIN, 14));
		altroTimeMTextField.setColumns(20);
		altroTimeMTextField.setBounds(244, 103, 100, 25);
		monthStatPanel.add(altroTimeMTextField);
		
		pezziPMLabel.setFont(new Font("Dialog", Font.BOLD, 14));
		pezziPMLabel.setBounds(10, 166, 235, 19);
		monthStatPanel.add(pezziPMLabel);
		
		pezziProdMTextField = new JTextField();
		pezziProdMTextField.setFont(new Font("Dialog", Font.PLAIN, 14));
		pezziProdMTextField.setColumns(20);
		pezziProdMTextField.setBounds(244, 163, 100, 25);
		monthStatPanel.add(pezziProdMTextField);
		
		JLabel tempoMTotaleLabel = new JLabel("Tempo totale (s):");
		tempoMTotaleLabel.setFont(new Font("Dialog", Font.BOLD, 14));
		tempoMTotaleLabel.setBounds(10, 136, 235, 19);
		monthStatPanel.add(tempoMTotaleLabel);
		
		tempoTotaleMTextField = new JTextField();
		tempoTotaleMTextField.setFont(new Font("Dialog", Font.PLAIN, 14));
		tempoTotaleMTextField.setColumns(20);
		tempoTotaleMTextField.setBounds(244, 133, 100, 25);
		monthStatPanel.add(tempoTotaleMTextField);
		
		trovaButton.addMouseListener(new MouseAdapter() {
			@Override
			public void mousePressed(MouseEvent e) {
				
				findHistDate = true;
				
            	if (historyDay.getDate() != null)
            		histDate = dateFormat.format( historyDay.getDate() );
				
			}
		});
		
		sendTaskButton.addMouseListener(new MouseAdapter() {
			@Override
			public void mousePressed(MouseEvent e) {
				
	        	int d = JOptionPane.showConfirmDialog(null,
						"Prima di caricare il task verifica che tutti i dati siano corretti. Caricare?",
					    "Cancella",
					    JOptionPane.YES_NO_OPTION);
				
	        	if ( d == 0 ) {
	        		
	        		pushTask = true;
	        		
	        	}
				
			}
		});
		
		selectTaskButton.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
		        JFileChooser chooser = new JFileChooser();

		        if (chooser.showOpenDialog((Component)e.getSource()) == JFileChooser.APPROVE_OPTION) {
		        	
		            File f = chooser.getSelectedFile();
		            
		            taskFileTextField.setText( f.getPath() );

		        }
			}
		});
				
		machineStatus.setBackground(SystemColor.inactiveCaption);
		
		machineInfoPane.addTab("Stato macchina", null, machineStatus, null);
		machineStatus.setLayout(null);
		

		workSpeedLabel.setBounds(30, 40, 120, 17);
		workSpeedLabel.setFont(new Font("Arial Unicode", Font.BOLD, 14));
		machineStatus.add(workSpeedLabel);
		workSpeedTextField.setEditable(false);
		
		workSpeedTextField.setBounds(160, 37, 250, 23);
		workSpeedTextField.setFont(new Font("Arial Unicode", Font.PLAIN, 14));
		workSpeedTextField.setColumns(20);
		machineStatus.add(workSpeedTextField);
		
		laserPowerLabel.setBounds(30, 71, 120, 17);
		laserPowerLabel.setFont(new Font("Arial Unicode", Font.BOLD, 14));
		machineStatus.add(laserPowerLabel);
		laserPowerTextField.setEditable(false);
		
		laserPowerTextField.setBounds(160, 68, 250, 23);
		laserPowerTextField.setFont(new Font("Arial Unicode", Font.PLAIN, 14));
		laserPowerTextField.setColumns(20);
		machineStatus.add(laserPowerTextField);
		
		workStateLabel.setBounds(30, 105, 120, 17);
		workStateLabel.setFont(new Font("Arial Unicode", Font.BOLD, 14));
		machineStatus.add(workStateLabel);
		workStateTextField.setEditable(false);
		
		workStateTextField.setBounds(160, 99, 250, 23);
		workStateTextField.setFont(new Font("Arial Unicode", Font.PLAIN, 14));
		workStateTextField.setColumns(20);
		machineStatus.add(workStateTextField);
		
		diodeCurrentLabel.setBounds(30, 139, 120, 17);
		diodeCurrentLabel.setFont(new Font("Arial Unicode", Font.BOLD, 14));
		machineStatus.add(diodeCurrentLabel);
		diodeCurrentTextField.setEditable(false);
		
		diodeCurrentTextField.setBounds(160, 133, 250, 23);
		diodeCurrentTextField.setFont(new Font("Arial Unicode", Font.PLAIN, 14));
		diodeCurrentTextField.setColumns(20);
		machineStatus.add(diodeCurrentTextField);
		
		totalCutLengthLabel.setBounds(30, 170, 120, 17);
		totalCutLengthLabel.setFont(new Font("Arial Unicode", Font.BOLD, 14));
		machineStatus.add(totalCutLengthLabel);
		totalCutLengthTextField.setEditable(false);
		
		totalCutLengthTextField.setBounds(160, 167, 250, 23);
		totalCutLengthTextField.setFont(new Font("Arial Unicode", Font.PLAIN, 14));
		totalCutLengthTextField.setColumns(20);
		machineStatus.add(totalCutLengthTextField);
		
		appInfoArea.setFont(new Font("Arial Unicode", Font.PLAIN, 18));
		appInfoArea.setRows(10);
		appInfoArea.setEditable(false);
		appInfoArea.setBounds(465, 229, 637, 461);
		machineStatus.add(appInfoArea);

		appInfoLabel.setFont(new Font("Arial Unicode", Font.BOLD, 14));
		appInfoLabel.setBounds(465, 198, 300, 17);
		machineStatus.add(appInfoLabel);
		
		gmidLabel.setFont(new Font("Arial Unicode", Font.BOLD, 14));
		gmidLabel.setBounds(10, 42, 150, 20);
		
		mainPanel.add(gmidLabel);
		gmidTextField.setEditable(false);
		gmidTextField.setFont(new Font("Arial Unicode", Font.PLAIN, 14));
		gmidTextField.setColumns(20);
		gmidTextField.setBounds(161, 42, 250, 20);
		
		mainPanel.add(gmidTextField);
		macLabel.setFont(new Font("Arial Unicode", Font.BOLD, 14));
		macLabel.setBounds(10, 73, 150, 20);
		
		mainPanel.add(macLabel);
		macTextField.setEditable(false);
		macTextField.setFont(new Font("Arial Unicode", Font.PLAIN, 14));
		macTextField.setColumns(20);
		macTextField.setBounds(161, 73, 250, 20);
		
		mainPanel.add(macTextField);
		aliveTimeLabel.setFont(new Font("Arial Unicode", Font.BOLD, 14));
		aliveTimeLabel.setBounds(872, 11, 150, 20);
		
		mainPanel.add(aliveTimeLabel);
		aliveTimeTextField.setEditable(false);
		aliveTimeTextField.setFont(new Font("Arial Unicode", Font.PLAIN, 14));
		aliveTimeTextField.setColumns(20);
		aliveTimeTextField.setBounds(1022, 11, 250, 20);
		
		mainPanel.add(aliveTimeTextField);
		swLabel.setFont(new Font("Arial Unicode", Font.BOLD, 14));
		swLabel.setBounds(446, 11, 150, 20);
		
		mainPanel.add(swLabel);
		swTextField.setEditable(false);
		swTextField.setFont(new Font("Arial Unicode", Font.PLAIN, 14));
		swTextField.setColumns(20);
		swTextField.setBounds(599, 11, 250, 20);
		
		mainPanel.add(swTextField);
		swVerLabel.setFont(new Font("Arial Unicode", Font.BOLD, 14));
		swVerLabel.setBounds(446, 42, 150, 20);
		
		mainPanel.add(swVerLabel);
		swVerTextField.setEditable(false);
		swVerTextField.setFont(new Font("Arial Unicode", Font.PLAIN, 14));
		swVerTextField.setColumns(20);
		swVerTextField.setBounds(599, 42, 250, 20);
		
		mainPanel.add(swVerTextField);
		typeLabel.setFont(new Font("Arial Unicode", Font.BOLD, 14));
		typeLabel.setBounds(446, 73, 150, 20);
		
		mainPanel.add(typeLabel);
		typeTextField.setEditable(false);
		typeTextField.setFont(new Font("Arial Unicode", Font.PLAIN, 14));
		typeTextField.setColumns(20);
		typeTextField.setBounds(599, 73, 250, 20);
		
		mainPanel.add(typeTextField);
		
		statusColorField.setFont(new Font("Arial Unicode", Font.BOLD, 40));
		statusColorField.setText("STOP");
		statusColorField.setHorizontalAlignment(SwingConstants.CENTER);
		statusColorField.setBackground(Color.LIGHT_GRAY);
		statusColorField.setBounds(1130, 44, 300, 60);
		statusColorField.setColumns(10);
		
		IsFollowingLabel.setFont(new Font("Arial Unicode", Font.BOLD, 14));
		IsFollowingLabel.setBounds(30, 232, 120, 17);
		
		machineStatus.add(IsFollowingLabel);
		IsFollowingTextField.setEditable(false);
		
		IsFollowingTextField.setFont(new Font("Arial Unicode", Font.PLAIN, 14));
		IsFollowingTextField.setColumns(20);
		IsFollowingTextField.setBounds(160, 229, 250, 23);
		
		machineStatus.add(IsFollowingTextField);
		
		PwmFreqLabel.setFont(new Font("Arial Unicode", Font.BOLD, 14));
		PwmFreqLabel.setBounds(30, 266, 120, 17);
		
		machineStatus.add(PwmFreqLabel);
		PwmFreqTextField.setEditable(false);
		
		PwmFreqTextField.setFont(new Font("Arial Unicode", Font.PLAIN, 14));
		PwmFreqTextField.setColumns(20);
		PwmFreqTextField.setBounds(160, 263, 250, 23);
		
		machineStatus.add(PwmFreqTextField);
		
		IsEmissionOnLabel.setFont(new Font("Arial Unicode", Font.BOLD, 14));
		IsEmissionOnLabel.setBounds(30, 300, 120, 17);
		
		machineStatus.add(IsEmissionOnLabel);
		IsEmissionOnTextField.setEditable(false);
		
		IsEmissionOnTextField.setFont(new Font("Arial Unicode", Font.PLAIN, 14));
		IsEmissionOnTextField.setColumns(20);
		IsEmissionOnTextField.setBounds(160, 297, 250, 23);
		
		machineStatus.add(IsEmissionOnTextField);
		
		GasTypeLabel.setFont(new Font("Arial Unicode", Font.BOLD, 14));
		GasTypeLabel.setBounds(30, 334, 120, 17);
		
		machineStatus.add(GasTypeLabel);
		GasTypeTextField.setEditable(false);
		
		GasTypeTextField.setFont(new Font("Arial Unicode", Font.PLAIN, 14));
		GasTypeTextField.setColumns(20);
		GasTypeTextField.setBounds(160, 331, 250, 23);
		
		machineStatus.add(GasTypeTextField);
		
		CurrentZLabel.setFont(new Font("Arial Unicode", Font.BOLD, 14));
		CurrentZLabel.setBounds(30, 367, 120, 17);
		
		machineStatus.add(CurrentZLabel);
		CurrentZTextField.setEditable(false);
		
		CurrentZTextField.setFont(new Font("Arial Unicode", Font.PLAIN, 14));
		CurrentZTextField.setColumns(20);
		CurrentZTextField.setBounds(160, 364, 250, 23);
		
		machineStatus.add(CurrentZTextField);
		
		CurrentHLabel.setFont(new Font("Arial Unicode", Font.BOLD, 14));
		CurrentHLabel.setBounds(30, 400, 120, 17);
		
		machineStatus.add(CurrentHLabel);
		CurrentHTextField.setEditable(false);
		
		CurrentHTextField.setFont(new Font("Arial Unicode", Font.PLAIN, 14));
		CurrentHTextField.setColumns(20);
		CurrentHTextField.setBounds(160, 397, 250, 23);
		
		machineStatus.add(CurrentHTextField);
		GasPressureLabel.setFont(new Font("Arial Unicode", Font.BOLD, 14));
		GasPressureLabel.setBounds(30, 434, 120, 17);
		
		machineStatus.add(GasPressureLabel);
		GasPressureTxtField.setEditable(false);
		GasPressureTxtField.setFont(new Font("Arial Unicode", Font.PLAIN, 14));
		GasPressureTxtField.setColumns(20);
		GasPressureTxtField.setBounds(160, 431, 250, 23);
		
		machineStatus.add(GasPressureTxtField);
		IsLaserOnLabel.setFont(new Font("Arial Unicode", Font.BOLD, 14));
		IsLaserOnLabel.setBounds(30, 468, 120, 17);
		
		machineStatus.add(IsLaserOnLabel);
		IsLaserOnTextField.setEditable(false);
		IsLaserOnTextField.setFont(new Font("Arial Unicode", Font.PLAIN, 14));
		IsLaserOnTextField.setColumns(20);
		IsLaserOnTextField.setBounds(160, 465, 250, 23);
		
		machineStatus.add(IsLaserOnTextField);
		PwmRatioLabel.setFont(new Font("Arial Unicode", Font.BOLD, 14));
		PwmRatioLabel.setBounds(30, 502, 120, 17);
		
		machineStatus.add(PwmRatioLabel);
		PwmRatioTextField.setEditable(false);
		PwmRatioTextField.setFont(new Font("Arial Unicode", Font.PLAIN, 14));
		PwmRatioTextField.setColumns(20);
		PwmRatioTextField.setBounds(160, 499, 250, 23);
		
		machineStatus.add(PwmRatioTextField);
		IsGasOnLabel.setFont(new Font("Arial Unicode", Font.BOLD, 14));
		IsGasOnLabel.setBounds(30, 537, 120, 17);
		
		machineStatus.add(IsGasOnLabel);
		IsGasOnTextField.setEditable(false);
		IsGasOnTextField.setFont(new Font("Arial Unicode", Font.PLAIN, 14));
		IsGasOnTextField.setColumns(20);
		IsGasOnTextField.setBounds(160, 534, 250, 23);
		
		machineStatus.add(IsGasOnTextField);
		TargetHeightTimeLabel.setFont(new Font("Arial Unicode", Font.BOLD, 14));
		TargetHeightTimeLabel.setBounds(30, 571, 120, 17);
		
		machineStatus.add(TargetHeightTimeLabel);
		TargetHeightTextField.setEditable(false);
		TargetHeightTextField.setFont(new Font("Arial Unicode", Font.PLAIN, 14));
		TargetHeightTextField.setColumns(20);
		TargetHeightTextField.setBounds(160, 568, 250, 23);
		
		machineStatus.add(TargetHeightTextField);
		IsAimingOnLabel.setFont(new Font("Arial Unicode", Font.BOLD, 14));
		IsAimingOnLabel.setBounds(30, 605, 120, 17);
		
		machineStatus.add(IsAimingOnLabel);
		IsAimingOnTextField.setEditable(false);
		IsAimingOnTextField.setFont(new Font("Arial Unicode", Font.PLAIN, 14));
		IsAimingOnTextField.setColumns(20);
		IsAimingOnTextField.setBounds(160, 602, 250, 23);
		
		machineStatus.add(IsAimingOnTextField);
		DiodeCurrentLabel.setFont(new Font("Arial Unicode", Font.BOLD, 14));
		DiodeCurrentLabel.setBounds(30, 636, 120, 17);
		
		machineStatus.add(DiodeCurrentLabel);
		DiodeCurrentTextField.setEditable(false);
		DiodeCurrentTextField.setFont(new Font("Arial Unicode", Font.PLAIN, 14));
		DiodeCurrentTextField.setColumns(20);
		DiodeCurrentTextField.setBounds(160, 633, 250, 23);
		
		machineStatus.add(DiodeCurrentTextField);
		CutRatioLabel.setFont(new Font("Arial Unicode", Font.BOLD, 14));
		CutRatioLabel.setBounds(30, 667, 120, 17);
		
		machineStatus.add(CutRatioLabel);
		CutRatioTextField.setEditable(false);
		CutRatioTextField.setFont(new Font("Arial Unicode", Font.PLAIN, 14));
		CutRatioTextField.setColumns(20);
		CutRatioTextField.setBounds(160, 667, 250, 23);
		
		machineStatus.add(CutRatioTextField);
		
		mainPanel.add(statusColorField);
		machineStats.setBackground(SystemColor.inactiveCaption);
		
		machineInfoPane.addTab("Statistiche Macchina", null, machineStats, null);
		machineStats.setLayout(null);
		
		gasTimeLabel.setFont(new Font("Arial Unicode", Font.BOLD, 14));
		gasTimeLabel.setBounds(30, 37, 120, 17);
		machineStats.add(gasTimeLabel);
		gasTimeTextField.setEditable(false);
						
		gasTimeTextField.setFont(new Font("Arial Unicode", Font.PLAIN, 14));
		gasTimeTextField.setColumns(20);
		gasTimeTextField.setBounds(160, 34, 250, 23);
		machineStats.add(gasTimeTextField);
						
		moveLengthLabel.setFont(new Font("Arial Unicode", Font.BOLD, 14));
		moveLengthLabel.setBounds(30, 68, 120, 17);
		machineStats.add(moveLengthLabel);
		moveLengthTextField.setEditable(false);
		
		moveLengthTextField.setFont(new Font("Arial Unicode", Font.PLAIN, 14));
		moveLengthTextField.setColumns(20);
		moveLengthTextField.setBounds(160, 68, 250, 23);
		machineStats.add(moveLengthTextField);
								
		startRateLabel.setFont(new Font("Arial Unicode", Font.BOLD, 14));
		startRateLabel.setBounds(30, 104, 120, 17);
		machineStats.add(startRateLabel);
		startRateTextField.setEditable(false);
		
		startRateTextField.setFont(new Font("Arial Unicode", Font.PLAIN, 14));
		startRateTextField.setColumns(20);
		startRateTextField.setBounds(160, 104, 250, 23);
		machineStats.add(startRateTextField);
										
		cutRateLabel.setFont(new Font("Arial Unicode", Font.BOLD, 14));
		cutRateLabel.setBounds(30, 138, 120, 17);
		machineStats.add(cutRateLabel);
		cutRateTextField.setEditable(false);
		
		cutRateTextField.setFont(new Font("Arial Unicode", Font.PLAIN, 14));
		cutRateTextField.setColumns(20);
		cutRateTextField.setBounds(160, 138, 250, 23);
		machineStats.add(cutRateTextField);
												
		workTimeLabel.setFont(new Font("Arial Unicode", Font.BOLD, 14));
		workTimeLabel.setBounds(30, 172, 120, 17);
		machineStats.add(workTimeLabel);
		workTimeTextField.setEditable(false);
		
		workTimeTextField.setFont(new Font("Arial Unicode", Font.PLAIN, 14));
		workTimeTextField.setColumns(20);
		workTimeTextField.setBounds(160, 172, 250, 23);
		machineStats.add(workTimeTextField);
														
		laserTimeLabel.setFont(new Font("Arial Unicode", Font.BOLD, 14));
		laserTimeLabel.setBounds(466, 37, 134, 17);
		machineStats.add(laserTimeLabel);
		laserTimeTextField.setEditable(false);
		
		laserTimeTextField.setFont(new Font("Arial Unicode", Font.PLAIN, 14));
		laserTimeTextField.setColumns(20);
		laserTimeTextField.setBounds(610, 37, 250, 23);
		machineStats.add(laserTimeTextField);
																
		idleTimeLabel.setFont(new Font("Arial Unicode", Font.BOLD, 14));
		idleTimeLabel.setBounds(466, 71, 134, 17);
		machineStats.add(idleTimeLabel);
		idleTimeTextField.setEditable(false);
		
		idleTimeTextField.setFont(new Font("Arial Unicode", Font.PLAIN, 14));
		idleTimeTextField.setColumns(20);
		idleTimeTextField.setBounds(610, 71, 250, 23);
		machineStats.add(idleTimeTextField);
																		
		pierceCountLabel.setFont(new Font("Arial Unicode", Font.BOLD, 14));
		pierceCountLabel.setBounds(466, 107, 134, 17);
		machineStats.add(pierceCountLabel);
		pierceCountTextField.setEditable(false);
		
		pierceCountTextField.setFont(new Font("Arial Unicode", Font.PLAIN, 14));
		pierceCountTextField.setColumns(20);
		pierceCountTextField.setBounds(610, 107, 250, 23);
		machineStats.add(pierceCountTextField);
		
		cutLengthLabel.setFont(new Font("Arial Unicode", Font.BOLD, 14));
		cutLengthLabel.setBounds(466, 141, 134, 17);
		machineStats.add(cutLengthLabel);
		cutLengthTextField.setEditable(false);
		
		cutLengthTextField.setFont(new Font("Arial Unicode", Font.PLAIN, 14));
		cutLengthTextField.setColumns(20);
		cutLengthTextField.setBounds(610, 141, 250, 23);
		machineStats.add(cutLengthTextField);

		minGasTimeLabel.setFont(new Font("Arial Unicode", Font.BOLD, 14));
		minGasTimeLabel.setBounds(995, 40, 160, 17);
		
		machineStats.add(minGasTimeLabel);
		minGasTimeField.setFont(new Font("Arial Unicode", Font.PLAIN, 14));
		minGasTimeField.setEditable(false);
		minGasTimeField.setColumns(20);
		minGasTimeField.setBounds(1165, 37, 250, 23);
		
		machineStats.add(minGasTimeField);
		maxGasTimeLabel.setFont(new Font("Arial Unicode", Font.BOLD, 14));
		maxGasTimeLabel.setBounds(1465, 40, 160, 17);
		
		machineStats.add(maxGasTimeLabel);
		maxGasTimeTextField.setFont(new Font("Arial Unicode", Font.PLAIN, 14));
		maxGasTimeTextField.setEditable(false);
		maxGasTimeTextField.setColumns(20);
		maxGasTimeTextField.setBounds(1635, 37, 250, 23);
		
		machineStats.add(maxGasTimeTextField);
		minCutLengthLabel.setFont(new Font("Arial Unicode", Font.BOLD, 14));
		minCutLengthLabel.setBounds(995, 74, 160, 17);
		
		machineStats.add(minCutLengthLabel);
		minCutLengthTextField.setFont(new Font("Arial Unicode", Font.PLAIN, 14));
		minCutLengthTextField.setEditable(false);
		minCutLengthTextField.setColumns(20);
		minCutLengthTextField.setBounds(1165, 71, 250, 23);
		
		machineStats.add(minCutLengthTextField);
		maxCutlengthLabel.setFont(new Font("Arial Unicode", Font.BOLD, 14));
		maxCutlengthLabel.setBounds(1465, 74, 160, 17);
		
		machineStats.add(maxCutlengthLabel);
		maxCutlengthTextField.setFont(new Font("Arial Unicode", Font.PLAIN, 14));
		maxCutlengthTextField.setEditable(false);
		maxCutlengthTextField.setColumns(20);
		maxCutlengthTextField.setBounds(1635, 71, 250, 23);
		
		machineStats.add(maxCutlengthTextField);
		minWorkTimeLabel.setFont(new Font("Arial Unicode", Font.BOLD, 14));
		minWorkTimeLabel.setBounds(995, 110, 160, 17);
		
		machineStats.add(minWorkTimeLabel);
		minWorkTimeTextField.setFont(new Font("Arial Unicode", Font.PLAIN, 14));
		minWorkTimeTextField.setEditable(false);
		minWorkTimeTextField.setColumns(20);
		minWorkTimeTextField.setBounds(1165, 107, 250, 23);
		
		machineStats.add(minWorkTimeTextField);
		maxWorkTimeLabel.setFont(new Font("Arial Unicode", Font.BOLD, 14));
		maxWorkTimeLabel.setBounds(1465, 110, 160, 17);
		
		machineStats.add(maxWorkTimeLabel);
		maxWorkTimeTextField.setFont(new Font("Arial Unicode", Font.PLAIN, 14));
		maxWorkTimeTextField.setEditable(false);
		maxWorkTimeTextField.setColumns(20);
		maxWorkTimeTextField.setBounds(1635, 107, 250, 23);
		
		machineStats.add(maxWorkTimeTextField);
		minMoveLengthLabel.setFont(new Font("Arial Unicode", Font.BOLD, 14));
		minMoveLengthLabel.setBounds(995, 144, 160, 17);
		
		machineStats.add(minMoveLengthLabel);
		minMoveLengthTextField.setFont(new Font("Arial Unicode", Font.PLAIN, 14));
		minMoveLengthTextField.setEditable(false);
		minMoveLengthTextField.setColumns(20);
		minMoveLengthTextField.setBounds(1165, 141, 250, 23);
		
		machineStats.add(minMoveLengthTextField);
		maxMoveLengthLabel.setFont(new Font("Arial Unicode", Font.BOLD, 14));
		maxMoveLengthLabel.setBounds(1465, 144, 160, 17);
		
		machineStats.add(maxMoveLengthLabel);
		maxMoveLengthTextField.setFont(new Font("Arial Unicode", Font.PLAIN, 14));
		maxMoveLengthTextField.setEditable(false);
		maxMoveLengthTextField.setColumns(20);
		maxMoveLengthTextField.setBounds(1635, 141, 250, 23);
		
		machineStats.add(maxMoveLengthTextField);
		minIdleTimeLabel.setFont(new Font("Arial Unicode", Font.BOLD, 14));
		minIdleTimeLabel.setBounds(995, 178, 160, 17);
		
		machineStats.add(minIdleTimeLabel);
		minIdleTimeTextField.setFont(new Font("Arial Unicode", Font.PLAIN, 14));
		minIdleTimeTextField.setEditable(false);
		minIdleTimeTextField.setColumns(20);
		minIdleTimeTextField.setBounds(1165, 175, 250, 23);
		
		machineStats.add(minIdleTimeTextField);
		maxIdleTimeLabel.setFont(new Font("Arial Unicode", Font.BOLD, 14));
		maxIdleTimeLabel.setBounds(1465, 178, 160, 17);
		
		machineStats.add(maxIdleTimeLabel);
		maxIdleTimeTextField.setFont(new Font("Arial Unicode", Font.PLAIN, 14));
		maxIdleTimeTextField.setEditable(false);
		maxIdleTimeTextField.setColumns(20);
		maxIdleTimeTextField.setBounds(1635, 175, 250, 23);
		
		machineStats.add(maxIdleTimeTextField);
		minLaserTimeLabel.setFont(new Font("Arial Unicode", Font.BOLD, 14));
		minLaserTimeLabel.setBounds(995, 209, 160, 17);
		
		machineStats.add(minLaserTimeLabel);
		minLaserTimeTextField.setFont(new Font("Arial Unicode", Font.PLAIN, 14));
		minLaserTimeTextField.setEditable(false);
		minLaserTimeTextField.setColumns(20);
		minLaserTimeTextField.setBounds(1165, 206, 250, 23);
		
		machineStats.add(minLaserTimeTextField);
		maxLaserTimeLabel.setFont(new Font("Arial Unicode", Font.BOLD, 14));
		maxLaserTimeLabel.setBounds(1465, 209, 160, 17);
		
		machineStats.add(maxLaserTimeLabel);
		maxLaserTimeTextField.setFont(new Font("Arial Unicode", Font.PLAIN, 14));
		maxLaserTimeTextField.setEditable(false);
		maxLaserTimeTextField.setColumns(20);
		maxLaserTimeTextField.setBounds(1635, 206, 250, 23);
		
		machineStats.add(maxLaserTimeTextField);
		minPierceCountLabel.setFont(new Font("Arial Unicode", Font.BOLD, 14));
		minPierceCountLabel.setBounds(995, 240, 160, 17);
		
		machineStats.add(minPierceCountLabel);
		minPierceCountTextField.setFont(new Font("Arial Unicode", Font.PLAIN, 14));
		minPierceCountTextField.setEditable(false);
		minPierceCountTextField.setColumns(20);
		minPierceCountTextField.setBounds(1165, 237, 250, 23);
		
		machineStats.add(minPierceCountTextField);
		maxPierceCountLabel.setFont(new Font("Arial Unicode", Font.BOLD, 14));
		maxPierceCountLabel.setBounds(1465, 240, 160, 17);
		
		machineStats.add(maxPierceCountLabel);
		maxPierceCountTextField.setFont(new Font("Arial Unicode", Font.PLAIN, 14));
		maxPierceCountTextField.setEditable(false);
		maxPierceCountTextField.setColumns(20);
		maxPierceCountTextField.setBounds(1635, 237, 250, 23);
		
		machineStats.add(maxPierceCountTextField);
		
		new Thread( almScrolPanel ).start();
		
		dailyCuttingPanel.setContentType("text/html");
		dailyCuttingPanel.setFont(new Font("Arial Unicode", Font.PLAIN, 18));
		dailyCuttingPanel.setEditable(false);
		dailyCuttingPanel.setBounds(20, 339, 355, 550);
		
		dailyCuttingScrollPane = new JScrollPane(dailyCuttingPanel);
		dailyCuttingScrollPane.setBounds(20, 339, 355, 381);
		
		machineStats.add(dailyCuttingScrollPane);
		
		dailyPiercingPanel.setFont(new Font("Arial Unicode", Font.PLAIN, 18));
		dailyPiercingPanel.setEditable(false);
		dailyPiercingPanel.setContentType("text/html");
		dailyPiercingPanel.setBounds(395, 339, 355, 550);
		
		dailyPiercingScrollPane = new JScrollPane(dailyPiercingPanel);
		dailyPiercingScrollPane.setBounds(395, 339, 355, 381);
		
		machineStats.add(dailyPiercingScrollPane);
		
		dailyLaserPanel.setFont(new Font("Arial Unicode", Font.PLAIN, 18));
		dailyLaserPanel.setEditable(false);
		dailyLaserPanel.setContentType("text/html");
		dailyLaserPanel.setBounds(770, 339, 355, 550);
		
		dailyLaserScrollPane = new JScrollPane(dailyLaserPanel);
		dailyLaserScrollPane.setBounds(770, 339, 355, 381);
		
		machineStats.add(dailyLaserScrollPane);
		
		dailyGasopenPanel.setFont(new Font("Arial Unicode", Font.PLAIN, 18));
		dailyGasopenPanel.setEditable(false);
		dailyGasopenPanel.setContentType("text/html");
		dailyGasopenPanel.setBounds(1145, 339, 355, 550);
		
		dailyGasopenScrollPane = new JScrollPane(dailyGasopenPanel);
		dailyGasopenScrollPane.setBounds(1145, 339, 270, 381);
		
		machineStats.add(dailyGasopenScrollPane);
		
		dailyCuttingLabel.setFont(new Font("Arial Unicode", Font.BOLD, 14));
		dailyCuttingLabel.setBounds(20, 311, 120, 17);
		machineStats.add(dailyCuttingLabel);
		
		runTimePanel.setFont(new Font("Arial Unicode", Font.PLAIN, 18));
		runTimePanel.setEditable(false);
		runTimePanel.setContentType("text/html");
		runTimePanel.setBounds(1520, 339, 355, 550);
		
		runTimeScrollPane = new JScrollPane(runTimePanel);
		runTimeScrollPane.setBounds(1520, 339, 355, 470);
		
		machineStats.add(runTimeScrollPane);
		
		dailyPiercingLabel.setFont(new Font("Arial Unicode", Font.BOLD, 14));
		dailyPiercingLabel.setBounds(395, 311, 120, 17);
		
		machineStats.add(dailyPiercingLabel);
		dailyLaserLabel.setFont(new Font("Arial Unicode", Font.BOLD, 14));
		dailyLaserLabel.setBounds(770, 311, 120, 17);
		
		machineStats.add(dailyLaserLabel);
		dailyGasopenLabel.setFont(new Font("Arial Unicode", Font.BOLD, 14));
		dailyGasopenLabel.setBounds(1145, 311, 120, 17);
		
		machineStats.add(dailyGasopenLabel);
		runTimeLabel.setFont(new Font("Arial Unicode", Font.BOLD, 14));
		runTimeLabel.setBounds(1520, 311, 120, 17);
		
		machineStats.add(runTimeLabel);
		dacD.setSize(471, 668);
		dacD.setLocation(5, 52);
		dacW.setSize(471, 668);
		dacW.setLocation(486, 52);
		dacM.setSize(453, 668);
		dacM.setLocation(967, 52);
		
		chartPanel.setLayout(null);
		chartPanel.add( dacD );
		chartPanel.add( dacW );
		chartPanel.add( dacM );
		
		machineInfoPane.addTab("Grafici", null, chartPanel, null);
		
		orderButtonGroup.add( secondiRB );
		orderButtonGroup.add( minutiRB );
		
		secondiRB.setSelected(true);
		secondiRB.setBounds(5, 25, 100, 20);
		chartPanel.add(secondiRB);
		
		minutiRB.setBounds(107, 25, 100, 20);
		chartPanel.add(minutiRB);
		
		JLabel lblSelezionaVisualizzazione = new JLabel("Seleziona Visualizzazione");
		lblSelezionaVisualizzazione.setFont(new Font("Dialog", Font.BOLD, 16));
		lblSelezionaVisualizzazione.setBounds(10, 0, 250, 25);
		chartPanel.add(lblSelezionaVisualizzazione);
		
		machineInfoPane.addTab( "Allarmi", null, alarmPabel, null );
		
		alarmPabel.setBackground(SystemColor.inactiveCaption);
		alarmPabel.setLayout(null);
		
		almScrolPanel.setBounds(10, 10, 1407, 600);
		alarmPabel.add( almScrolPanel );
		
		nonConnessoField = new JTextField();
		nonConnessoField.setEditable(false);
		nonConnessoField.setText("RAYBOX NON CONNESSO");
		nonConnessoField.setHorizontalAlignment(SwingConstants.CENTER);
		nonConnessoField.setFont(new Font("Dialog", Font.BOLD, 25));
		nonConnessoField.setColumns(10);
		nonConnessoField.setBackground(Color.RED);
		nonConnessoField.setBounds(1080, 115, 350, 30);
		
		nonConnessoField.setVisible( false );
		
		mainPanel.add(nonConnessoField);
		
		macchianaNonConnessa = new JTextField();
		macchianaNonConnessa.setEditable(false);
		macchianaNonConnessa.setText("MACCHINA NON CONNESSA");
		macchianaNonConnessa.setHorizontalAlignment(SwingConstants.CENTER);
		macchianaNonConnessa.setFont(new Font("Dialog", Font.BOLD, 25));
		macchianaNonConnessa.setColumns(10);
		macchianaNonConnessa.setBackground(Color.RED);
		macchianaNonConnessa.setBounds(715, 115, 350, 30);
		
		macchianaNonConnessa.setVisible( false );
		
		mainPanel.add(macchianaNonConnessa);
		
		this.getContentPane().setLayout(groupLayout);
		
		/*
		 * viene visualizzata la finestra
		 */
		 this.pack();
		 this.setVisible(true);
		 
		 populateTextArray();
	}
	
	/*
	 * popola l'array dei campi testo
	 */
	private void populateTextArray() {

		textFields.put( "gasTime", gasTimeTextField );
		textFields.put( "moveLength", moveLengthTextField );
		textFields.put( "startRate", startRateTextField );
		textFields.put( "cutRate", cutRateTextField );
		textFields.put( "workTime", workTimeTextField );
		textFields.put( "laserTime", laserTimeTextField );
		textFields.put( "idleTime", idleTimeTextField );
		textFields.put( "pierceCount", pierceCountTextField );
		textFields.put( "cutLength", cutLengthTextField );
		textFields.put( "taskName", taskNameTextField );
		textFields.put( "taskFile", taskFileTextField );
		textFields.put( "taskIdentifier", taskIdentifierTextField );
		textFields.put( "material", materialTextField );
		textFields.put( "thickness", thicknessTextField );
		textFields.put( "count", countTextField );
		textFields.put( "srvName", srvNameTextField );
		textFields.put( "srvAdr", srvAdrTextField );
		textFields.put( "gmid", gmidTextField );
		textFields.put( "macAddress", macTextField );
		textFields.put( "appName", swTextField );
		textFields.put( "appVer", swVerTextField );
		textFields.put( "appType", typeTextField );
		textFields.put( "aliveTime", aliveTimeTextField );
		textFields.put( "statusColor", statusColorField );
		textFields.put( "IsFollowing", IsFollowingTextField );
		textFields.put( "PwmFreq", PwmFreqTextField );
		textFields.put( "IsEmissionOn", IsEmissionOnTextField );
		textFields.put( "GasType", GasTypeTextField );
		textFields.put( "CurrentZ", CurrentZTextField );
		textFields.put( "CurrentH", CurrentHTextField );
		textFields.put( "GasPressure", GasPressureTxtField );
		textFields.put( "IsLaserOn", IsLaserOnTextField );
		textFields.put( "PwmRatio", PwmRatioTextField );
		textFields.put( "IsGasOn", IsGasOnTextField );
		textFields.put( "TargetHeight", TargetHeightTextField );
		textFields.put( "IsAimingOn", IsAimingOnTextField );
		textFields.put( "DiodeCurrent", DiodeCurrentTextField );
		textFields.put( "CutRatio", CutRatioTextField );
		textFields.put( "workSpeed", workSpeedTextField );
		textFields.put( "laserPower", laserPowerTextField );
		textFields.put( "workState", workStateTextField );
		textFields.put( "diodeCurrent", diodeCurrentTextField );
		textFields.put( "totalCutLength", totalCutLengthTextField );
		textFields.put( "appInfo", appInfoArea );
		textFields.put( "minGasTime", minGasTimeField );
		textFields.put( "maxGasTime", maxGasTimeTextField );
		textFields.put( "minCutLength", minCutLengthTextField );
		textFields.put( "maxCutlength", maxCutlengthTextField );
		textFields.put( "minWorkTime", minWorkTimeTextField );
		textFields.put( "maxWorkTime", maxWorkTimeTextField );
		textFields.put( "minMoveLength", minMoveLengthTextField );
		textFields.put( "maxMoveLength", maxMoveLengthTextField );
		textFields.put( "minIdleTime", minIdleTimeTextField );
		textFields.put( "maxIdleTime", maxIdleTimeTextField );
		textFields.put( "minLaserTime", minLaserTimeTextField );
		textFields.put( "maxLaserTime", maxLaserTimeTextField );
		textFields.put( "minPierceCount", minPierceCountTextField );
		textFields.put( "maxPierceCount", maxPierceCountTextField );
		textFields.put( "dailyCutting", dailyCuttingPanel );
		textFields.put( "dailyPiercing", dailyPiercingPanel );
		textFields.put( "dailyLaser", dailyLaserPanel );
		textFields.put( "dailyGasopen", dailyGasopenPanel );
		textFields.put( "runTime", runTimePanel );
		textFields.put( "uploadResult", uploadResultField );
		textFields.put( "historyTask", historyPane );
		textFields.put( "startTime", startTimeTextField );
		textFields.put( "stopTime", stopTimeTextField );
		textFields.put( "standbyTime", standbyTimeTextField );
		textFields.put( "altroTime", altroTimeTextField );
		textFields.put( "pezziProd", pezziProdTextField );
		textFields.put( "startTimeW", startTimeWTextField );
		textFields.put( "stopTimeW", stopTimeWTextField );
		textFields.put( "standbyTimeW", standbyTimeWTextField );
		textFields.put( "altroTimeW", altroTimeWTextField );
		textFields.put( "pezziProdW", pezziProdWTextField );
		textFields.put( "startTimeM", startTimeMTextField );
		textFields.put( "stopTimeM", stopTimeMTextField );
		textFields.put( "standbyTimeM", standbyTimeMTextField );
		textFields.put( "altroTimeM", altroTimeMTextField );
		textFields.put( "pezziProdM", pezziProdMTextField );
		textFields.put( "dataPresuntaLavorazione", dataPresuntaLavorazione );
		textFields.put( "tempoTotale", tempoTotaleTextField );
		textFields.put( "tempoTotaleW", tempoTotaleWTextField );
		textFields.put( "tempoTotaleM", tempoTotaleMTextField );
		textFields.put( "commessa_1", commessa_1Field );
		textFields.put( "commessa_2", commessa_2Field );
		textFields.put( "commessa_3", commessa_3Field );
		textFields.put( "nPezzi_1", nPezzi_1Field );
		textFields.put( "nPezzi_2", nPezzi_2Field );
		textFields.put( "nPezzi_3", nPezzi_3Field );
		textFields.put( "nLastre", nLastreField );
		textFields.put( "srvAdr", srvAdrTextField );
		
		
	}
	
	/*
	 * setta il valore
	 */
	public void setTextValue( String fieldName, String value ) {
		setTextValue( fieldName, value,  "textField" ); 
	}
	
	public void setTextValue( String fieldName, String value, String fieldTipe ) {

		if ( fieldName != null && value != null && textFields.get( fieldName ) != null ) {
			
			switch (fieldTipe) {
			case "textField":
				JTextField tmpTF = new JTextField();
				tmpTF = (JTextField) textFields.get( fieldName );
				tmpTF.setText(value);
				break;
			case "textArea":
				JTextArea tmpTA = new JTextArea();
				tmpTA = (JTextArea) textFields.get( fieldName );
				tmpTA.setText(value);
				break;
			case "editorPane":
				JEditorPane tmpEP = new JEditorPane();
				tmpEP = (JEditorPane) textFields.get( fieldName );
				tmpEP.setText(value);
				break;
			case "JTextPane":
				JTextPane tmpTP = new JTextPane();
				tmpTP = (JTextPane) textFields.get( fieldName );
				tmpTP.setText(value);
				break;
			case "JDateChooser":
				JDateChooser tmpDC = new JDateChooser();
				tmpDC = (JDateChooser) textFields.get( fieldName );
				
				try {
					
					//java.util.Date dateTmp = new SimpleDateFormat("dd-MM-yyyy").parse( value );
					java.util.Date dateTmp = new SimpleDateFormat("yyyy-MM-dd").parse( value );
					
					tmpDC.setDate( dateTmp );
					
				} catch (ParseException e) {

					e.printStackTrace();
				}
				break;
			}
			
		}
		
	}
	
	/*
	 * legge il valore
	 */
	public String getTextValue( String fieldName ) {
		return getTextValue( fieldName, "textField" ); 
	}
	
	public String getTextValue( String fieldName, String fieldTipe ) {
		
		String s = "";
		
		if ( fieldName != null && textFields.get( fieldName ) != null ) {
			
			switch (fieldTipe) {
			case "textField":
				JTextField tmpTF = new JTextField();
				tmpTF = (JTextField) textFields.get( fieldName );
				s = tmpTF.getText();
				break;
			case "textArea":
				JTextArea tmpTA = new JTextArea();
				tmpTA = (JTextArea) textFields.get( fieldName );
				s = tmpTA.getText();
				break;
			case "editorPane":
				JEditorPane tmpEP = new JEditorPane();
				tmpEP = (JEditorPane) textFields.get( fieldName );
				s = tmpEP.getText();
				break;
			case "JTextPane":
				JTextPane tmpTP = new JTextPane();
				tmpTP = (JTextPane) textFields.get( fieldName );
				s = tmpTP.getText();
				break;
			case "JDateChooser":
				JDateChooser tmpDC = new JDateChooser();
				tmpDC = (JDateChooser) textFields.get( fieldName );
				SimpleDateFormat df = new SimpleDateFormat("yyyyMMdd");
				if ( tmpDC.getDate()!= null )
					s = df.format( tmpDC.getDate() ) + " 00:00:00";
				break;
			}
			
		}
		
		return s;
	}
	
	/*
	 * setta il colore di sfondo
	 */
	public void setBackgroundColor( String fieldName, Color value ) {
		setBackgroundColor( fieldName, value, "textField" ); 
	}
	
	public void setBackgroundColor( String fieldName, Color value, String fieldTipe ) {
		
		if ( fieldName != null && value != null && textFields.get( fieldName ) != null ) {

			switch (fieldTipe) {
			case "textField":
				JTextField tmpTF = new JTextField();
				tmpTF = (JTextField) textFields.get( fieldName );
				tmpTF.setBackground( value );
				break;
			case "textArea":
				JTextArea tmpTA = new JTextArea();
				tmpTA = (JTextArea) textFields.get( fieldName );
				tmpTA.setBackground( value );
				break;
			case "editorPane":
				JEditorPane tmpEP = new JEditorPane();
				tmpEP = (JEditorPane) textFields.get( fieldName );
				tmpEP.setBackground( value );
				break;
			case "JTextPane":
				JTextPane tmpTP = new JTextPane();
				tmpTP = (JTextPane) textFields.get( fieldName );
				tmpTP.setBackground( value );
				break;
			}
			
		}
		
	}
	
	/*
	 * tasto send task premuto
	 */
	public boolean getPushTask( ) {
		
		return pushTask;
		
	}
	
	/*
	 * reset send task 
	 */
	public void resetPushTask( ) {
		
		pushTask = false;
		
	}
	
	/*
	 * tasto asign task premuto
	 */
	public boolean getAssignTask( ) {
		
		return assignTask;
		
	}
	
	/*
	 * reset asign task 
	 */
	public void resetAssignTask( ) {
		
		assignTask = false;
		
	}
	
	/*
	 * tasto delete task premuto
	 */
	public boolean getDeleteTask( ) {
		
		return deleteTask;
		
	}
	
	/*
	 * identifier
	 */
	public String getIdentifier( ) {
		
		return idIdentifier;
		
	}
	
	/*
	 * reset delete task 
	 */
	public void resetDeleteTask( ) {
		
		deleteTask = false;
		
	}
	
	/*
	 * set allarme
	 */
	public void setAlarm( int almIndex, String code, String msg ) {
		
		almScrolPanel.setAlarm( almIndex, code, msg );
		
	}
	
	/*
	 * reset allarme
	 */
	public void resetAlarm( int almIndex ) {
		
		//almScrolPanel.resetAlarm( almIndex );
		
	}
	
	/*
	 * add item menu 
	 */
	public void addMenuItem( String menuName, String serverIP ) {
		
		emptyMenuItem = new JMenuItem( menuName );
		emptyMenuItem.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent evt) {
        		
        		machineIP = serverIP;
        		
        	}
        });
		selectMenu.add( emptyMenuItem );
		
	}
	
	/*
	 * remove item menu 
	 */
	public void removeAllMenuItem() {
		
		if ( selectMenu != null )
			selectMenu.removeAll();
		
	}
	
	/*
	 * get machine ip
	 */
	public String getMachineIP() {
		
		return machineIP;
		
	}
	
	/*
	 * set machine ip
	 */
	public void setMachineIP( String ip ) {
		
		machineIP = ip;
		
	}
	
	/*
	 * get New History Day
	 */
	public boolean getNewHistDay() {
		
		boolean tmpB = findHistDate;
		
		findHistDate = false;
		
		return tmpB;
		
	}
	
	/*
	 * get History Day
	 */
	public String getHistDay() {
		
		return histDate;
		
	}
	
	/*
	 * get radio secondi selected
	 */
	public boolean gesSecondiRB() {
		
		return secondiRB.isSelected();
		
	}
	
	/*
	 * get radio minuti selected
	 */
	public boolean gesMinutiRB() {
		
		return minutiRB.isSelected();
		
	}
	
	public void serverErrorVisible() {
		
		nonConnessoField.setVisible( true );
		
	}
	
	public void serverErrorInvisible() {
		
		nonConnessoField.setVisible( false );
		
	}
	
	public void macchinaErrorVisible() {
		
		macchianaNonConnessa.setVisible( true );
		
	}
	
	public void macchinaErrorInvisible() {
		
		macchianaNonConnessa.setVisible( false );
		
	}
	
}
