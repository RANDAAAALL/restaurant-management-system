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

public class ForgotPasswordSection extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	JLabel ForgotPassword_ShowIcon_1 = new JLabel("");
	JLabel ForgotPassword_HideIcon_1 = new JLabel("");
	JLabel ForgotPassword_ShowIcon_2 = new JLabel("");
	JLabel ForgotPassword_HideIcon_2 = new JLabel("");
	JLabel ForgotPassword_HideIcon_3 = new JLabel("");
	JLabel ForgotPassword_ShowIcon_3 = new JLabel("");
	JPanel panel = new JPanel();
	static JTextField ForgotPassword_EmailField = new JTextField();
	private JPasswordField ForgotPassword_PwordField = new JPasswordField();
	private JPasswordField ForgotPassword_ConfirmPwordField = new JPasswordField();
	static JPasswordField ForgotPassword_RecoveryCodeField = new JPasswordField();
	boolean isHide_1 = false;
	boolean isHide_2 = false;
	boolean isHide_3 = false;
	public JLabel ForgotPassword_Title_Label = new JLabel("");
	JButton ForgotPassword_SaveChangesBtn = new JButton("Save Changes");
	
	
	public ForgotPasswordSection(String Registration_Title) {
		
		setTitle("Restaurant Management System");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 1001, 698);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		panel.setBounds(0, 0, 987, 661);
		panel.setBackground(Color.DARK_GRAY);
		contentPane.add(panel);
		panel.setLayout(null);
		ForgotPassword_Title_Label.setBounds(250, 49, 530, 79);	
		

		ForgotPassword_Title_Label.setText("FORGOT PASSWORD");
		ForgotPassword_Title_Label.setForeground(Color.WHITE);
		ForgotPassword_Title_Label.setFont(new Font("SansSerif", Font.BOLD, 50));
		panel.add(ForgotPassword_Title_Label);
		
		JLabel ForgotPassword_NewPword_Label = new JLabel("New password*");
		ForgotPassword_NewPword_Label.setBounds(110, 266, 190, 52);
		ForgotPassword_NewPword_Label.setForeground(Color.LIGHT_GRAY);
		ForgotPassword_NewPword_Label.setFont(new Font("SansSerif", Font.BOLD, 25));
		panel.add(ForgotPassword_NewPword_Label);
		
		JLabel ForgotPassword_ConfirmPword_Label = new JLabel("Confirm password*");
		ForgotPassword_ConfirmPword_Label.setBounds(553, 266, 227, 52);
		ForgotPassword_ConfirmPword_Label.setForeground(Color.LIGHT_GRAY);
		ForgotPassword_ConfirmPword_Label.setFont(new Font("SansSerif", Font.BOLD, 25));
		panel.add(ForgotPassword_ConfirmPword_Label);
		
		ForgotPassword_PwordField.setBounds(110, 328, 275, 43);
		ForgotPassword_PwordField.setToolTipText("New password");
		ForgotPassword_PwordField.setFont(new Font("SansSerif", Font.PLAIN, 14));
		ForgotPassword_PwordField.setBorder(BorderFactory.createEmptyBorder(6,6,6,6));
		
		panel.add(ForgotPassword_PwordField);
		ForgotPassword_ConfirmPwordField.setBounds(553, 328, 276, 43);
		ForgotPassword_ConfirmPwordField.setToolTipText("Confirm password");
		ForgotPassword_ConfirmPwordField.setFont(new Font("SansSerif", Font.PLAIN, 14));
		ForgotPassword_ConfirmPwordField.setBorder(BorderFactory.createEmptyBorder(6,6,6,6));
		panel.add(ForgotPassword_ConfirmPwordField);
		
		ForgotPassword_HideIcon_1.setBounds(395, 337, 40, 32);
		ForgotPassword_HideIcon_1.setForeground(Color.WHITE);
		ForgotPassword_HideIcon_1.setBackground(Color.WHITE);
		ForgotPassword_HideIcon_1.setIcon(new ImageIcon(ForgotPasswordSection.class.getResource("/imagess/icons8-hide-password-40.png")));
		ForgotPassword_HideIcon_1.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		panel.add(ForgotPassword_HideIcon_1);
		
		ForgotPassword_ShowIcon_1.setBounds(394, 337, 45, 32);
		ForgotPassword_ShowIcon_1.setForeground(Color.WHITE);
		ForgotPassword_ShowIcon_1.setBackground(Color.WHITE);
		ForgotPassword_ShowIcon_1.setIcon(new ImageIcon(ForgotPasswordSection.class.getResource("/imagess/icons8-show-password-40.png")));
		ForgotPassword_ShowIcon_1.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		panel.add(ForgotPassword_ShowIcon_1);
		
		ForgotPassword_HideIcon_2.setBounds(839, 337, 40, 32);
		ForgotPassword_HideIcon_2.setIcon(new ImageIcon(ForgotPasswordSection.class.getResource("/imagess/icons8-hide-password-40.png")));
		ForgotPassword_HideIcon_2.setForeground(Color.WHITE);
		ForgotPassword_HideIcon_2.setBackground(Color.WHITE);
		ForgotPassword_HideIcon_2.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		panel.add(ForgotPassword_HideIcon_2);
		
		ForgotPassword_ShowIcon_2.setBounds(838, 337, 45, 32);
		ForgotPassword_ShowIcon_2.setIcon(new ImageIcon(ForgotPasswordSection.class.getResource("/imagess/icons8-show-password-40.png")));
		ForgotPassword_ShowIcon_2.setForeground(Color.WHITE);
		ForgotPassword_ShowIcon_2.setBackground(Color.WHITE);
		ForgotPassword_ShowIcon_2.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		panel.add(ForgotPassword_ShowIcon_2);
		
		ForgotPassword_HideIcon_3.setIcon(new ImageIcon(ForgotPasswordSection.class.getResource("/imagess/icons8-hide-password-40.png")));
		ForgotPassword_HideIcon_3.setForeground(Color.WHITE);
		ForgotPassword_HideIcon_3.setBackground(Color.WHITE);
		ForgotPassword_HideIcon_3.setBounds(837, 459, 40, 32);
		ForgotPassword_HideIcon_3.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		panel.add(ForgotPassword_HideIcon_3);
		
		ForgotPassword_ShowIcon_3.setIcon(new ImageIcon(ForgotPasswordSection.class.getResource("/imagess/icons8-show-password-40.png")));
		ForgotPassword_ShowIcon_3.setForeground(Color.WHITE);
		ForgotPassword_ShowIcon_3.setBackground(Color.WHITE);
		ForgotPassword_ShowIcon_3.setBounds(837, 459, 45, 32);
		ForgotPassword_ShowIcon_3.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		panel.add(ForgotPassword_ShowIcon_3);
		
		// it will toggle the Hide Icon of Password field
		ForgotPassword_HideIcon_1.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				if (e.getSource() == ForgotPassword_HideIcon_1 && !isHide_1) {
					ForgotPassword_HideIcon_1.setVisible(false);
					ForgotPassword_ShowIcon_1.setVisible(true);
					ForgotPassword_PwordField.setEchoChar((char) 0 );
					isHide_1 = true;
				}
			}
		});
		
		
		// it will toggle the Show Icon of Password field
		ForgotPassword_ShowIcon_1.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				
				if (e.getSource() == ForgotPassword_ShowIcon_1 && isHide_1) {
					ForgotPassword_HideIcon_1.setVisible(true);
					ForgotPassword_ShowIcon_1.setVisible(false);
					ForgotPassword_PwordField.setEchoChar('*'); 
					isHide_1 = false;
				}
			}
		});
		
		
		// it will toggle the Hide Icon of Confirm Password field
		ForgotPassword_HideIcon_2.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				if (e.getSource() == ForgotPassword_HideIcon_2 && !isHide_2) {
					ForgotPassword_HideIcon_2.setVisible(false);
					ForgotPassword_ShowIcon_2.setVisible(true);
					ForgotPassword_ConfirmPwordField.setEchoChar((char) 0 );
					isHide_2 = true;
				}
			}
		});
		
		
		// it will toggle the Show Icon of Confirm Password field
		ForgotPassword_ShowIcon_2.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				
				if (e.getSource() == ForgotPassword_ShowIcon_2 && isHide_2) {
					ForgotPassword_HideIcon_2.setVisible(true);
					ForgotPassword_ShowIcon_2.setVisible(false);
					ForgotPassword_ConfirmPwordField.setEchoChar('*'); 
					isHide_2 = false;
				}
			}
		});
		
		
		// it will toggle the Hide Icon of Recovery code Field
		ForgotPassword_HideIcon_3.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				if (e.getSource() == ForgotPassword_HideIcon_3 && !isHide_3) {
					ForgotPassword_HideIcon_3.setVisible(false);
					ForgotPassword_ShowIcon_3.setVisible(true);
					ForgotPassword_RecoveryCodeField.setEchoChar((char) 0 );
					isHide_3 = true;
				}
			}
		});
		
		
		// it will toggle the Show Icon of Recovery code Field
		ForgotPassword_ShowIcon_3.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				
				if (e.getSource() == ForgotPassword_ShowIcon_3 && isHide_3) {
					ForgotPassword_HideIcon_3.setVisible(true);
					ForgotPassword_ShowIcon_3.setVisible(false);
					ForgotPassword_RecoveryCodeField.setEchoChar('*'); 
					isHide_3 = false;
				}
			}
		});
		
		
		ForgotPassword_SaveChangesBtn.setBounds(110, 576, 328, 38);
		ForgotPassword_SaveChangesBtn.setBackground(new Color(255,255,255));
		ForgotPassword_SaveChangesBtn.setFont(new Font("SansSerif", Font.BOLD, 25));
		ForgotPassword_SaveChangesBtn.setBorder(BorderFactory.createEmptyBorder());
		ForgotPassword_SaveChangesBtn.setFocusable(false);
		ForgotPassword_SaveChangesBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

		ForgotPassword_SaveChangesBtn.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				if(e.getSource() == ForgotPassword_SaveChangesBtn) {
					ForgotPassword_SaveChangesBtn.setBackground(new Color(192,192,192));
				}
			}
			@Override
			public void mouseExited(MouseEvent e) {
				if(e.getSource() == ForgotPassword_SaveChangesBtn) {
					ForgotPassword_SaveChangesBtn.setBackground(new Color(255,255,255));
				}
			}
		});
		
		panel.add(ForgotPassword_SaveChangesBtn);
		
		JLabel ForgotPassword_Email_Label = new JLabel("Email*");
		ForgotPassword_Email_Label.setBounds(109, 139, 138, 52);
		ForgotPassword_Email_Label.setForeground(Color.LIGHT_GRAY);
		ForgotPassword_Email_Label.setFont(new Font("SansSerif", Font.BOLD, 25));
		panel.add(ForgotPassword_Email_Label);
		ForgotPassword_EmailField.setForeground(new Color(0, 0, 0));
		
		ForgotPassword_EmailField.setBounds(109, 201, 768, 32);
		ForgotPassword_EmailField.setToolTipText("Enter your email");
		ForgotPassword_EmailField.setFont(new Font("SansSerif", Font.PLAIN, 14));
		ForgotPassword_EmailField.setColumns(10);
		ForgotPassword_EmailField.setBorder(BorderFactory.createEmptyBorder(6,6,6,6));
		panel.add(ForgotPassword_EmailField);

		JLabel ForgotPassword_RecoveryCode_Label = new JLabel("Recovery Code*");
		ForgotPassword_RecoveryCode_Label.setBounds(109, 397, 203, 52);
		ForgotPassword_RecoveryCode_Label.setForeground(Color.LIGHT_GRAY);
		ForgotPassword_RecoveryCode_Label.setFont(new Font("SansSerif", Font.BOLD, 25));
		panel.add(ForgotPassword_RecoveryCode_Label);
		
		ForgotPassword_RecoveryCodeField.setBounds(109, 459, 720, 32);
		ForgotPassword_RecoveryCodeField.setToolTipText("Enter your recovery code");
		ForgotPassword_RecoveryCodeField.setFont(new Font("SansSerif", Font.PLAIN, 14));
		ForgotPassword_RecoveryCodeField.setColumns(10);
		ForgotPassword_RecoveryCodeField.setBorder(BorderFactory.createEmptyBorder(6, 6, 6, 6));
		panel.add(ForgotPassword_RecoveryCodeField);
		
		
	// This will handle all the conditions of RetrievingDatas from the database if it's matched or not
	ForgotPassword_SaveChangesBtn.addActionListener(new ActionListener() {
		
			public void actionPerformed(ActionEvent e) {
				
			if(e.getSource() == ForgotPassword_SaveChangesBtn) {
				int flag = Database.RetrieveDatas(ForgotPassword_EmailField.getText(), ForgotPassword_RecoveryCodeField.getText(),
												  ForgotPassword_PwordField.getText(), ForgotPassword_ConfirmPwordField.getText());
				
				if(flag  == 0){
					ForgotPassword_EmailField.setText("");
					ForgotPassword_RecoveryCodeField.setText("");
					ForgotPassword_PwordField.setText("");
					ForgotPassword_ConfirmPwordField.setText("");
				}	

				
					AllinOneErrorsWindow displayError = new AllinOneErrorsWindow  (flag == 0 ? "Sucessfully Updated!" 
																				: (flag == 1) ? "Invalid Password!"
																				: (flag == 2) ? "Invalid Confirm password!"
																				: (flag == 3) ? "Invalid Email!"
																				: (flag == 4) ? "Invalid Recoverycode!"
																				: "Invalid field/s!");
					displayError.setVisible(true);			
					displayError.setResizable(false);
					displayError.setLocationRelativeTo(null);
				}
			}
		});			
		
		
		JButton ForgotPassword_ClearBtn = new JButton("Clear");
		ForgotPassword_ClearBtn.setBounds(557, 576, 320, 38);
		ForgotPassword_ClearBtn.setBackground(Color.WHITE);
	
		// it will clear all the text fields
		ForgotPassword_ClearBtn.addMouseListener(new MouseAdapter() {
				
			@Override
			public void mouseClicked(MouseEvent e) {
				if(e.getSource() == ForgotPassword_ClearBtn) {
					
					ForgotPassword_EmailField.setText("");
					ForgotPassword_PwordField.setText("");
					ForgotPassword_ConfirmPwordField.setText("");
					ForgotPassword_RecoveryCodeField.setText("");
					}	
				}
			
			@Override
			public void mouseEntered(MouseEvent e){
				if(e.getSource() == ForgotPassword_ClearBtn) {
					ForgotPassword_ClearBtn.setBackground(new Color(192,192,192));
					ForgotPassword_ClearBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
				}
			}
			
			@Override
			public void mouseExited(MouseEvent e) {
				if(e.getSource() == ForgotPassword_ClearBtn){
					ForgotPassword_ClearBtn.setBackground(new Color(255,255,255));
				}
			}
		
		});
	
		
		ForgotPassword_ClearBtn.setFont(new Font("SansSerif", Font.BOLD, 25));
		ForgotPassword_ClearBtn.setFocusable(false);
		ForgotPassword_ClearBtn.setBorder(BorderFactory.createEmptyBorder());
		ForgotPassword_ClearBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		panel.add(ForgotPassword_ClearBtn);
		
		JLabel ForgotPassword_goBackBtn = new JLabel("<");
		ForgotPassword_goBackBtn.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				if(e.getSource() == ForgotPassword_goBackBtn) {
					LoginSection loginsection = new LoginSection(Registration_Title);
					loginsection.setLocationRelativeTo(null);
					loginsection.setResizable(false);				
					loginsection.setVisible(true);
					dispose();
				}
			}
		});
		
		
		ForgotPassword_goBackBtn.setFont(new Font("Sans Serif Collection", Font.PLAIN, 40));
		ForgotPassword_goBackBtn.setForeground(new Color(255, 255, 255));
		ForgotPassword_goBackBtn.setBackground(new Color(255, 255, 255));
		ForgotPassword_goBackBtn.setBounds(36, 37, 30, 43);
		ForgotPassword_goBackBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		panel.add(ForgotPassword_goBackBtn);
		
	}
}


