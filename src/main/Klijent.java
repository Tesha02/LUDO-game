package main;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintStream;
import java.net.ConnectException;
import java.net.Socket;
import java.text.SimpleDateFormat;
import java.util.Date;

import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.text.DefaultCaret;

public class Klijent extends JFrame implements Runnable {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	public static BufferedReader odServera;
	public static PrintStream kaServeru;
	public static BufferedReader in;
	private LogInDialog logInDialog = new LogInDialog();
	private String name = "";
	private String host = "";
	boolean keepRunning = true;
	private Socket komSoket;
	private static final int PORT_NUMBER = 9004;
	JButton newGame = new JButton("Nova igra");
	JButton rollDice = new JButton("Baci kocku!");
	private static JTextArea logArea = new JTextArea(10, 30);
	private GamePanel gamePanel;

	public Klijent() {
		logIn();
		gamePanel = new GamePanel(this);
		new Thread(this).start();
	}

	public static void main(String[] args) {
		try {
			String className = UIManager.getCrossPlatformLookAndFeelClassName();
			UIManager.setLookAndFeel(className);
		} catch (Exception e) {
		}
		SwingUtilities.invokeLater(new Runnable() {
			@Override
			public void run() {
				new Klijent();
			}
		});
	}

	@Override
	public void run() {
		try {
			komSoket = new Socket(host, PORT_NUMBER);
			odServera = new BufferedReader(new InputStreamReader(komSoket.getInputStream()));
			kaServeru = new PrintStream(komSoket.getOutputStream());
			keepRunning = true;
			while (keepRunning) {
				String input = odServera.readLine();
				if (input == null) {
					keepRunning = false;
				} else if (input.length() > 1) {
					String actionCode = input.substring(0, 2);
					String parameters = input.substring(2);
					switch (actionCode) {
					case ActionCode.SUBMIT: {
						kaServeru.println(ActionCode.NAME + name);
						break;
					}
					case ActionCode.REJECTED: {
						JOptionPane.showMessageDialog(null, "Uneto ime je zauzeto!");
						logIn();
						kaServeru.println(ActionCode.NAME + name);
						break;
					}
					case ActionCode.ACCEPTED: {
						openWindow();
						break;
					}
					case ActionCode.JOINED: {
						log("Igrač " + parameters + " se pridružio igri.");
						break;
					}
					case ActionCode.MY_TURN:{
						gamePanel.setMyTurn(true);
						rollDice.setEnabled(true);
						JOptionPane.showMessageDialog(null, "Vi ste na potezu!");
						break;
					}
					case ActionCode.YOUR_COLOR:{
						int color = Integer.parseInt(parameters);
						gamePanel.setColor(color);
						break;
					}
					case ActionCode.DICE_RESULT:{
						String parameters2 = input.substring(3);
						String parameters3 = input.substring(2,3);
						if(gamePanel.getMyTurn()) {
							gamePanel.diceRolledMe(Integer.parseInt(parameters3));
							rollDice.setEnabled(false);
							gamePanel.setMyTurn(false);
							if(gamePanel.isVictory()) {
								kaServeru.println(ActionCode.WINNER+name);
							}
							else kaServeru.println(ActionCode.END_TURN + "," +Integer.toString(gamePanel.getIndexOfMovedPiece())+","+Integer.toString(gamePanel.getXOfMovedPiece()) +","+ Integer.toString(gamePanel.getYOfMovedPiece()) +","+ Integer.toString(gamePanel.getColor()) +","+ name);
						}else {
							gamePanel.diceRolledOpponents(Integer.parseInt(parameters3));
						}
						repaint();
						log(parameters2 + " je bacio kocku i dobio " + parameters3);
						break;
					}
					case ActionCode.INDEX_OF_MOVED_PIECE:{
						if(!gamePanel.getMyTurn()) {
							String[] inputSplitted = input.split(",");
							int index = Integer.parseInt(inputSplitted[1]);
							int x = Integer.parseInt(inputSplitted[2]);
							int y = Integer.parseInt(inputSplitted[3]);
							int color = Integer.parseInt(inputSplitted[4]);
							if(index==-1||(x==-1||y==-1)) {
								break;
							}
							gamePanel.moveOpponentsPiece(index,x,y,color);
							repaint();
						}
						break;
					}
					case ActionCode.MESSAGE: {
						log(parameters);
						break;
					}
					case ActionCode.WINNER:{
						JOptionPane.showMessageDialog(null, "Igrač " + parameters + " je pobedio. Igra je gotova!");
						rollDice.setEnabled(false);
						close();
						break;
					}
					case ActionCode.QUIT: {
						JOptionPane.showMessageDialog(null, "Igrač " + parameters + " je napustio igru.");
						break;
					}
					default:
						throw new IllegalArgumentException("Unexpected value: " + actionCode);
					}
				}
			}
		} catch (ConnectException e) {
			JOptionPane.showMessageDialog(null, "Server je ugašen!");
		} catch (Exception e) {
			JOptionPane.showMessageDialog(null, "Konekcija sa serverom je prekinuta!" + " " + e);
		} finally {
			close();
		}
	}

	public void initGUI() {
		// listeners
		addWindowListener(new WindowAdapter() {
			public void windowClosing(WindowEvent e) {
				close();
			}
		});
		// main panel
		JPanel mainPanel = new JPanel();
		mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
		mainPanel.setBackground(Color.CYAN);
		add(mainPanel, BorderLayout.CENTER);

		// game panel
		JPanel gPanel = new JPanel();
		mainPanel.add(gPanel);
		gPanel.add(gamePanel, BorderLayout.CENTER);

		// button panel
		JPanel buttonPanel = new JPanel();
		buttonPanel.setPreferredSize(new Dimension(100, 100));
		add(buttonPanel, BorderLayout.WEST);
		buttonPanel.add(rollDice);
		rollDice.setEnabled(false);
		getRootPane().setDefaultButton(rollDice);
		
		// message area
		logArea.setEditable(false);
		JScrollPane scrollPane = new JScrollPane(logArea);
		scrollPane.setPreferredSize(new Dimension(60,20));
		DefaultCaret caret = (DefaultCaret) logArea.getCaret();
		caret.setUpdatePolicy(DefaultCaret.ALWAYS_UPDATE);
		add(scrollPane, BorderLayout.NORTH);
		
		rollDice.addActionListener(new ActionListener() {	
			public void actionPerformed(ActionEvent e) {
				kaServeru.println(ActionCode.ROLL+name);
			}
		});
	}

	private void openWindow() {
		initGUI();
		setTitle("Ludo: " + name);
		pack();
		setSize(1000, 1000);
		setResizable(true);
		setLocationRelativeTo(null);
		setVisible(true);
		setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
	}

	private void logIn() {
		logInDialog.setVisible(true);
		if (!logInDialog.isCanceled()) {
			host = logInDialog.getIPAdress();
			name = logInDialog.getUserName();
		} else {
			close();
		}
	}

	public void close() {
		keepRunning = false;
		try {
			if (kaServeru != null) {
				kaServeru.println(ActionCode.QUIT+name);
			}
			if (komSoket != null) {
				komSoket.close();
			}
		} catch (Exception e) {
		}
		System.exit(0);
	}

	public void log(String message) {
		Date time = new Date();
		SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy, HH:mm:ss");
		String timeStamp = dateFormat.format(time);
		logArea.append(timeStamp + " " + message + "\n");
	}
}