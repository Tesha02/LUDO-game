package main;

import java.awt.BorderLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class LogInDialog extends JDialog {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private boolean canceled = false;
	private JTextField ipAdress = new JTextField(2);
	private JTextField userName = new JTextField(2);
	
	public LogInDialog() {
		setTitle("LudoGame - Log in");
		initGUI();
		setModal(true);
		pack();
		setLocationRelativeTo(null);
		setResizable(false);
	}
	
	private void initGUI(){
		//main panel
		JPanel mainPanel = new JPanel();
		mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
		add(mainPanel, BorderLayout.CENTER);
		
		JLabel ipAdressLabel = new JLabel("IP adresa: ");
		mainPanel.add(ipAdressLabel);
		mainPanel.add(ipAdress);
		JLabel userNameLabel = new JLabel("Korisničko ime: ");
		mainPanel.add(userNameLabel);
		mainPanel.add(userName);
		
		//button panel
		JPanel buttonPanel = new JPanel();
		add(buttonPanel, BorderLayout.SOUTH);
		JButton ok = new JButton("OK");
		ok.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				ok();		
			}
		});
		buttonPanel.add(ok);
		JButton cancel = new JButton("Izađi");
		cancel.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				cancel();		
			}
		});
		buttonPanel.add(cancel);
		getRootPane().setDefaultButton(ok);
		
		//listeners
		addWindowListener(new WindowAdapter() {
		public void windowClosing(WindowEvent e) {
			cancel();
			}
		});
	}
	
	public void ok() {
		canceled = false;
		String ip = ipAdress.getText().trim();
		String uName = userName.getText().trim();
		if(ip.length()==0) {
			JOptionPane.showMessageDialog(null, "Unos IP adrese je obavezan.");
		} else if (uName.length()==0) {
			JOptionPane.showMessageDialog(null, "Unos imena igrača je obavezan.");
		} else {
			setVisible(false);
		}
	}
	
	public void cancel() {
		canceled = true;
		setVisible(false);
	}
	
	public boolean isCanceled() {
		return canceled;
	}
	
	public String getIPAdress() {
		return ipAdress.getText().trim();
	}
	
	public String getUserName() {
		return userName.getText().trim();
	}
}