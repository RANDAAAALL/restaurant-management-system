package rsm;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import java.awt.Cursor;
import javax.swing.JLabel;
import java.awt.Font;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JPasswordField;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class CreateAnAccountSection extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	JLabel Registration_ShowIcon_1 = new JLabel("");
	JLabel Registration_HideIcon_1 = new JLabel("");
	JLabel Registration_ShowIcon_2 = new JLabel("");
	JLabel Registration_HideIcon_2 = new JLabel("");
	JLabel Registration_HideIcon_3 = new JLabel("");
	JLabel Registration_ShowIcon_3 = new JLabel("");
	public JLabel Registration_Title_Label = new JLabel("");
	private JTextField Registration_FnameField;
	private JTextField Registration_LnameField;
	private JTextField Registration_EmailField;
	private JPasswordField Registration_PwordField = new JPasswordField();
	private JPasswordField Registration_ConfirmPwordField = new JPasswordField();
	private JPasswordField Registration_RecoveryCodeField = new JPasswordField();
    JButton Reigstration_Btn = new JButton("Create an account");
	boolean isHide_1 = false;
	boolean isHide_2 = false;
	boolean isHide_3 = false;

	
	public CreateAnAccountSection(String Registration_Title) {
		setTitle("Restaurant Management System");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 1001, 727);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JPanel panel = new JPanel();
		panel.setBackground(Color.DARK_GRAY);
		panel.setBounds(0, 0, 987, 690);
		contentPane.add(panel);
		panel.setLayout(null);
		
		
		
		if(Registration_Title.equals("Admin")){
			Registration_Title_Label.setText("ADMIN REGISTRATION");
			Registration_Title_Label.setBounds(218, 28, 562, 79);
		}
		else {
			Registration_Title_Label.setText("CUSTOMER REGISTRATION");
			Registration_Title_Label.setBounds(148, 25, 695, 79);
		}
		Registration_Title_Label.setForeground(Color.WHITE);
		Registration_Title_Label.setFont(new Font("SansSerif", Font.BOLD, 50));
		panel.add(Registration_Title_Label);
		
		JLabel Registration_Fname_Label = new JLabel("First name*");
		Registration_Fname_Label.setForeground(Color.LIGHT_GRAY);
		Registration_Fname_Label.setFont(new Font("SansSerif", Font.BOLD, 25));
		Registration_Fname_Label.setBounds(109, 129, 152, 52);
		panel.add(Registration_Fname_Label);
		
		
		JLabel Registration_Lname_Label = new JLabel("Last name*");
		Registration_Lname_Label.setForeground(Color.LIGHT_GRAY);
		Registration_Lname_Label.setFont(new Font("SansSerif", Font.BOLD, 25));
		Registration_Lname_Label.setBounds(556, 129, 152, 52);
		panel.add(Registration_Lname_Label);
		
		JLabel Registration_Email_Label = new JLabel("Email*");
		Registration_Email_Label.setForeground(Color.LIGHT_GRAY);
		Registration_Email_Label.setFont(new Font("SansSerif", Font.BOLD, 25));
		Registration_Email_Label.setBounds(109, 246, 82, 52);
		panel.add(Registration_Email_Label);
		
		JLabel Registration_Pword_Label = new JLabel("Password*");
		Registration_Pword_Label.setForeground(Color.LIGHT_GRAY);
		Registration_Pword_Label.setFont(new Font("SansSerif", Font.BOLD, 25));
		Registration_Pword_Label.setBounds(109, 356, 152, 52);
		panel.add(Registration_Pword_Label);
		
		JLabel Registration_ConfirmPword_Label = new JLabel("Confirm password*");
		Registration_ConfirmPword_Label.setForeground(Color.LIGHT_GRAY);
		Registration_ConfirmPword_Label.setFont(new Font("SansSerif", Font.BOLD, 25));
		Registration_ConfirmPword_Label.setBounds(556, 356, 227, 52);
		panel.add(Registration_ConfirmPword_Label);
		
		Registration_FnameField = new JTextField();
		Registration_FnameField.setFont(new Font("SansSerif", Font.PLAIN, 14));
		Registration_FnameField.setBounds(109, 191, 329, 32);
		Registration_FnameField.setColumns(10);
		Registration_FnameField.setBorder(BorderFactory.createEmptyBorder(6,6,6,6));
		panel.add(Registration_FnameField);
		
		Registration_LnameField = new JTextField();
		Registration_LnameField.setFont(new Font("SansSerif", Font.PLAIN, 14));
		Registration_LnameField.setColumns(10);
		Registration_LnameField.setBounds(556, 191, 329, 32);
		Registration_LnameField.setBorder(BorderFactory.createEmptyBorder(6,6,6,6));
		panel.add(Registration_LnameField);
		
		Registration_EmailField = new JTextField();
		Registration_EmailField.setFont(new Font("SansSerif", Font.PLAIN, 14));
		Registration_EmailField.setColumns(10);
		Registration_EmailField.setBounds(109, 303, 776, 32);
		Registration_EmailField.setBorder(BorderFactory.createEmptyBorder(6,6,6,6));
		panel.add(Registration_EmailField);
		
		Registration_PwordField = new JPasswordField();
		Registration_PwordField.setFont(new Font("SansSerif", Font.PLAIN, 14));
		Registration_PwordField.setBounds(109, 418, 275, 43);
		Registration_PwordField.setBorder(BorderFactory.createEmptyBorder(6,6,6,6));
		panel.add(Registration_PwordField);
		
		Registration_ConfirmPwordField = new JPasswordField();
		Registration_ConfirmPwordField.setFont(new Font("SansSerif", Font.PLAIN, 14));
		Registration_ConfirmPwordField.setBounds(556, 418, 275, 43);
		Registration_ConfirmPwordField.setBorder(BorderFactory.createEmptyBorder(6,6,6,6));
		panel.add(Registration_ConfirmPwordField);
		
		Registration_HideIcon_1.setForeground(Color.WHITE);
		Registration_HideIcon_1.setBackground(Color.WHITE);
		Registration_HideIcon_1.setIcon(new ImageIcon(CreateAnAccountSection.class.getResource("/imagess/icons8-hide-password-40.png")));
		Registration_HideIcon_1.setBounds(391, 423, 40, 32);
		Registration_HideIcon_1.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		panel.add(Registration_HideIcon_1);
		
		Registration_ShowIcon_1.setForeground(Color.WHITE);
		Registration_ShowIcon_1.setBackground(Color.WHITE);
		Registration_ShowIcon_1.setIcon(new ImageIcon(CreateAnAccountSection.class.getResource("/imagess/icons8-show-password-40.png")));
		Registration_ShowIcon_1.setBounds(391, 423, 45, 32);
		Registration_ShowIcon_1.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		panel.add(Registration_ShowIcon_1);
		
		Registration_HideIcon_2.setIcon(new ImageIcon(CreateAnAccountSection.class.getResource("/imagess/icons8-hide-password-40.png")));
		Registration_HideIcon_2.setForeground(Color.WHITE);
		Registration_HideIcon_2.setBackground(Color.WHITE);
		Registration_HideIcon_2.setBounds(840, 428, 40, 32);
		Registration_HideIcon_2.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		panel.add(Registration_HideIcon_2);
		
		Registration_ShowIcon_2.setIcon(new ImageIcon(CreateAnAccountSection.class.getResource("/imagess/icons8-show-password-40.png")));
		Registration_ShowIcon_2.setForeground(Color.WHITE);
		Registration_ShowIcon_2.setBackground(Color.WHITE);
		Registration_ShowIcon_2.setBounds(840, 428, 45, 32);
		Registration_ShowIcon_2.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		panel.add(Registration_ShowIcon_2);
		
		Registration_HideIcon_3.setIcon(new ImageIcon(CreateAnAccountSection.class.getResource("/imagess/icons8-hide-password-40.png")));
		Registration_HideIcon_3.setForeground(Color.WHITE);
		Registration_HideIcon_3.setBackground(Color.WHITE);
		Registration_HideIcon_3.setBounds(840, 536, 40, 32);
		Registration_HideIcon_3.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		panel.add(Registration_HideIcon_3);
		
		Registration_ShowIcon_3.setIcon(new ImageIcon(CreateAnAccountSection.class.getResource("/imagess/icons8-show-password-40.png")));
		Registration_ShowIcon_3.setForeground(Color.WHITE);
		Registration_ShowIcon_3.setBackground(Color.WHITE);
		Registration_ShowIcon_3.setBounds(840, 536, 45, 32);
		Registration_ShowIcon_3.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		panel.add(Registration_ShowIcon_3);
		
		// it will toggle the Hide Icon of Password field
		Registration_HideIcon_1.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				if (e.getSource() == Registration_HideIcon_1 && !isHide_1) {
					Registration_HideIcon_1.setVisible(false);
					Registration_ShowIcon_1.setVisible(true);
					Registration_PwordField.setEchoChar((char) 0 );
					isHide_1 = true;
				}
			}
		});
		
		
		// it will toggle the Show Icon of Password field
		Registration_ShowIcon_1.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				
				if (e.getSource() == Registration_ShowIcon_1 && isHide_1) {
					Registration_HideIcon_1.setVisible(true);
					Registration_ShowIcon_1.setVisible(false);
					Registration_PwordField.setEchoChar('*'); 
					isHide_1 = false;
				}
			}
		});
		
		
		// it will toggle the Hide Icon of Confirm Password field
		Registration_HideIcon_2.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				if (e.getSource() == Registration_HideIcon_2 && !isHide_2) {
					Registration_HideIcon_2.setVisible(false);
					Registration_ShowIcon_2.setVisible(true);
					Registration_ConfirmPwordField.setEchoChar((char) 0 );
					isHide_2 = true;
				}
			}
		});
		
		
		// it will toggle the Show Icon of Confirm Password field
		Registration_ShowIcon_2.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				
				if (e.getSource() == Registration_ShowIcon_2 && isHide_2) {
					Registration_HideIcon_2.setVisible(true);
					Registration_ShowIcon_2.setVisible(false);
					Registration_ConfirmPwordField.setEchoChar('*'); 
					isHide_2 = false;
				}
			}
		});
		
		
		// it will toggle the Hide Icon of Recovery code field
		Registration_HideIcon_3.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				if (e.getSource() == Registration_HideIcon_3 && !isHide_3) {
					Registration_HideIcon_3.setVisible(false);
					Registration_ShowIcon_3.setVisible(true);
					Registration_RecoveryCodeField.setEchoChar((char) 0 );
					isHide_3 = true;
				}
			}
		});
		
		
		// it will toggle the Show Icon of Recovery code field
		Registration_ShowIcon_3.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				
				if (e.getSource() == Registration_ShowIcon_3 && isHide_3) {
					Registration_HideIcon_3.setVisible(true);
					Registration_ShowIcon_3.setVisible(false);
					Registration_RecoveryCodeField.setEchoChar('*'); 
					isHide_3 = false;
				}
			}
		});
		
		
		
		Reigstration_Btn.addActionListener(new ActionListener() {	
			public void actionPerformed(ActionEvent e) {
				
				// handling logics for creating an account
				boolean isValidFname = TextfieldHandler.isValidFname(Registration_FnameField.getText());
				System.out.println("isvalidFname: " + isValidFname);
				boolean isValidLname = TextfieldHandler.isValidLname(Registration_LnameField.getText());
				System.out.println("isValidLname: " + isValidLname);
				boolean isValidEmail = TextfieldHandler.isValidEmail(Registration_EmailField.getText());
				System.out.println("isValidEmail: " + isValidEmail);
				boolean isValidPassword = TextfieldHandler.isValidPassword(Registration_PwordField.getText());
				System.out.println("isValidPassword: " + isValidPassword);
				boolean isValidRecoveryCode = TextfieldHandler.isValidRecoveryCode(Registration_RecoveryCodeField.getText());
				System.out.println("isValidRecoveryCode: " + isValidRecoveryCode);
				boolean isPwordAndConfirmPwordMatch = TextfieldHandler.isPwordAndConfirmPwordMatch(Registration_PwordField.getText(),Registration_ConfirmPwordField.getText());
				System.out.println("isPwordAndConfirmPwordMatch: " + isPwordAndConfirmPwordMatch);
				
				String getFnameString = isValidFname ? Registration_FnameField.getText() : null;
				String getLnameString = isValidLname ? Registration_LnameField.getText() : null;
				String getEmailString = isValidEmail ? Registration_EmailField.getText() : null;
				String getPasswordString = isValidPassword ? Registration_PwordField.getText() : null;
				String getRecoverycodeString = isValidRecoveryCode ? Registration_RecoveryCodeField.getText() : null;
				
				
				// All the text field String getters and booleans are being passed as an argument in CreateAnAccountErrorWindow class
				AllinOneErrorsWindow windowError = new AllinOneErrorsWindow(
						isValidFname,
						isValidLname,
						isValidEmail,
						isValidPassword,
						isValidRecoveryCode,
						isPwordAndConfirmPwordMatch	
						);
				
				
				
			 if(e.getSource() == Reigstration_Btn) {

				 		// if it's valid then it will save the user's credentials to the database and clear all the text fields
				 		if(isValidFname && isValidLname && isValidEmail && isValidPassword && isPwordAndConfirmPwordMatch && isValidRecoveryCode) {
				 			Registration_FnameField.setText("");
				 			Registration_LnameField.setText("");
				 			Registration_EmailField.setText("");
				 			Registration_PwordField.setText("");
				 			Registration_ConfirmPwordField.setText("");
				 			Registration_RecoveryCodeField.setText("");
				 			Database.setDatabase(getFnameString, getLnameString, getEmailString, getPasswordString, getRecoverycodeString);
				 		}
				 		
				 		// if it's invalid then it will not clear the text fields
				 		else if(!isValidFname || !isValidLname || !isValidEmail || !isValidPassword || !isPwordAndConfirmPwordMatch || !isValidRecoveryCode){
				 			Registration_FnameField.setText(Registration_FnameField.getText());
				 			Registration_LnameField.setText(Registration_LnameField.getText());
				 			Registration_EmailField.setText(Registration_EmailField.getText());
				 			Registration_PwordField.setText(Registration_PwordField.getText());
				 			Registration_ConfirmPwordField.setText(Registration_ConfirmPwordField.getText());
				 			Registration_RecoveryCodeField.setText(Registration_RecoveryCodeField.getText());
				 		}
				 		
				 		windowError.setVisible(true);
				 		windowError.setResizable(false);
				 		windowError.setLocationRelativeTo(null);				 			

			 	}
		 	}
		});
		
		
		Reigstration_Btn.setBackground(new Color(255,255,255));
		Reigstration_Btn.setFont(new Font("SansSerif", Font.BOLD, 25));
		Reigstration_Btn.setBounds(109, 623, 775, 38);
		Reigstration_Btn.setBorder(BorderFactory.createEmptyBorder());
		Reigstration_Btn.setFocusable(false);
		Reigstration_Btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		
		Reigstration_Btn.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e){
				if(e.getSource() == Reigstration_Btn) {
					Reigstration_Btn.setBackground(new Color(192,192,192));
				}
			}
			
			@Override
			public void mouseExited(MouseEvent e) {
				if(e.getSource() == Reigstration_Btn){
					Reigstration_Btn.setBackground(new Color(255,255,255));
				}
			}
		});

		panel.add(Reigstration_Btn);
		
		JLabel Registration_RecoveryCode_Label = new JLabel("Recovery code*");
		Registration_RecoveryCode_Label.setForeground(Color.LIGHT_GRAY);
		Registration_RecoveryCode_Label.setFont(new Font("SansSerif", Font.BOLD, 25));
		Registration_RecoveryCode_Label.setBounds(109, 480, 194, 52);
		panel.add(Registration_RecoveryCode_Label);
		
		Registration_RecoveryCodeField.setFont(new Font("SansSerif", Font.PLAIN, 14));
		Registration_RecoveryCodeField.setColumns(10);
		Registration_RecoveryCodeField.setBorder(BorderFactory.createEmptyBorder(6,6,6,6));
		Registration_RecoveryCodeField.setBounds(109, 536, 722, 32);
		panel.add(Registration_RecoveryCodeField);
		
		JLabel CreateAnAccount_goBackBtn = new JLabel("<");
		CreateAnAccount_goBackBtn.setForeground(new Color(255, 255, 255));
		CreateAnAccount_goBackBtn.setFont(new Font("SansSerif", Font.PLAIN, 40));
		CreateAnAccount_goBackBtn.setBounds(36, 37, 30, 43);
		CreateAnAccount_goBackBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		panel.add(CreateAnAccount_goBackBtn);
	
		CreateAnAccount_goBackBtn.addMouseListener(new MouseAdapter(){
			
			public void mouseClicked(MouseEvent e) {
				if(e.getSource() == CreateAnAccount_goBackBtn) {
					LoginSection loginSection = new LoginSection(Registration_Title);
					loginSection.setVisible(true);
					loginSection.setResizable(false);
					loginSection.setLocationRelativeTo(null);
					dispose();					
				}
			}
			
		});
	}
}


