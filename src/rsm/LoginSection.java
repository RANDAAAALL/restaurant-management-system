package rsm;

//Libraries
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import java.awt.Cursor;
import javax.swing.JLabel;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import java.awt.Font;
import javax.swing.JSeparator;
import javax.swing.SwingConstants;
import javax.swing.JTextField;
import javax.swing.JPasswordField;
import javax.swing.UIManager;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JButton;

public class LoginSection extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField emailTextField;
	private JPasswordField passwordTextField;
	JLabel ShowIcon = new JLabel("");
	JLabel HideIcon = new JLabel("");
	boolean isHide = false;
	JButton LoginBtn = new JButton("Login");
	JLabel Login_Title_Label = new JLabel();

	public LoginSection(String getSelectedCatagory) {
		setResizable(false);
		setTitle("Restaurant Management System");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 1001, 689);
		contentPane = new JPanel();
		contentPane.setBackground(Color.WHITE);
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JPanel panel = new JPanel();
		panel.setForeground(new Color(192, 192, 192));
		panel.setBackground(Color.DARK_GRAY);
		panel.setBounds(0, 0, 987, 652);
		contentPane.add(panel);
		panel.setLayout(null);
		
		JLabel LoginLeftPicture = new JLabel("");
		LoginLeftPicture.setBounds(30, 155, 398, 286);
		LoginLeftPicture.setIcon(new ImageIcon(LoginSection.class.getResource("/imagess/Screenshot_2024-03-09_005119-removebg-preview (1).png")));
		panel.add(LoginLeftPicture);
		
		JSeparator Login_Seperator_MIDDLE = new JSeparator();
		Login_Seperator_MIDDLE.setBounds(477, 0, 2, 652);
		Login_Seperator_MIDDLE.setBackground(new Color(192, 192, 192));
		Login_Seperator_MIDDLE.setOrientation(SwingConstants.VERTICAL);
		panel.add(Login_Seperator_MIDDLE);
		
		JLabel LoginPasswordLabel = new JLabel("Password");
		LoginPasswordLabel.setBounds(580, 297, 106, 64);
		LoginPasswordLabel.setForeground(Color.WHITE);
		LoginPasswordLabel.setFont(new Font("SansSerif", Font.PLAIN, 20));
		LoginPasswordLabel.setBackground(Color.WHITE);
		panel.add(LoginPasswordLabel);
		
		JLabel LoginEmailLabel = new JLabel("Email");
		LoginEmailLabel.setBounds(580, 184, 106, 64);
		LoginEmailLabel.setForeground(Color.WHITE);
		LoginEmailLabel.setFont(new Font("SansSerif", Font.PLAIN, 20));
		LoginEmailLabel.setBackground(Color.WHITE);
		panel.add(LoginEmailLabel);
		HideIcon.setBounds(850, 339, 45, 31);
		
		HideIcon.setIcon(new ImageIcon(LoginSection.class.getResource("/imagess/icons8-hide-password-40.png")));
		HideIcon.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		panel.add(HideIcon);
		ShowIcon.setBounds(850, 325, 45, 58);
		
		ShowIcon.setIcon(new ImageIcon(LoginSection.class.getResource("/imagess/icons8-show-password-40.png")));
		ShowIcon.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		panel.add(ShowIcon);
		
		// it will toggle the Hide Button
		HideIcon.addMouseListener(new MouseAdapter() {
			@Override
				 public void mouseClicked(MouseEvent e) {
		                if (e.getSource() == HideIcon && !isHide) {
		                    HideIcon.setVisible(false);
		                    ShowIcon.setVisible(true);
		                    passwordTextField.setEchoChar((char) 0 );
		                    isHide = true;
		                }
		            }
		});
		
		 	
		 // it will toggle the Show Button
		 ShowIcon.addMouseListener(new MouseAdapter() {
	            @Override
	            public void mouseClicked(MouseEvent e) {

	                if (e.getSource() == ShowIcon && isHide) {
	                    HideIcon.setVisible(true);
	                    ShowIcon.setVisible(false);
	                    passwordTextField.setEchoChar('*'); 
	                    isHide = false;
	                }
	            }
	        });
		 
		 
		JSeparator Password_Seperator_2 = new JSeparator();
		Password_Seperator_2.setBounds(580, 375, 318, 2);
		panel.add(Password_Seperator_2);
		
		JSeparator Username_Seperator_1 = new JSeparator();
		Username_Seperator_1.setBounds(580, 263, 318, 2);
		panel.add(Username_Seperator_1);
		
		emailTextField = new JTextField();
		emailTextField.setBounds(585, 237, 307, 18);
		emailTextField.setForeground(new Color(255, 255, 255));
		emailTextField.setFont(new Font("SansSerif", Font.PLAIN, 18));
		emailTextField.setColumns(12);
		emailTextField.setBorder(BorderFactory.createEmptyBorder());
		emailTextField.setBackground(Color.DARK_GRAY);
		emailTextField.setCaretColor(Color.white);
		panel.add(emailTextField);
		
		passwordTextField = new JPasswordField();
		passwordTextField.setBounds(585, 351, 258, 18);
		passwordTextField.setBorder(BorderFactory.createEmptyBorder());
		passwordTextField.setBackground(Color.DARK_GRAY);
		passwordTextField.setForeground(UIManager.getColor("Button.highlight"));
		passwordTextField.setFont(new Font("SansSerif", Font.PLAIN, 15));
		passwordTextField.setCaretColor(Color.white);
		panel.add(passwordTextField);
		LoginBtn.setBounds(580, 410, 318, 31);
		LoginBtn.setBackground(new Color(255,255,255));
		
		LoginBtn.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				if(e.getSource() == LoginBtn) {
					LoginBtn.setBackground(new Color(192,192,192));
				}
			}
		});
		LoginBtn.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseExited(MouseEvent e) {
				if(e.getSource() == LoginBtn) {
					LoginBtn.setBackground(new Color(255,255,255));
				}
			}
		});		
		
		LoginBtn.setBorder(BorderFactory.createEmptyBorder());
		LoginBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		LoginBtn.setFocusable(false);
		LoginBtn.setFont(new Font("SansSerif", Font.BOLD, 16));
		panel.add(LoginBtn);
		
		LoginBtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(e.getSource() == LoginBtn) {
					
					String userEmail = emailTextField.getText();
					String password =  passwordTextField.getText();
					int flag = Database.RetrieveDatas(userEmail, "", password, "");
					Database.getUserInfo(userEmail, password);
					
					if(flag == 0) {
						
							
						if(getSelectedCatagory.equals("Admin")) {
							AdminPanelSection Admin = new AdminPanelSection();
							Admin.setResizable(false);
							Admin.setLocationRelativeTo(null);						
							Admin.DisplayTableDatasFromDatabase();
							Admin.DisplayImageToTableFromDatabase();
							Admin.DisplayItemListsToTableFromDatabase();
							Admin.setVisible(true);
						}
						else {
							CustomerPanelSection Customer = new CustomerPanelSection();
							Customer.setVisible(true);
							Customer.setResizable(false);
							Customer.getRecipesFromDatabase();
							Customer.addActionListenersToAddButtons();
							Customer.setLocationRelativeTo(null);
						}
						
						dispose();
						
					}
					else {
						AllinOneErrorsWindow a = new AllinOneErrorsWindow("","","","");
						a.setLocationRelativeTo(null);
						a.setResizable(false);
						a.setVisible(true);
						System.out.println("Invalid Cridentials!");
					}
				}
			}
		});
		
		JSeparator UnderButton_Seperator = new JSeparator();
		UnderButton_Seperator.setBounds(580, 470, 318, 2);
		UnderButton_Seperator.setForeground(new Color(192, 192, 192));
		UnderButton_Seperator.setBackground(new Color(192, 192, 192));
		panel.add(UnderButton_Seperator);
		
		JLabel LoginCreateAnAccount = new JLabel("Create an account");
		LoginCreateAnAccount.setBounds(590, 482, 116, 13);
		LoginCreateAnAccount.setForeground(new Color(128, 128, 128));
		
		// it will change the Foreground Color if u hovered it by your mouse cursor
		LoginCreateAnAccount.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				if(e.getSource() == LoginCreateAnAccount){
					LoginCreateAnAccount.setForeground(Color.WHITE);
					LoginCreateAnAccount.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
				}
			}
			
			// it will directly go to the desired path which is the CreateAnAccountSection
			@Override
			public void mouseClicked(MouseEvent e) {
				CreateAnAccountSection CreateSection = new CreateAnAccountSection(getSelectedCatagory);
				CreateSection.setLocationRelativeTo(null);
				CreateSection.setResizable(false);
				CreateSection.setVisible(true);
				dispose();
			}
		});
		
		// it will go back to the default color of Foreground if you released your mouse cursor
		LoginCreateAnAccount.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseExited(MouseEvent e) {
				if(e.getSource() == LoginCreateAnAccount){
					LoginCreateAnAccount.setForeground(new Color(128, 128, 128));

				}
			}
		});
		
		LoginCreateAnAccount.setFont(new Font("SansSerif", Font.PLAIN, 13));
		panel.add(LoginCreateAnAccount);
		
		JSeparator UnderCreateAnAccount_Seperator = new JSeparator();
		UnderCreateAnAccount_Seperator.setBounds(591, 501, 103, 2);
		UnderCreateAnAccount_Seperator.setForeground(new Color(192, 192, 192));
		UnderCreateAnAccount_Seperator.setBackground(new Color(192, 192, 192));
		panel.add(UnderCreateAnAccount_Seperator);
		
		JLabel ForgotPasswordLabel = new JLabel("Forgot password?");
		ForgotPasswordLabel.setBounds(786, 478, 110, 21);
		ForgotPasswordLabel.setForeground(Color.GRAY);


		ForgotPasswordLabel.addMouseListener(new MouseAdapter() {
			
			// it will change the Foreground Color if u hovered it by your mouse cursor
			@Override
			public void mouseEntered(MouseEvent e) {
				if(e.getSource() == ForgotPasswordLabel){
					ForgotPasswordLabel.setForeground(Color.WHITE);
					ForgotPasswordLabel.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
				}
			}
			
			// it will go back to the default color of Foreground if you released your mouse cursor
			@Override
			public void mouseExited(MouseEvent e) {
				if(e.getSource() == ForgotPasswordLabel){
					ForgotPasswordLabel.setForeground(Color.GRAY);
				}
			}
			@Override
			public void mouseClicked(MouseEvent e) {
				if(e.getSource() == ForgotPasswordLabel) {
					ForgotPasswordSection forgotPwordSection = new ForgotPasswordSection(getSelectedCatagory);
					forgotPwordSection.setVisible(true);
					forgotPwordSection.setLocationRelativeTo(null);
					forgotPwordSection.setResizable(false);
					dispose();
				}
			}
		});
		
		
		ForgotPasswordLabel.setFont(new Font("SansSerif", Font.PLAIN, 13));
		panel.add(ForgotPasswordLabel);
		
		JSeparator UnderForgotPassword_Seperator = new JSeparator();
		UnderForgotPassword_Seperator.setBounds(786, 501, 105, 2);
		UnderForgotPassword_Seperator.setForeground(new Color(192, 192, 192));
		UnderForgotPassword_Seperator.setBackground(new Color(192, 192, 192));
		panel.add(UnderForgotPassword_Seperator);
		
		JLabel FooterTitle = new JLabel("Lester Andig @ 2024 All Rights Reserved ");
		FooterTitle.setBounds(608, 613, 287, 29);
		FooterTitle.setForeground(new Color(192, 192, 192));
		FooterTitle.setFont(new Font("Leelawadee UI Semilight", Font.PLAIN, 15));
		panel.add(FooterTitle);
		Login_Title_Label.setBounds(594, 78, 297, 58);
	
		Login_Title_Label.setForeground(new Color(255, 255, 255));
		Login_Title_Label.setFont(new Font("SansSerif", Font.PLAIN, 50));
		panel.add(Login_Title_Label);
		
		JLabel LoginSectionGoBack_Button = new JLabel("<");
		LoginSectionGoBack_Button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		
		LoginSectionGoBack_Button.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				if(e.getSource() == LoginSectionGoBack_Button) {
					Category c = new Category();
					c.setLocationRelativeTo(null);
					c.setResizable(false);
					c.setVisible(true);
					dispose();
				}
			}
		});
		LoginSectionGoBack_Button.setForeground(Color.WHITE);
		LoginSectionGoBack_Button.setFont(new Font("SansSerif", Font.PLAIN, 40));
		LoginSectionGoBack_Button.setBounds(30, 598, 30, 43);
		panel.add(LoginSectionGoBack_Button);
		
		if(getSelectedCatagory.equals("Admin")) {
			Login_Title_Label.setText("ADMIN");
			Login_Title_Label.setBounds(655, 74, 164, 48);
		}
		else if(getSelectedCatagory.equals("Customer")) {
			Login_Title_Label.setText("CUSTOMER");
			Login_Title_Label.setBounds(594, 69, 299, 58);
		}
	}
}
