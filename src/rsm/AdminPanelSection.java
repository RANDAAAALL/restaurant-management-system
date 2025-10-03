package rsm;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFileChooser;

import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.File;
import java.io.FileInputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.Map;
import java.awt.event.ActionEvent;
import javax.swing.JTabbedPane;
import java.awt.Color;
import java.awt.Cursor;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.JTextField;
import javax.swing.JTable;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import javax.swing.JScrollPane;
import com.toedter.calendar.JDateChooser;
import javax.swing.ImageIcon;

public class AdminPanelSection extends JFrame {
	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	JTabbedPane tabbedPane = new JTabbedPane(JTabbedPane.TOP);
	private static JTextField AdminPanel_Employee_FirstNameTextField;
	private static JTextField AdminPanel_Employee_MiddleNameTextField;
	private static JTextField AdminPanel_Employee_LastNameTextField;
	private static JTextField AdminPanel_Employee_PositionTextField;
	private JTable table = new JTable();
	DefaultTableModel t;
	DefaultTableModel r;
	DefaultTableModel s;
	DefaultTableModel m;
	JTableHeader theader = table.getTableHeader();
	JDateChooser dateChooser = new JDateChooser();
	SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
	JButton AdminPanel_Employee_UpdateBtn = new JButton("Update");
	int selected;
	int id = 0;
	JButton ImageBtn_1 = new JButton("");
	JFileChooser fileChooser = new JFileChooser();
	JButton AdminPanel_MenuDeploy_Button = new JButton("Deploy");
    private JTable AdminPanel_Sales_ROT_Table = new JTable();
    JTableHeader theader_2 = AdminPanel_Sales_ROT_Table.getTableHeader();
	 private JTextField AdminPanel_Menu_Price_TextField;
	 private JTextField AdminPanel_Menu_RecipeName_TextField;
	 private JTable AdminPanel_Menu_RecipeTable = new JTable();
	 JTableHeader theader_3 = AdminPanel_Menu_RecipeTable.getTableHeader();
	 String IconName;
	 byte[] IconData;
	 int RecipePricetoInt;
	 JTableHeader theader_4 = AdminPanel_Sales_ROT_Table.getTableHeader();
	 private JTable AdminPanel_Sales_MBR_Table = new JTable();
	 JTableHeader theader_5 = AdminPanel_Sales_MBR_Table.getTableHeader();
	JLabel AdminPanel_PHP_Label = new JLabel("PHP");
	private static JTextField AdminPanelSection_Account_FirstName_TextField = new JTextField();
	private static JTextField AdminPanelSection_Account_LastName_TextField = new JTextField();
	private static JTextField AdminPanelSection_Account_Email_TextField = new JTextField();
	private static JTextField AdminPanelSection_Account_Password_TextField = new JTextField();
	private static JTextField AdminPanelSection_Account_Recoverycode_TextField = new JTextField();
	JButton AdminPanelSection_Account_SaveChanges_Button = new JButton("Save Changes");
	static String fname;
	static String lname;
	static String email;
	static String password;
	static String recoverycode;
	
	public AdminPanelSection() {
		setTitle("Restaurant Management System");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 987, 652);
		contentPane = new JPanel();
		contentPane.setBackground(Color.DARK_GRAY);
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		// EmployeeButton that will directly go to EmployeeTab
		JButton AdminPanel_EmployeeBtn = new JButton("Employee");
		AdminPanel_EmployeeBtn.setBounds(58, 183, 136, 35);
		AdminPanel_EmployeeBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		AdminPanel_EmployeeBtn.setBackground(new Color(255,255,255));
		AdminPanel_EmployeeBtn.setBorder(BorderFactory.createEmptyBorder());
		AdminPanel_EmployeeBtn.setFocusable(false);
		
		AdminPanel_EmployeeBtn.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				if(e.getSource() == AdminPanel_EmployeeBtn) {
					AdminPanel_EmployeeBtn.setBackground(new Color(192,192,192));
				}
			}
		});
		AdminPanel_EmployeeBtn.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseExited(MouseEvent e) {
				if(e.getSource() == AdminPanel_EmployeeBtn) {
					AdminPanel_EmployeeBtn.setBackground(new Color(255,255,255));
				}
			}
		});
		AdminPanel_EmployeeBtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				tabbedPane.setSelectedIndex(0);
			}
		});
		contentPane.add(AdminPanel_EmployeeBtn);
		
		// MenuButton that will directly go to MenuTab
		JButton AdminPanel_MenuBtn = new JButton("Menu");
		AdminPanel_MenuBtn.setBounds(58, 243, 136, 35);
		AdminPanel_MenuBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		AdminPanel_MenuBtn.setBackground(new Color(255,255,255));
		AdminPanel_MenuBtn.setBorder(BorderFactory.createEmptyBorder());
		AdminPanel_MenuBtn.setFocusable(false);
		
		AdminPanel_MenuBtn.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				if(e.getSource() == AdminPanel_MenuBtn) {
					AdminPanel_MenuBtn.setBackground(new Color(192,192,192));
				}
			}
		});
		AdminPanel_MenuBtn.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseExited(MouseEvent e) {
				if(e.getSource() == AdminPanel_MenuBtn) {
					AdminPanel_MenuBtn.setBackground(new Color(255,255,255));
				}
			}
		});
		
		AdminPanel_MenuBtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				tabbedPane.setSelectedIndex(1);
			}
		});
		contentPane.add(AdminPanel_MenuBtn);
		
		// SalesButton that will directly go to SalesTab
		JButton AdminPanel_SalesBtn = new JButton("Sales");
		AdminPanel_SalesBtn.setBounds(58, 298, 136, 35);
		AdminPanel_SalesBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		AdminPanel_SalesBtn.setBackground(new Color(255,255,255));
		AdminPanel_SalesBtn.setBorder(BorderFactory.createEmptyBorder());
		AdminPanel_SalesBtn.setFocusable(false);
		
		AdminPanel_SalesBtn.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				if(e.getSource() == AdminPanel_SalesBtn) {
					AdminPanel_SalesBtn.setBackground(new Color(192,192,192));
				}
			}
		});
		AdminPanel_SalesBtn.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseExited(MouseEvent e) {
				if(e.getSource() == AdminPanel_SalesBtn) {
					AdminPanel_SalesBtn.setBackground(new Color(255,255,255));
				}
			}
		});
		AdminPanel_SalesBtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				tabbedPane.setSelectedIndex(2);
			}
		});
		contentPane.add(AdminPanel_SalesBtn);
		
		// AccountButton that will directly go to AccountTab
		JButton AdminPanel_AccountBtn = new JButton("Account");
		AdminPanel_AccountBtn.setBounds(58, 357, 136, 35);		
		AdminPanel_AccountBtn.setBackground(new Color(255,255,255)); 
		AdminPanel_AccountBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		AdminPanel_AccountBtn.setBorder(BorderFactory.createEmptyBorder());
		AdminPanel_AccountBtn.setFocusable(false);
		
		AdminPanel_AccountBtn.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				if(e.getSource() == AdminPanel_AccountBtn) {
					AdminPanel_AccountBtn.setBackground(new Color(192,192,192));
				}
			}
		});
		AdminPanel_AccountBtn.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseExited(MouseEvent e) {
				if(e.getSource() == AdminPanel_AccountBtn) {
					AdminPanel_AccountBtn.setBackground(new Color(255,255,255));
				}
			}
		});
		AdminPanel_AccountBtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				tabbedPane.setSelectedIndex(3);
			}
		});
		contentPane.add(AdminPanel_AccountBtn);
		
		tabbedPane.setBounds(260, -36, 713, 651);
		contentPane.add(tabbedPane);
		
		JPanel AdminPanel_EmployeePanel = new JPanel();
		tabbedPane.addTab("New tab", null, AdminPanel_EmployeePanel, null);
		AdminPanel_EmployeePanel.setLayout(null);
		
		JLabel AdminPanel_EmployeeTab = new JLabel("Employee Lists");
		AdminPanel_EmployeeTab.setFont(new Font("SansSerif", Font.BOLD, 30));
		AdminPanel_EmployeeTab.setBounds(236, 23, 224, 51);
		AdminPanel_EmployeePanel.add(AdminPanel_EmployeeTab);
		
		JLabel AdminPanel_Employee_FirsNameLabel = new JLabel("First Name");
		AdminPanel_Employee_FirsNameLabel.setFont(new Font("SansSerif", Font.BOLD, 20));
		AdminPanel_Employee_FirsNameLabel.setBounds(44, 127, 107, 26);
		AdminPanel_EmployeePanel.add(AdminPanel_Employee_FirsNameLabel);
		
		JLabel AdminPanel_Employee_LastNameLabel = new JLabel("Last Name");
		AdminPanel_Employee_LastNameLabel.setFont(new Font("SansSerif", Font.BOLD, 20));
		AdminPanel_Employee_LastNameLabel.setBounds(44, 174, 107, 26);
		AdminPanel_EmployeePanel.add(AdminPanel_Employee_LastNameLabel);
		
		JLabel AdminPanel_Employee_MiddleNameLabel = new JLabel("Middle Name");
		AdminPanel_Employee_MiddleNameLabel.setFont(new Font("SansSerif", Font.BOLD, 20));
		AdminPanel_Employee_MiddleNameLabel.setBounds(375, 126, 122, 26);
		AdminPanel_EmployeePanel.add(AdminPanel_Employee_MiddleNameLabel);
		
		JLabel AdminPanel_Employee_PositionLabel = new JLabel("Position");
		AdminPanel_Employee_PositionLabel.setFont(new Font("SansSerif", Font.BOLD, 20));
		AdminPanel_Employee_PositionLabel.setBounds(375, 173, 78, 26);
		AdminPanel_EmployeePanel.add(AdminPanel_Employee_PositionLabel);
		
		JLabel AdminPanel_Employee_DateHiredLabel = new JLabel("Date");
		AdminPanel_Employee_DateHiredLabel.setFont(new Font("SansSerif", Font.BOLD, 20));
		AdminPanel_Employee_DateHiredLabel.setBounds(44, 218, 67, 26);
		AdminPanel_EmployeePanel.add(AdminPanel_Employee_DateHiredLabel);
		
		AdminPanel_Employee_FirstNameTextField = new JTextField();
		AdminPanel_Employee_FirstNameTextField.setBounds(168, 127, 140, 27);
		AdminPanel_EmployeePanel.add(AdminPanel_Employee_FirstNameTextField);
		AdminPanel_Employee_FirstNameTextField.setColumns(10);
		
		AdminPanel_Employee_MiddleNameTextField = new JTextField();
		AdminPanel_Employee_MiddleNameTextField.setColumns(10);
		AdminPanel_Employee_MiddleNameTextField.setBounds(521, 126, 140, 27);
		AdminPanel_EmployeePanel.add(AdminPanel_Employee_MiddleNameTextField);
		
		AdminPanel_Employee_LastNameTextField = new JTextField();
		AdminPanel_Employee_LastNameTextField.setColumns(10);
		AdminPanel_Employee_LastNameTextField.setBounds(168, 173, 140, 27);
		AdminPanel_EmployeePanel.add(AdminPanel_Employee_LastNameTextField);
		
		AdminPanel_Employee_PositionTextField = new JTextField();
		AdminPanel_Employee_PositionTextField.setColumns(10);
		AdminPanel_Employee_PositionTextField.setBounds(521, 173, 140, 27);
		AdminPanel_EmployeePanel.add(AdminPanel_Employee_PositionTextField);
		
		JScrollPane scrollPane = new JScrollPane();
		table.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				if(e.getSource() == table) {
					int row = table.getSelectedRow();
					if(row >= 0) {
						String FirstName = table.getModel().getValueAt(row, 0).toString();
						String MiddleName = table.getModel().getValueAt(row, 1).toString();
						String LastName = table.getModel().getValueAt(row, 2).toString();
						String Position = table.getModel().getValueAt(row, 3).toString();
						String DateHired = table.getModel().getValueAt(row, 4).toString();
						AdminPanel_Employee_FirstNameTextField.setText(FirstName);
						AdminPanel_Employee_MiddleNameTextField.setText(MiddleName);
						AdminPanel_Employee_LastNameTextField.setText(LastName);
						AdminPanel_Employee_PositionTextField.setText(Position);
						try {
							dateChooser.setDate(dateFormat.parse(DateHired));
						} catch (ParseException e1) {
							e1.printStackTrace();
						}
					}
				}
				
			}
		});
		
		scrollPane.setBounds(21, 333, 677, 269);
		AdminPanel_EmployeePanel.add(scrollPane);
		
		dateChooser.setBounds(168, 218, 493, 26);
		table.setFont(new Font("SansSerif", Font.PLAIN, 17));
		table.setModel(new DefaultTableModel(
			new Object[][]{},
			new String[] {
				"First Name", "Middle Name", "Last Name", "Position", "Date Hired"
			}
		));
		scrollPane.setViewportView(table);
		
		JButton AdminPanel_Employee_AddBtn = new JButton("Add");
		AdminPanel_Employee_AddBtn.setFont(new Font("SansSerif", Font.BOLD, 15));
		AdminPanel_Employee_AddBtn.setFocusable(false);
		AdminPanel_Employee_AddBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		AdminPanel_Employee_AddBtn.setBorder(BorderFactory.createEmptyBorder());
		AdminPanel_Employee_AddBtn.setBackground(new Color(255,255,255));
		AdminPanel_Employee_AddBtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				boolean isFnameValid = TextfieldHandler.isValidFname(AdminPanel_Employee_FirstNameTextField.getText());
				boolean isMnameValid = !AdminPanel_Employee_MiddleNameTextField.getText().isEmpty();
				boolean isLnameValid = TextfieldHandler.isValidLname(AdminPanel_Employee_LastNameTextField.getText());
				boolean isValidPosition = AdminPanel_Employee_PositionTextField.getText().length() >= 2;
				boolean isValidDate = dateChooser.getDate() != null;
				
				if(e.getSource() == AdminPanel_Employee_AddBtn) {
					
					try {
						if(isFnameValid && isMnameValid && isLnameValid && isValidPosition && isValidDate) {
							
							String date = dateFormat.format(dateChooser.getDate());
							
							Database.setEmployeeDatabase(AdminPanel_Employee_FirstNameTextField.getText(), AdminPanel_Employee_MiddleNameTextField.getText(),
									AdminPanel_Employee_LastNameTextField.getText(), AdminPanel_Employee_PositionTextField.getText(), date);
							AdminPanel_Employee_FirstNameTextField.setText("");
							AdminPanel_Employee_MiddleNameTextField.setText("");
							AdminPanel_Employee_LastNameTextField.setText("");
							AdminPanel_Employee_PositionTextField.setText("");
							dateChooser.setDate(null);
							DisplayTableDatasFromDatabase();						
						}else {
							AllinOneErrorsWindow a = new AllinOneErrorsWindow("Invalid fields!", "a","b","c","d","e","f");
							a.setVisible(true);
							a.setLocationRelativeTo(null);
							a.setResizable(false);
							throw new Exception("Invalid fields!");
						}
					}catch(Exception err) {
						err.printStackTrace();
					}
				}
			}
		});
		
		AdminPanel_Employee_AddBtn.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				if(e.getSource() == AdminPanel_Employee_AddBtn) {
					AdminPanel_Employee_AddBtn.setBackground(new Color(192,192,192));
				}
			}
		});
		AdminPanel_Employee_AddBtn.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseExited(MouseEvent e) {
				if(e.getSource() == AdminPanel_Employee_AddBtn) {
					AdminPanel_Employee_AddBtn.setBackground(new Color(255,255,255));
				}
			}
		});
		AdminPanel_Employee_AddBtn.setBounds(44, 269, 181, 29);
		AdminPanel_EmployeePanel.add(AdminPanel_Employee_AddBtn);
		AdminPanel_EmployeePanel.add(dateChooser);
		
		
		AdminPanel_Employee_UpdateBtn.setFont(new Font("SansSerif", Font.BOLD, 15));
		AdminPanel_Employee_UpdateBtn.setBounds(262, 269, 181, 29);
		AdminPanel_Employee_UpdateBtn.setFocusable(false);
		AdminPanel_Employee_UpdateBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		AdminPanel_Employee_UpdateBtn.setBorder(BorderFactory.createEmptyBorder());
		AdminPanel_Employee_UpdateBtn.setBackground(new Color(255,255,255));
		
				AdminPanel_Employee_UpdateBtn.addMouseListener(new MouseAdapter() {
					@Override
					public void mouseEntered(MouseEvent e) {
						if(e.getSource() == AdminPanel_Employee_UpdateBtn) {
							AdminPanel_Employee_UpdateBtn.setBackground(new Color(192,192,192));
						}
					}
					@Override
					public void mouseExited(MouseEvent e) {
						if(e.getSource() == AdminPanel_Employee_UpdateBtn) {
							AdminPanel_Employee_UpdateBtn.setBackground(new Color(255,255,255));
						}
					}
				});
				AdminPanel_Employee_UpdateBtn.addActionListener(new ActionListener() {
					@Override
					public void actionPerformed(ActionEvent e) {
						if(e.getSource() == AdminPanel_Employee_UpdateBtn) {
							try {
								int row = table.getSelectedRow();
								if(row >= 0) {
									Database.UpdateEmployeeDatabase(AdminPanel_Employee_FirstNameTextField.getText(), AdminPanel_Employee_MiddleNameTextField.getText(),
											AdminPanel_Employee_LastNameTextField.getText(), AdminPanel_Employee_PositionTextField.getText(),
											dateFormat.format(dateChooser.getDate()),row);
									AdminPanel_Employee_FirstNameTextField.setText("");
									AdminPanel_Employee_MiddleNameTextField.setText("");
									AdminPanel_Employee_LastNameTextField.setText("");
									AdminPanel_Employee_PositionTextField.setText("");
									dateChooser.setDate(null);
									DisplayTableDatasFromDatabase();
								}
								else {
									AllinOneErrorsWindow a = new AllinOneErrorsWindow("Please select a row to update!", "a","b","c","d","e","f");
									a.setVisible(true);
									a.setLocationRelativeTo(null);
									a.setResizable(false);
									throw new Exception("Please select a row to update!");
								}		
							}catch(Exception err) {
								err.printStackTrace();
							}
						}
					}
				});
				
				
				AdminPanel_EmployeePanel.add(AdminPanel_Employee_UpdateBtn);
				
				JButton AdminPanel_Employee_DeleteBtn = new JButton("Delete");
				AdminPanel_Employee_DeleteBtn.setFont(new Font("SansSerif", Font.BOLD, 15));
				AdminPanel_Employee_DeleteBtn.setBounds(480, 269, 181, 29);
				AdminPanel_Employee_DeleteBtn.setFocusable(false);
				AdminPanel_Employee_DeleteBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
				AdminPanel_Employee_DeleteBtn.setBorder(BorderFactory.createEmptyBorder());
				AdminPanel_Employee_DeleteBtn.setBackground(new Color(255,255,255));
				
				AdminPanel_Employee_DeleteBtn.addActionListener(new ActionListener() {
				    @Override
				    public void actionPerformed(ActionEvent e) {
				        if (e.getSource() == AdminPanel_Employee_DeleteBtn) {
				        	try {
				            int row = table.getSelectedRow();
				            if (row >= 0) { 
				                   String FirstName = t.getValueAt(row, 0).toString();
				                   String MiddleName = t.getValueAt(row, 1).toString();
				                   String LastName = t.getValueAt(row, 2).toString();
				                   String Position = t.getValueAt(row, 3).toString();
				                   String DateHired = t.getValueAt(row, 4).toString();

				                   Database.DeleteEmployeeData(FirstName,MiddleName,LastName,Position,DateHired,row);
				                    t.removeRow(row);
				                	AdminPanel_Employee_FirstNameTextField.setText("");
									AdminPanel_Employee_MiddleNameTextField.setText("");
									AdminPanel_Employee_LastNameTextField.setText("");
									AdminPanel_Employee_PositionTextField.setText("");
									dateChooser.setDate(null);
									DisplayTableDatasFromDatabase();
				            	} else {
				            		AllinOneErrorsWindow a = new AllinOneErrorsWindow("Please select a row to update!", "a","b","c","d","e","f");
									a.setVisible(true);
									a.setLocationRelativeTo(null);
									a.setResizable(false);
									throw new Exception("Please select a row to delete!");
				            	}
			                }catch(Exception err) {
			                	err.printStackTrace();
			                }
				        }
			    	}
			    });
				 
				AdminPanel_Employee_DeleteBtn.addMouseListener(new MouseAdapter() {
					@Override
					public void mouseEntered(MouseEvent e) {
						if(e.getSource() == AdminPanel_Employee_DeleteBtn) {
							AdminPanel_Employee_DeleteBtn.setBackground(new Color(192,192,192));
						}
					}
				});
				AdminPanel_Employee_DeleteBtn.addMouseListener(new MouseAdapter() {
					@Override
					public void mouseExited(MouseEvent e) {
						if(e.getSource() == AdminPanel_Employee_DeleteBtn) {
							AdminPanel_Employee_DeleteBtn.setBackground(new Color(255,255,255));
						}
					}
				});
				AdminPanel_EmployeePanel.add(AdminPanel_Employee_DeleteBtn);
				table.repaint();
		
		
		JPanel AdminPanel_MenuPanel = new JPanel();
		tabbedPane.addTab("New tab", null, AdminPanel_MenuPanel, null);
		AdminPanel_MenuPanel.setLayout(null);
		
		JLabel AdminPanel_MenuTab = new JLabel("Menu's Deployment");
		AdminPanel_MenuTab.setFont(new Font("SansSerif", Font.BOLD, 25));
		AdminPanel_MenuTab.setBounds(249, 11, 243, 74);
		AdminPanel_MenuPanel.add(AdminPanel_MenuTab);
		
		ImageBtn_1.setBounds(365, 115, 292, 225);
		ImageBtn_1.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		ImageBtn_1.setFocusable(false);
		ImageBtn_1.setIcon(new ImageIcon(AdminPanelSection.class.getResource("/imagess/small_plus.png")));
		AdminPanel_MenuPanel.add(ImageBtn_1);
		
			ImageBtn_1.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					if(e.getSource() == ImageBtn_1) {
						int result = fileChooser.showOpenDialog(null);
				        if (result == JFileChooser.APPROVE_OPTION) {
				            File selectedFile = fileChooser.getSelectedFile();
				            String imageName = selectedFile.getName();
				            IconName = imageName;
				            try {
				                FileInputStream fis = new FileInputStream(selectedFile);
				                byte[] imageData = new byte[(int) selectedFile.length()];
				                IconData = imageData;
				                fis.read(imageData);
				                fis.close();
	
				                ImageIcon icon = new ImageIcon(imageData);
				                ImageBtn_1.setIcon(icon);
			                	
			            } catch (Exception ex) {
			                ex.printStackTrace();
			            }
			        }
				selected++;
			}
		else {
			selected--;
		}
	}
});
		
	     // check if the imageName and iamgeData and RecipeName && Price lists are not null
    	AdminPanel_MenuDeploy_Button.addActionListener(new ActionListener() {
    		public void actionPerformed(ActionEvent e) {
    			if(e.getSource() == AdminPanel_MenuDeploy_Button) {
    			try {	
				 if (IconName != null && IconData != null &&
             		!AdminPanel_Menu_RecipeName_TextField.getText().isEmpty() && 
             		!AdminPanel_Menu_Price_TextField.getText().isEmpty()){
					 
	                	RecipePricetoInt =  Integer.parseInt(AdminPanel_Menu_Price_TextField.getText());

	                	if(RecipePricetoInt <= 0) {
	                		AllinOneErrorsWindow a = new AllinOneErrorsWindow("Price must above 0!", "a","b","c","d","e", "f");
	                		a.setVisible(true);
	                		a.setLocationRelativeTo(null);
	                		a.setResizable(false);
	                		throw new IllegalArgumentException("Price must above 0!");
	                	}
	                	
	                	
	                	System.out.println(AdminPanel_Menu_RecipeName_TextField.getText());
	                	System.out.println(RecipePricetoInt);
	                	System.out.println(IconName);
	                	System.out.println(IconData);
	                	  
	                	Database.setImages(AdminPanel_Menu_RecipeName_TextField.getText(), RecipePricetoInt, IconName, IconData);
	                	
	               		AllinOneErrorsWindow a = new AllinOneErrorsWindow(IconName,IconData,AdminPanel_Menu_RecipeName_TextField.getText(),
																		  RecipePricetoInt,selected);
																		  a.setVisible(true);
																		  a.setLocationRelativeTo(null);
																		  a.setResizable(false);		
	                	
	                	ImageBtn_1.setIcon(new ImageIcon(AdminPanelSection.class.getResource("/imagess/small_plus.png")));
	                	AdminPanel_Menu_RecipeName_TextField.setText("");
	                	AdminPanel_Menu_Price_TextField.setText(""); 
	                	DisplayImageToTableFromDatabase();
	                	
	                }else {
	                	AllinOneErrorsWindow a = new AllinOneErrorsWindow("Fields must not be empty!", "a","b","c","d","e", "f");
                		a.setVisible(true);
                		a.setLocationRelativeTo(null);
                		a.setResizable(false);
					   throw new IllegalArgumentException("Fields must not be empty!");	
                	} 
    			}catch(NumberFormatException err) {
    				err.printStackTrace();
    			}
    			catch(IllegalArgumentException er) {
    				er.printStackTrace();
    			}															  
			}
		}
	});
		
		AdminPanel_MenuDeploy_Button.setBackground(new Color(255,255,255));
		AdminPanel_MenuDeploy_Button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		AdminPanel_MenuDeploy_Button.setBorder(BorderFactory.createEmptyBorder());
		AdminPanel_MenuDeploy_Button.setFocusable(false);
		
		AdminPanel_MenuDeploy_Button.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				if(e.getSource() == AdminPanel_MenuDeploy_Button) {
					AdminPanel_MenuDeploy_Button.setBackground(new Color(192,192,192));
				}
			}
		});
		
		AdminPanel_MenuDeploy_Button.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseExited(MouseEvent e) {
				if(e.getSource() == AdminPanel_MenuDeploy_Button) {
					AdminPanel_MenuDeploy_Button.setBackground(new Color(255,255,255));
				}
			}
		});	
				
		AdminPanel_MenuDeploy_Button.setFont(new Font("SansSerif", Font.BOLD, 15));
		AdminPanel_MenuDeploy_Button.setBounds(44, 274, 300, 29);
		AdminPanel_MenuPanel.add(AdminPanel_MenuDeploy_Button);
		
		JLabel AdminPanel_Menu_Price_Label = new JLabel("Price");
		AdminPanel_Menu_Price_Label.setFont(new Font("SansSerif", Font.BOLD, 20));
		AdminPanel_Menu_Price_Label.setBounds(117, 218, 50, 26);
		AdminPanel_MenuPanel.add(AdminPanel_Menu_Price_Label);
		
		AdminPanel_Menu_Price_TextField = new JTextField();
		AdminPanel_Menu_Price_TextField.setColumns(10);
		AdminPanel_Menu_Price_TextField.setBounds(188, 217, 156, 27);
		AdminPanel_MenuPanel.add(AdminPanel_Menu_Price_TextField);
		
		JLabel AdminPanel_Menu_RecipeName_Label = new JLabel("Recipe Name");
		AdminPanel_Menu_RecipeName_Label.setFont(new Font("SansSerif", Font.BOLD, 20));
		AdminPanel_Menu_RecipeName_Label.setBounds(44, 166, 125, 26);
		AdminPanel_MenuPanel.add(AdminPanel_Menu_RecipeName_Label);
		
		AdminPanel_Menu_RecipeName_TextField = new JTextField();
		AdminPanel_Menu_RecipeName_TextField.setColumns(10);
		AdminPanel_Menu_RecipeName_TextField.setBounds(188, 165, 156, 27);
		AdminPanel_MenuPanel.add(AdminPanel_Menu_RecipeName_TextField);
		
		JScrollPane AdminPanel_Menu_ScrollPane = new JScrollPane();
		AdminPanel_Menu_ScrollPane.setBounds(44, 375, 613, 232);
		AdminPanel_MenuPanel.add(AdminPanel_Menu_ScrollPane);
		
		AdminPanel_Menu_RecipeTable.setModel(new DefaultTableModel(
			new Object[][] {
			},
			new String[] {
				"Recipe Name", "Price", "Image Name", "Image Data", "Status"
			}
		));
		
		AdminPanel_Menu_RecipeTable.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				if(e.getSource() == AdminPanel_Menu_RecipeTable) {
					int row = AdminPanel_Menu_RecipeTable.getSelectedRow();
					if(row >= 0) {
						String RecipeName = AdminPanel_Menu_RecipeTable.getModel().getValueAt(row, 0).toString();
						String RecipePrice = AdminPanel_Menu_RecipeTable.getModel().getValueAt(row, 1).toString();
						String ImageName = AdminPanel_Menu_RecipeTable.getModel().getValueAt(row, 2).toString();
						byte[] ImageData = (byte[])AdminPanel_Menu_RecipeTable.getModel().getValueAt(row, 3);
						
						AdminPanel_Menu_RecipeName_TextField.setText(RecipeName);
						AdminPanel_Menu_Price_TextField.setText(RecipePrice);
						ImageIcon icon = new ImageIcon(ImageData);
						ImageBtn_1.setIcon(icon);
						System.out.println(ImageName);
					}
				}
				
			}
		});
		
		theader_3.setFont(new Font("SansSerif", Font.BOLD, 15));
		DefaultTableCellRenderer centerRenderer_3 = new DefaultTableCellRenderer();
		centerRenderer_3.setHorizontalAlignment(JLabel.CENTER);
		for (int i = 0; i < AdminPanel_Menu_RecipeTable.getColumnCount(); i++){
			AdminPanel_Menu_RecipeTable.getColumnModel().getColumn(i).setCellRenderer(centerRenderer_3);
		}
		AdminPanel_Menu_ScrollPane.setViewportView(AdminPanel_Menu_RecipeTable);
		
		JButton AdminPanel_MenuDelete_Button = new JButton("Delete");
		AdminPanel_MenuDelete_Button.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(e.getSource() == AdminPanel_MenuDelete_Button) { 
					try {
					int selectedRow = AdminPanel_Menu_RecipeTable.getSelectedRow();
					if(selectedRow >= 0 && selectedRow <= 8) {
						String RecipeName = AdminPanel_Menu_RecipeTable.getModel().getValueAt(selectedRow, 0).toString();
						String RecipePrice = AdminPanel_Menu_RecipeTable.getModel().getValueAt(selectedRow, 1).toString();
						String ImageName = AdminPanel_Menu_RecipeTable.getModel().getValueAt(selectedRow, 2).toString();
						byte[] imageData= (byte[])AdminPanel_Menu_RecipeTable.getModel().getValueAt(selectedRow, 3);

						
						Database.DeleteImagesFromDatabase(RecipeName, Integer.parseInt(RecipePrice), ImageName, imageData, selectedRow);
						r.removeRow(selectedRow);
						DisplayImageToTableFromDatabase();
						ImageBtn_1.setIcon(new ImageIcon(AdminPanelSection.class.getResource("/imagess/small_plus.png")));
						AdminPanel_Menu_RecipeName_TextField.setText("");
					    AdminPanel_Menu_Price_TextField.setText(""); 
					}
					else {
						AllinOneErrorsWindow a = new AllinOneErrorsWindow("Please select a row to remove!", "a","b","c","d","e","f");
						a.setVisible(true);
						a.setLocationRelativeTo(null);
						a.setResizable(false);
						throw new Exception("Please select a row to delete!");
					}
				}catch(Exception er) {
					er.printStackTrace();
				}
			}
		}
	});
		AdminPanel_MenuDelete_Button.setFont(new Font("SansSerif", Font.BOLD, 15));
		AdminPanel_MenuDelete_Button.setFocusable(false);
		AdminPanel_MenuDelete_Button.setBorder(BorderFactory.createEmptyBorder());
		AdminPanel_MenuDelete_Button.setBackground(Color.WHITE);
		AdminPanel_MenuDelete_Button.setBounds(44, 311, 300, 29);
		AdminPanel_MenuDelete_Button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		AdminPanel_MenuDelete_Button.setFocusable(false);
		AdminPanel_MenuDelete_Button.setBorder(BorderFactory.createEmptyBorder());
		
		AdminPanel_MenuDelete_Button.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				if(e.getSource() == AdminPanel_MenuDelete_Button) {
					AdminPanel_MenuDelete_Button.setBackground(new Color(192,192,192));
				}
			}
		});
		
		AdminPanel_MenuDelete_Button.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseExited(MouseEvent e) {
				if(e.getSource() == AdminPanel_MenuDelete_Button) {
					AdminPanel_MenuDelete_Button.setBackground(new Color(255,255,255));
				}
			}
		});	
		
		AdminPanel_MenuPanel.add(AdminPanel_MenuDelete_Button);
		
		JPanel AdminPanel_SalesPanel = new JPanel();
		tabbedPane.addTab("New tab", null, AdminPanel_SalesPanel, null);
		AdminPanel_SalesPanel.setLayout(null);
		
		JScrollPane AdminPanel_Sales__ROT_ScrollPane = new JScrollPane();
		AdminPanel_Sales__ROT_ScrollPane.setBounds(43, 113, 633, 212);
		AdminPanel_SalesPanel.add(AdminPanel_Sales__ROT_ScrollPane);
		
		AdminPanel_Sales_ROT_Table.setModel(new DefaultTableModel(
			new Object[][] {
			},
			new String[] {
				"Recipe Name", "Recipe Price", "Quantity", "Total", "Date Purchased", "Time Purchased"
			}
		));
		AdminPanel_Sales_ROT_Table.getColumnModel().getColumn(0).setPreferredWidth(93);
		AdminPanel_Sales_ROT_Table.getColumnModel().getColumn(1).setPreferredWidth(93);
		AdminPanel_Sales_ROT_Table.getColumnModel().getColumn(2).setPreferredWidth(93);
		AdminPanel_Sales_ROT_Table.getColumnModel().getColumn(3).setPreferredWidth(93);
		AdminPanel_Sales_ROT_Table.getColumnModel().getColumn(4).setPreferredWidth(93);
		AdminPanel_Sales_ROT_Table.getColumnModel().getColumn(5).setPreferredWidth(90);
		
		theader_4.setFont(new Font("SansSerif", Font.BOLD, 15));
		DefaultTableCellRenderer centerRenderer_2 = new DefaultTableCellRenderer();
		centerRenderer_2.setHorizontalAlignment(JLabel.CENTER);
		for (int i = 0; i < AdminPanel_Sales_ROT_Table.getColumnCount(); i++){
			AdminPanel_Sales_ROT_Table.getColumnModel().getColumn(i).setCellRenderer(centerRenderer_2);
		}
		
		AdminPanel_Sales__ROT_ScrollPane.setViewportView(AdminPanel_Sales_ROT_Table);
		
		JLabel AdminPanel_Title_Label_1 = new JLabel("Record of transactions");
		AdminPanel_Title_Label_1.setFont(new Font("SansSerif", Font.BOLD, 25));
		AdminPanel_Title_Label_1.setBounds(212, 38, 277, 74);
		AdminPanel_SalesPanel.add(AdminPanel_Title_Label_1);
		
		JLabel AdminPanel_Title_Label_2 = new JLabel("Most bought Menu Item");
		AdminPanel_Title_Label_2.setFont(new Font("SansSerif", Font.BOLD, 25));
		AdminPanel_Title_Label_2.setBounds(242, 335, 277, 74);
		AdminPanel_SalesPanel.add(AdminPanel_Title_Label_2);
		
		JLabel AdminPanel_DayProfit_Label = new JLabel("Total Profit:");
		AdminPanel_DayProfit_Label.setFont(new Font("SansSerif", Font.BOLD, 25));
		AdminPanel_DayProfit_Label.setBounds(44, 397, 148, 50);
		AdminPanel_SalesPanel.add(AdminPanel_DayProfit_Label);
		
		AdminPanel_PHP_Label.setFont(new Font("SansSerif", Font.BOLD, 20));
		AdminPanel_PHP_Label.setBounds(194, 399, 456, 50);
		AdminPanel_SalesPanel.add(AdminPanel_PHP_Label);
		
		JScrollPane AdminPanel_Sales_MBR_ScrollPane = new JScrollPane();
		AdminPanel_Sales_MBR_ScrollPane.setBounds(45, 457, 631, 160);
		AdminPanel_SalesPanel.add(AdminPanel_Sales_MBR_ScrollPane);
		
		AdminPanel_Sales_MBR_Table = new JTable();
		AdminPanel_Sales_MBR_Table.setModel(new DefaultTableModel(
			new Object[][] {
			},
			new String[] {
				"Recipe Name", "Bought Times"
			}
		));
		
		theader_5.setFont(new Font("SansSerif", Font.BOLD, 15));
		DefaultTableCellRenderer centerRenderer_5 = new DefaultTableCellRenderer();
		centerRenderer_5.setHorizontalAlignment(JLabel.CENTER);
		for (int i = 0; i < AdminPanel_Sales_MBR_Table.getColumnCount(); i++){
			AdminPanel_Sales_MBR_Table.getColumnModel().getColumn(i).setCellRenderer(centerRenderer_5);
		}
		
		AdminPanel_Sales_MBR_ScrollPane.setViewportView(AdminPanel_Sales_MBR_Table);
		
		JPanel AdminPanel_AccountPanel = new JPanel();
		tabbedPane.addTab("New tab", null, AdminPanel_AccountPanel, null);
		AdminPanel_AccountPanel.setLayout(null);
		
		JLabel AdminPanelSection_Account_FirstName_Label = new JLabel("First Name*");
		AdminPanelSection_Account_FirstName_Label.setFont(new Font("SansSerif", Font.BOLD, 20));
		AdminPanelSection_Account_FirstName_Label.setBounds(33, 162, 116, 26);
		AdminPanel_AccountPanel.add(AdminPanelSection_Account_FirstName_Label);
		
		JLabel AdminPanelSection_Account_LastName_Label = new JLabel("Last Name*\r\n");
		AdminPanelSection_Account_LastName_Label.setFont(new Font("SansSerif", Font.BOLD, 20));
		AdminPanelSection_Account_LastName_Label.setBounds(367, 161, 116, 26);
		AdminPanel_AccountPanel.add(AdminPanelSection_Account_LastName_Label);
		
		JLabel AdminPanelSection_Account_Email_Label = new JLabel("Email*");
		AdminPanelSection_Account_Email_Label.setFont(new Font("SansSerif", Font.BOLD, 20));
		AdminPanelSection_Account_Email_Label.setBounds(33, 232, 62, 26);
		AdminPanel_AccountPanel.add(AdminPanelSection_Account_Email_Label);
		
		JLabel AdminPanelSection_Account_Password_Label = new JLabel("Password*");
		AdminPanelSection_Account_Password_Label.setFont(new Font("SansSerif", Font.BOLD, 20));
		AdminPanelSection_Account_Password_Label.setBounds(367, 231, 107, 26);
		AdminPanel_AccountPanel.add(AdminPanelSection_Account_Password_Label);
		
		JLabel AdminPanelSection_Account_RecoveryCode_Label = new JLabel("Recoverycode*");
		AdminPanelSection_Account_RecoveryCode_Label.setFont(new Font("SansSerif", Font.BOLD, 20));
		AdminPanelSection_Account_RecoveryCode_Label.setBounds(33, 299, 153, 26);
		AdminPanel_AccountPanel.add(AdminPanelSection_Account_RecoveryCode_Label);		
		
		AdminPanelSection_Account_FirstName_TextField.setColumns(10);
		AdminPanelSection_Account_FirstName_TextField.setBounds(165, 162, 167, 27);
		AdminPanelSection_Account_FirstName_TextField.setBorder(BorderFactory.createEmptyBorder(6,6,6,6));
		AdminPanel_AccountPanel.add(AdminPanelSection_Account_FirstName_TextField);
		
		AdminPanelSection_Account_LastName_TextField.setColumns(10);
		AdminPanelSection_Account_LastName_TextField.setBounds(508, 161, 167, 27);
		AdminPanelSection_Account_LastName_TextField.setBorder(BorderFactory.createEmptyBorder(6,6,6,6));
		AdminPanel_AccountPanel.add(AdminPanelSection_Account_LastName_TextField);
		
		AdminPanelSection_Account_Email_TextField.setColumns(10);
		AdminPanelSection_Account_Email_TextField.setBounds(165, 232, 167, 27);
		AdminPanelSection_Account_Email_TextField.setBorder(BorderFactory.createEmptyBorder(6,6,6,6));
		AdminPanel_AccountPanel.add(AdminPanelSection_Account_Email_TextField);
		
		AdminPanelSection_Account_Password_TextField.setColumns(10);
		AdminPanelSection_Account_Password_TextField.setBounds(508, 231, 167, 27);
		AdminPanelSection_Account_Password_TextField.setBorder(BorderFactory.createEmptyBorder(6,6,6,6));
		AdminPanel_AccountPanel.add(AdminPanelSection_Account_Password_TextField);
		
		AdminPanelSection_Account_Recoverycode_TextField.setBounds(196, 299, 479, 27);
		AdminPanelSection_Account_Recoverycode_TextField.setColumns(10);
		AdminPanelSection_Account_Recoverycode_TextField.setEditable(false);
		AdminPanel_AccountPanel.add(AdminPanelSection_Account_Recoverycode_TextField);
		
		AdminPanelSection_Account_SaveChanges_Button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		AdminPanelSection_Account_SaveChanges_Button.setFocusable(false);
		AdminPanelSection_Account_SaveChanges_Button.setBorder(BorderFactory.createEmptyBorder());
		
		AdminPanelSection_Account_SaveChanges_Button.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				if(e.getSource() == AdminPanelSection_Account_SaveChanges_Button) {
					AdminPanelSection_Account_SaveChanges_Button.setBackground(new Color(192,192,192));
				}
			}
		});
		
		AdminPanelSection_Account_SaveChanges_Button.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseExited(MouseEvent e) {
				if(e.getSource() == AdminPanelSection_Account_SaveChanges_Button) {
					AdminPanelSection_Account_SaveChanges_Button.setBackground(new Color(255,255,255));
				}
			}
		});	
		AdminPanelSection_Account_SaveChanges_Button.addActionListener(e -> {
			  boolean isTheSame = fname.equals(AdminPanelSection_Account_FirstName_TextField.getText()) && lname.equals(AdminPanelSection_Account_LastName_TextField.getText())
					  			   && email.equals(AdminPanelSection_Account_Email_TextField.getText()) && password.equals(AdminPanelSection_Account_Password_TextField.getText());
			  
			  try {
				  if(isTheSame) {
					  AllinOneErrorsWindow a = new AllinOneErrorsWindow("Invalid Changes!","a","b","c","d","e");
					  a.setVisible(true);
					  a.setLocationRelativeTo(null);
					  a.setResizable(false);
					 throw new Exception("Cridentials must be change at least only once!");  
				  }
				  else {
					  Database.UpdateUserCridentials(AdminPanelSection_Account_FirstName_TextField.getText(), AdminPanelSection_Account_LastName_TextField.getText(), 
							  AdminPanelSection_Account_Email_TextField.getText(),  AdminPanelSection_Account_Password_TextField.getText(),
							  AdminPanelSection_Account_Recoverycode_TextField.getText()); 	
					  AllinOneErrorsWindow a = new AllinOneErrorsWindow("Sucessfully Updated!","a","b","c","d","e");
					  a.setVisible(true);
					  a.setLocationRelativeTo(null);
					  a.setResizable(false);
				  }
			  }catch(Exception err) {
				  err.printStackTrace();
			  }
		});
		
		AdminPanelSection_Account_SaveChanges_Button.setFont(new Font("SansSerif", Font.BOLD, 15));
		AdminPanelSection_Account_SaveChanges_Button.setFocusable(false);
		AdminPanelSection_Account_SaveChanges_Button.setBorder(BorderFactory.createEmptyBorder());
		AdminPanelSection_Account_SaveChanges_Button.setBackground(Color.WHITE);
		AdminPanelSection_Account_SaveChanges_Button.setBounds(285, 364, 246, 29);
		AdminPanel_AccountPanel.add(AdminPanelSection_Account_SaveChanges_Button);
		
		JLabel AdminPanelSection_Account_Title_Label = new JLabel("Account Information");
		AdminPanelSection_Account_Title_Label.setFont(new Font("SansSerif", Font.BOLD, 25));
		AdminPanelSection_Account_Title_Label.setBounds(241, 28, 243, 74);
		AdminPanel_AccountPanel.add(AdminPanelSection_Account_Title_Label);
		
		theader.setFont(new Font("SansSerif", Font.BOLD, 20));
		DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
		centerRenderer.setHorizontalAlignment(JLabel.CENTER);
		for (int i = 0; i < table.getColumnCount(); i++){
			table.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
		}
		
		// LogoutButton that will directly go to the LoginSection
		JButton AdminPanel_LogoutBtn = new JButton("< Logout");
		AdminPanel_LogoutBtn.setFont(new Font("SansSerif", Font.PLAIN, 25));
		AdminPanel_LogoutBtn.setBounds(58, 553, 136, 41);
		AdminPanel_LogoutBtn.setBackground(new Color(255,255,255));
		AdminPanel_LogoutBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		AdminPanel_LogoutBtn.setBorder(BorderFactory.createEmptyBorder());
		AdminPanel_LogoutBtn.setFocusable(false);
		
		AdminPanel_LogoutBtn.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				if(e.getSource() == AdminPanel_LogoutBtn) {
					AdminPanel_LogoutBtn.setBackground(new Color(192,192,192));
				}
			}
		});
		AdminPanel_LogoutBtn.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseExited(MouseEvent e) {
				if(e.getSource() == AdminPanel_LogoutBtn) {
					AdminPanel_LogoutBtn.setBackground(new Color(255,255,255));
				}
			}
		});
		AdminPanel_LogoutBtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(e.getSource() == AdminPanel_LogoutBtn) {
					LoginSection login = new LoginSection("Admin");
					login.setVisible(true);
					login.setResizable(false);
					login.setLocationRelativeTo(null);
					dispose();
				}
			}
		});
		contentPane.add(AdminPanel_LogoutBtn);
		
		JLabel AdminPanel_CatagoryTitle = new JLabel("Admin");
		AdminPanel_CatagoryTitle.setForeground(Color.WHITE);
		AdminPanel_CatagoryTitle.setFont(new Font("SansSerif", Font.PLAIN, 35));
		AdminPanel_CatagoryTitle.setBounds(75, 22, 106, 52);
		contentPane.add(AdminPanel_CatagoryTitle);
		
	}
	
	public void DisplayTableDatasFromDatabase() {
		t = (DefaultTableModel) table.getModel();
		t.setNumRows(0);
		  try (Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/createanaccount", "root", "lesterandig17@gmail.com")) {
	            try (PreparedStatement p = con.prepareStatement("SELECT * FROM employees")) {
	                ResultSet rs = p.executeQuery();
	                while (rs.next()) {
	                    String firstName = rs.getString("FirstName");
	                    String middleName = rs.getString("MiddleName");
	                    String lastName = rs.getString("LastName");
	                    String position = rs.getString("Position");
	                    String dateHired = rs.getString("DateHired");
	                    
	                    t.addRow(new Object[] { firstName, middleName, lastName, position, dateHired });
	                }
	                rs.close();
	                p.close();
	            }
		  } catch (Exception e) {e.printStackTrace();}
	}
	
	public void DisplayImageToTableFromDatabase() {
		r = (DefaultTableModel) AdminPanel_Menu_RecipeTable.getModel();
		r.setNumRows(0);
		  try (Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/createanaccount", "root", "lesterandig17@gmail.com")) {
	            try (PreparedStatement p = con.prepareStatement("SELECT * FROM images")) {
	                ResultSet rs = p.executeQuery();
	                while (rs.next()) {
	                    String RecipeName = rs.getString("RecipeName");
	                    int RecipePrice = rs.getInt("RecipePrice");
	                    String ImageName = rs.getString("imageName");
	                    byte[] ImageData = rs.getBytes("imageData");
	                    
	                    r.addRow(new Object[] { RecipeName, RecipePrice, ImageName, ImageData, "Deployed"});
	                }
	                rs.close();
	                p.close();
	            }
		  } catch (Exception e) {e.printStackTrace();}
	}
	
	public void DisplayItemListsToTableFromDatabase() {
		s = (DefaultTableModel) AdminPanel_Sales_ROT_Table.getModel();
		m = (DefaultTableModel) AdminPanel_Sales_MBR_Table.getModel();
		s.setNumRows(0);
		m.setRowCount(0);
		
		Map<String, Integer> recipeQuantity = new HashMap<>();
		
		int totalProfit = 0;
		  try (Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/createanaccount", "root", "lesterandig17@gmail.com")) {
	            try (PreparedStatement p = con.prepareStatement("SELECT * FROM itemlists")) {
	                ResultSet rs = p.executeQuery();
	                while (rs.next()) {
	                    String RecipeName = rs.getString("RecipeName");
	                    int RecipePrice = rs.getInt("RecipePrice");
	                    int RecipeQuantity = rs.getInt("RecipeQuantity");
	                    int Total = rs.getInt("Total");
	                    String DatePurchased = rs.getString("DatePurchased");
	                    String TimePurchased = rs.getString("TimePurchased");
	                    
	                    s.addRow(new Object[] { RecipeName, RecipePrice, RecipeQuantity, Total, DatePurchased, TimePurchased});
	                    recipeQuantity.put(RecipeName, RecipeQuantity);
	                    
	                     totalProfit += Total;
	                }
	                rs.close();
	                p.close();
	            }
		  } catch (Exception e) {e.printStackTrace();}
		  
		  for(Map.Entry<String, Integer> entry : recipeQuantity.entrySet()) {
			  String recipeName = entry.getKey();
			  int totalQuantity = entry.getValue();
			  m.addRow(new Object[] { recipeName, totalQuantity});			  
		  }	
		  
		  AdminPanel_PHP_Label.setText(String.valueOf("PHP " + totalProfit));
	}

	public static void getAdminUsersInfo(String FirstName, String LastName,String Email, String Password, String RecoveryCode) {
		
		  AdminPanelSection_Account_FirstName_TextField.setText(FirstName);
		  AdminPanelSection_Account_LastName_TextField.setText(LastName);
		  AdminPanelSection_Account_Email_TextField.setText(Email);
		  AdminPanelSection_Account_Password_TextField.setText(Password); 
		  AdminPanelSection_Account_Recoverycode_TextField.setText(RecoveryCode);
		  
		  fname = FirstName;
		  lname = LastName;
		  email = Email;
		  password = Password;
		  recoverycode = RecoveryCode;
	}
}
