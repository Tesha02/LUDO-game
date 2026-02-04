package Server;

import java.awt.BorderLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

import java.io.*;
import java.net.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.concurrent.*;

import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.text.DefaultCaret;

public class Server extends JFrame implements Runnable {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private static final int PORT_NUMBER = 9004;
	ServerSocket serverSocket;
	private static final ExecutorService threadPool = Executors.newCachedThreadPool();
	private static JTextArea logArea = new JTextArea(10, 30);
	private static JButton startButton = new JButton("Start");

	Server() {
		initGUI();
		setTitle("LudoGame - SERVER log");
		pack();
		setLocationRelativeTo(null);
		setVisible(true);
		setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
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
				new Server();
			}
		});
	}

	public void log(String message) {
		Date time = new Date();
		SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy, HH:mm:ss");
		String timeStamp = dateFormat.format(time);
		logArea.append(timeStamp + " " + message + "\n");
	}

	private void initGUI() {
		// listeners
		addWindowListener(new WindowAdapter() {
			public void windowClosing(WindowEvent e) {
				stop();
				System.exit(0);
			}
		});

		// main panel
		JPanel mainPanel = new JPanel();
		mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
		add(mainPanel, BorderLayout.CENTER);

		// log area
		logArea.setEditable(false);
		JScrollPane scrollPane = new JScrollPane(logArea);
		mainPanel.add(scrollPane);
		DefaultCaret caret = (DefaultCaret) logArea.getCaret();
		caret.setUpdatePolicy(DefaultCaret.ALWAYS_UPDATE);

		// button panel
		JPanel buttonPanel = new JPanel();
		add(buttonPanel, BorderLayout.SOUTH);
		startButton.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				startServer();
			}
		});
		buttonPanel.add(startButton);
		getRootPane().setDefaultButton(startButton);
	}

	private void startServer() {
		startButton.setEnabled(false);
		new Thread(this).start();
	}
	
	@Override
	public void run() {
		startButton.setEnabled(false);
		try {
			log("Server je pokrenut, čeka na konekciju...");
			serverSocket = new ServerSocket(PORT_NUMBER);
			while (true) {
				Socket commsSocket = serverSocket.accept();
				log("Uspostavljena je nova konekcija...");
				threadPool.submit(new PlayerHandler(commsSocket, this));
			}
		} catch (IOException e) {
			log("Exception prilikom osluskivanja na portu: " + PORT_NUMBER + " " + e);
		} finally {
			try {
				if (!serverSocket.isClosed()) {
					serverSocket.close();
				}
			} catch (Exception e2) {}
		}
	}

	private void stop() {
		if (serverSocket != null && !serverSocket.isClosed()) {
			try {
				serverSocket.close();
			} catch (Exception e) {
				log("Neuspešan prekid konekcije sa strane servera!" + e);
			}
		}
	}

}