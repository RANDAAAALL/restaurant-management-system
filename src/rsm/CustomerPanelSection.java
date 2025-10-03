package rsm;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTabbedPane;
import javax.swing.border.EmptyBorder;
import javax.swing.JTextField;
import javax.swing.ImageIcon;
import java.time.*;
import java.time.format.DateTimeFormatter;
import javax.swing.JSeparator;
import javax.swing.SwingConstants;
import javax.swing.JTable;
import javax.swing.JScrollPane;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;

public class CustomerPanelSection extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	JTabbedPane tabbedPane = new JTabbedPane(JTabbedPane.TOP);
	private static JTextField CustomerPanel_Balance_CurrentBalance_TextField;
	private static int addNewBalance;

	LocalDateTime time = LocalDateTime.now();
	LocalDate date = LocalDate.now();
	DateTimeFormatter formatDate = DateTimeFormatter.ofPattern("yyyy-MM-dd");
	DateTimeFormatter formatTime = DateTimeFormatter.ofPattern("hh:mm:ss a");
	
	DefaultTableModel t;
	JButton CustomerPanelSection_Balance_Addbbalance_Button = new JButton("Add Balance");
	
	/// RecipeImage Labels
	JLabel CustomerPanelSection_Menu_RecipeImage_Label_1 = new JLabel("");
	JLabel CustomerPanelSection_Menu_RecipeImage_Label_2 = new JLabel("");
	JLabel CustomerPanelSection_Menu_RecipeImage_Label_3 = new JLabel("");
	JLabel CustomerPanelSection_Menu_RecipeImage_Label_4 = new JLabel("");
	JLabel CustomerPanelSection_Menu_RecipeImage_Label_5 = new JLabel("");
	JLabel CustomerPanelSection_Menu_RecipeImage_Label_6 = new JLabel("");
	
	/// RecipeName Labels
	JLabel CustomerPanelSection_Menu_RecipeName_Label_1 = new JLabel("Null");
	JLabel CustomerPanelSection_Menu_RecipeName_Label_2 = new JLabel("Null");
	JLabel CustomerPanelSection_Menu_RecipeName_Label_3 = new JLabel("Null");
	JLabel CustomerPanelSection_Menu_RecipeName_Label_4 = new JLabel("Null");
	JLabel CustomerPanelSection_Menu_RecipeName_Label_5 = new JLabel("Null");
	JLabel CustomerPanelSection_Menu_RecipeName_Label_6 = new JLabel("Null");
	
	// RecipePrice Labels
	JLabel CustomerPanelSection_Menu_RecipePrice_Label_1 = new JLabel("0");
	JLabel CustomerPanelSection_Menu_RecipePrice_Label_2 = new JLabel("0");
	JLabel CustomerPanelSection_Menu_RecipePrice_Label_3 = new JLabel("0");
	JLabel CustomerPanelSection_Menu_RecipePrice_Label_4 = new JLabel("0");
	JLabel CustomerPanelSection_Menu_RecipePrice_Label_5 = new JLabel("0");
	JLabel CustomerPanelSection_Menu_RecipePrice_Label_6 = new JLabel("0");
	
	// Recipe Buttons
	JButton CustomerPanelSection_Menu_Add_Button_1 = new JButton("Add");
	JButton CustomerPanelSection_Menu_Add_Button_2 = new JButton("Add");
	JButton CustomerPanelSection_Menu_Add_Button_3 = new JButton("Add");
	JButton CustomerPanelSection_Menu_Add_Button_4 = new JButton("Add");
	JButton CustomerPanelSection_Menu_Add_Button_5 = new JButton("Add");
	JButton CustomerPanelSection_Menu_Add_Button_6 = new JButton("Add");
	
	// Array of RecipeNameLabels
	JLabel RecipeNameLabels[] = {CustomerPanelSection_Menu_RecipeName_Label_1, CustomerPanelSection_Menu_RecipeName_Label_2, CustomerPanelSection_Menu_RecipeName_Label_3,
			CustomerPanelSection_Menu_RecipeName_Label_4, CustomerPanelSection_Menu_RecipeName_Label_5, CustomerPanelSection_Menu_RecipeName_Label_6};

	// Array of RecipePriceLabels
		JLabel RecipePriceLabels[] = {CustomerPanelSection_Menu_RecipePrice_Label_1, CustomerPanelSection_Menu_RecipePrice_Label_2, CustomerPanelSection_Menu_RecipePrice_Label_3,
									  CustomerPanelSection_Menu_RecipePrice_Label_4, CustomerPanelSection_Menu_RecipePrice_Label_5, CustomerPanelSection_Menu_RecipePrice_Label_6};
		
	// Array of RecipeImageLabels
	JLabel RecipeImageLabels[] = {CustomerPanelSection_Menu_RecipeImage_Label_1, CustomerPanelSection_Menu_RecipeImage_Label_2, CustomerPanelSection_Menu_RecipeImage_Label_3, 
								  CustomerPanelSection_Menu_RecipeImage_Label_4, CustomerPanelSection_Menu_RecipeImage_Label_5, CustomerPanelSection_Menu_RecipeImage_Label_6};
	
	
	// Array of RecipeButtons
	JButton RecipeButtons[] = {CustomerPanelSection_Menu_Add_Button_1, CustomerPanelSection_Menu_Add_Button_2, CustomerPanelSection_Menu_Add_Button_3,
							   CustomerPanelSection_Menu_Add_Button_4, CustomerPanelSection_Menu_Add_Button_5, CustomerPanelSection_Menu_Add_Button_6};
	
	// Quantity Labels
	private final JLabel AdminPanelSection_Menu_Quantity_Label_1 = new JLabel("QTY");
	private final JLabel AdminPanelSection_Menu_Quantity_Label_2 = new JLabel("QTY");
	private final JLabel AdminPanelSection_Menu_Quantity_Label_3 = new JLabel("QTY");
	private final JLabel AdminPanelSection_Menu_Quantity_Label_4 = new JLabel("QTY");
	private final JLabel AdminPanelSection_Menu_Quantity_Label_5 = new JLabel("QTY");
	private final JLabel AdminPanelSection_Menu_Quantity_Label_6 = new JLabel("QTY");
	
	// Quantity TextFields
	private final JTextField AdminPanelSection_Menu_Quantity_TextField_1 = new JTextField();
	private final JTextField AdminPanelSection_Menu_Quantity_TextField_2 = new JTextField(); 
	private final JTextField AdminPanelSection_Menu_Quantity_TextField_3 = new JTextField();
	private final JTextField AdminPanelSection_Menu_Quantity_TextField_4 = new JTextField();
	private final JTextField AdminPanelSection_Menu_Quantity_TextField_5 = new JTextField();
	private final JTextField AdminPanelSection_Menu_Quantity_TextField_6 = new JTextField();
	
	// Array of QuantityTExtFields
	JTextField QuantityTextFields[] = {AdminPanelSection_Menu_Quantity_TextField_1, AdminPanelSection_Menu_Quantity_TextField_2, AdminPanelSection_Menu_Quantity_TextField_3,
								   AdminPanelSection_Menu_Quantity_TextField_4, AdminPanelSection_Menu_Quantity_TextField_5, AdminPanelSection_Menu_Quantity_TextField_6};
		
	private final JTable AdminPanelSection_Menu_ListsItems_Table = new JTable();
	private final JScrollPane AdminPanelSection_Menu_ListsItem_ScrollPane = new JScrollPane();
	
	private final JButton CustomerPanelSection_Menu_ConfirmLists_Button = new JButton("Pay");
	private final JButton CustomerPanelSection_Menu_ListsItem_ShowreReceipt_Button = new JButton("Show Receipt");
	private final JButton CustomerPanelSection_Menu_ListsItem_Remove_Button = new JButton("Remove");
	
	// Array of All Buttons
	JButton AllButtons[] =  {CustomerPanelSection_Menu_ConfirmLists_Button,CustomerPanelSection_Menu_ListsItem_ShowreReceipt_Button,CustomerPanelSection_Menu_ListsItem_Remove_Button,
							 CustomerPanelSection_Menu_Add_Button_1, CustomerPanelSection_Menu_Add_Button_2, CustomerPanelSection_Menu_Add_Button_3, CustomerPanelSection_Menu_Add_Button_4,
							 CustomerPanelSection_Menu_Add_Button_5, CustomerPanelSection_Menu_Add_Button_6, CustomerPanelSection_Balance_Addbbalance_Button};
	
	
	JTableHeader theader = AdminPanelSection_Menu_ListsItems_Table.getTableHeader();
	private final JLabel CustomerPanelSection_Menu_ListsItem_YourBalance_Title_Label = new JLabel("Your Balance:");
	static JLabel CustomerPanelSection_Menu_YourBalanceAmount__TItle_Label = new JLabel("PHP 0");
	
	static String fname;
	static String lname;
	static String email;
	static String password;
	static String recoverycode;
	private static JTextField CustomerPanelSection_Account_FirstName_TextField = new JTextField();
	private static JTextField CustomerPanelSection_Account_LastName_TextField = new JTextField();
	private static JTextField CustomerPanelSection_Account_Email_TextField = new JTextField();
	private static JTextField CustomerPanelSection_Account_Password_TextField = new JTextField();
	private static JTextField CustomerPanelSection_Account_Recoverycode_TextField = new JTextField();
	private final JLabel CustomerPanelSection_Balance_Title_Label = new JLabel("Account Balance");
	private final JLabel CustomerPanelSection_Account_Title_Label = new JLabel("Account Information");
	
	public CustomerPanelSection() {
		setTitle("Restaurant Management System");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 1526, 717);
		contentPane = new JPanel();
		contentPane.setForeground(Color.WHITE);
		contentPane.setBackground(Color.DARK_GRAY);
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		// MenuButton that will directly go to MenuTab
		JButton CustomerPanel_MenuBtn = new JButton("Menu");
		CustomerPanel_MenuBtn.setBounds(58, 183, 136, 35);
		CustomerPanel_MenuBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		CustomerPanel_MenuBtn.setBackground(new Color(255,255,255));
		CustomerPanel_MenuBtn.setBorder(BorderFactory.createEmptyBorder());
		CustomerPanel_MenuBtn.setFocusable(false);
		
		CustomerPanel_MenuBtn.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				if(e.getSource() == CustomerPanel_MenuBtn) {
					CustomerPanel_MenuBtn.setBackground(new Color(192,192,192));
				}
			}
		});
		CustomerPanel_MenuBtn.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseExited(MouseEvent e) {
				if(e.getSource() == CustomerPanel_MenuBtn) {
					CustomerPanel_MenuBtn.setBackground(new Color(255,255,255));
				}
			}
		});
		CustomerPanel_MenuBtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				tabbedPane.setSelectedIndex(0);
			}
		});
		contentPane.add(CustomerPanel_MenuBtn);
		
		// SalesButton that will directly go to SalesTab
		JButton CustomerPanel_BalanceBtn = new JButton("Balance");
		CustomerPanel_BalanceBtn.setBounds(58, 238, 136, 35);
		CustomerPanel_BalanceBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		CustomerPanel_BalanceBtn.setBackground(new Color(255,255,255));
		CustomerPanel_BalanceBtn.setBorder(BorderFactory.createEmptyBorder());
		CustomerPanel_BalanceBtn.setFocusable(false);

		CustomerPanel_BalanceBtn.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				if(e.getSource() == CustomerPanel_BalanceBtn) {
					CustomerPanel_BalanceBtn.setBackground(new Color(192,192,192));
				}
			}
		});
		CustomerPanel_BalanceBtn.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseExited(MouseEvent e) {
				if(e.getSource() == CustomerPanel_BalanceBtn) {
					CustomerPanel_BalanceBtn.setBackground(new Color(255,255,255));
				}
			}
		});
		CustomerPanel_BalanceBtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				tabbedPane.setSelectedIndex(1);
			}
		});
		contentPane.add(CustomerPanel_BalanceBtn);
		
		// AccountButton that will directly go to AccountTab
		JButton CustomerPanel_AccountBtn = new JButton("Account");
		CustomerPanel_AccountBtn.setBounds(58, 297, 136, 35);		
		CustomerPanel_AccountBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		CustomerPanel_AccountBtn.setBackground(new Color(255,255,255));
		CustomerPanel_AccountBtn.setBorder(BorderFactory.createEmptyBorder());
		CustomerPanel_AccountBtn.setFocusable(false);
		
		CustomerPanel_AccountBtn.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				if(e.getSource() == CustomerPanel_AccountBtn) {
					CustomerPanel_AccountBtn.setBackground(new Color(192,192,192));
				}
			}
		});
		CustomerPanel_AccountBtn.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseExited(MouseEvent e) {
				if(e.getSource() == CustomerPanel_AccountBtn) {
					CustomerPanel_AccountBtn.setBackground(new Color(255,255,255));
				}
			}
		});
		CustomerPanel_AccountBtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				tabbedPane.setSelectedIndex(2);
			}
		});
		contentPane.add(CustomerPanel_AccountBtn);
		
		
		tabbedPane.setBounds(260, -32, 1280, 722);
		contentPane.add(tabbedPane);
		
		JPanel CustomerPanel_MenuPanel = new JPanel();
		tabbedPane.addTab("New tab", null, CustomerPanel_MenuPanel, null);
		CustomerPanel_MenuPanel.setLayout(null);
		
		JLabel CustomerPanelSection_Menu_Title_Label = new JLabel("Current Menu's");
		CustomerPanelSection_Menu_Title_Label.setFont(new Font("SansSerif", Font.BOLD, 30));
		CustomerPanelSection_Menu_Title_Label.setBounds(340, 23, 224, 51);
		CustomerPanel_MenuPanel.add(CustomerPanelSection_Menu_Title_Label);
		
		
		// RecipeNameLabels
		CustomerPanelSection_Menu_RecipeName_Label_1.setBounds(78, 115, 116, 13);
		CustomerPanel_MenuPanel.add(CustomerPanelSection_Menu_RecipeName_Label_1);		
		CustomerPanelSection_Menu_RecipeName_Label_2.setBounds(372, 115, 116, 13);
		CustomerPanel_MenuPanel.add(CustomerPanelSection_Menu_RecipeName_Label_2);		
		CustomerPanelSection_Menu_RecipeName_Label_3.setBounds(669, 115, 116, 13);
		CustomerPanel_MenuPanel.add(CustomerPanelSection_Menu_RecipeName_Label_3);	
		CustomerPanelSection_Menu_RecipeName_Label_4.setBounds(78, 378, 116, 13);
		CustomerPanel_MenuPanel.add(CustomerPanelSection_Menu_RecipeName_Label_4);		
		CustomerPanelSection_Menu_RecipeName_Label_5.setBounds(372, 378, 101, 13);
		CustomerPanel_MenuPanel.add(CustomerPanelSection_Menu_RecipeName_Label_5);		
		CustomerPanelSection_Menu_RecipeName_Label_6.setBounds(669, 378, 101, 13);
		CustomerPanel_MenuPanel.add(CustomerPanelSection_Menu_RecipeName_Label_6);
		
		
		// RecipePrice Labels
		CustomerPanelSection_Menu_RecipePrice_Label_1.setBounds(240, 115, 45, 13);
		CustomerPanel_MenuPanel.add(CustomerPanelSection_Menu_RecipePrice_Label_1);
		CustomerPanelSection_Menu_RecipePrice_Label_2.setBounds(534, 115, 45, 13);
		CustomerPanel_MenuPanel.add(CustomerPanelSection_Menu_RecipePrice_Label_2);		
		CustomerPanelSection_Menu_RecipePrice_Label_3.setBounds(831, 115, 45, 13);
		CustomerPanel_MenuPanel.add(CustomerPanelSection_Menu_RecipePrice_Label_3);		
		CustomerPanelSection_Menu_RecipePrice_Label_4.setBounds(240, 378, 45, 13);
		CustomerPanel_MenuPanel.add(CustomerPanelSection_Menu_RecipePrice_Label_4);		
		CustomerPanelSection_Menu_RecipePrice_Label_5.setBounds(534, 378, 45, 13);
		CustomerPanel_MenuPanel.add(CustomerPanelSection_Menu_RecipePrice_Label_5);	
		CustomerPanelSection_Menu_RecipePrice_Label_6.setBounds(831, 378, 45, 13);
		CustomerPanel_MenuPanel.add(CustomerPanelSection_Menu_RecipePrice_Label_6);
		
		
		// RecipeImageLabels
		CustomerPanelSection_Menu_RecipeImage_Label_1.setIcon(new ImageIcon(CustomerPanelSection.class.getResource("/imagess/small_plus.png")));
		CustomerPanelSection_Menu_RecipeImage_Label_1.setBounds(78, 138, 207, 148);
		CustomerPanel_MenuPanel.add(CustomerPanelSection_Menu_RecipeImage_Label_1);		
		CustomerPanelSection_Menu_RecipeImage_Label_2.setIcon(new ImageIcon(CustomerPanelSection.class.getResource("/imagess/small_plus.png")));
		CustomerPanelSection_Menu_RecipeImage_Label_2.setBounds(372, 138, 207, 148);
		CustomerPanel_MenuPanel.add(CustomerPanelSection_Menu_RecipeImage_Label_2);		
		CustomerPanelSection_Menu_RecipeImage_Label_3.setIcon(new ImageIcon(CustomerPanelSection.class.getResource("/imagess/small_plus.png")));
		CustomerPanelSection_Menu_RecipeImage_Label_3.setBounds(669, 138, 207, 148);
		CustomerPanel_MenuPanel.add(CustomerPanelSection_Menu_RecipeImage_Label_3);		
		CustomerPanelSection_Menu_RecipeImage_Label_4.setIcon(new ImageIcon(CustomerPanelSection.class.getResource("/imagess/small_plus.png")));
		CustomerPanelSection_Menu_RecipeImage_Label_4.setBounds(78, 401, 207, 148);
		CustomerPanel_MenuPanel.add(CustomerPanelSection_Menu_RecipeImage_Label_4);		
		CustomerPanelSection_Menu_RecipeImage_Label_5.setIcon(new ImageIcon(CustomerPanelSection.class.getResource("/imagess/small_plus.png")));
		CustomerPanelSection_Menu_RecipeImage_Label_5.setBounds(372, 401, 207, 148);
		CustomerPanel_MenuPanel.add(CustomerPanelSection_Menu_RecipeImage_Label_5);		
		CustomerPanelSection_Menu_RecipeImage_Label_6.setIcon(new ImageIcon(CustomerPanelSection.class.getResource("/imagess/small_plus.png")));
		CustomerPanelSection_Menu_RecipeImage_Label_6.setBounds(669, 401, 207, 148);
		CustomerPanel_MenuPanel.add(CustomerPanelSection_Menu_RecipeImage_Label_6);
						
		// RecipeButtons
		CustomerPanelSection_Menu_Add_Button_1.setFont(new Font("SansSerif", Font.BOLD, 15));
		CustomerPanelSection_Menu_Add_Button_1.setFocusable(false);
		CustomerPanelSection_Menu_Add_Button_1.setBorder(BorderFactory.createEmptyBorder());
		CustomerPanelSection_Menu_Add_Button_1.setBackground(Color.WHITE);
		CustomerPanelSection_Menu_Add_Button_1.setBounds(204, 296, 81, 29);
		CustomerPanel_MenuPanel.add(CustomerPanelSection_Menu_Add_Button_1);
		CustomerPanelSection_Menu_Add_Button_2.setFont(new Font("SansSerif", Font.BOLD, 15));
		CustomerPanelSection_Menu_Add_Button_2.setFocusable(false);
		CustomerPanelSection_Menu_Add_Button_2.setBorder(BorderFactory.createEmptyBorder());
		CustomerPanelSection_Menu_Add_Button_2.setBackground(Color.WHITE);
		CustomerPanelSection_Menu_Add_Button_2.setBounds(500, 296, 81, 29);
		CustomerPanel_MenuPanel.add(CustomerPanelSection_Menu_Add_Button_2);
		CustomerPanelSection_Menu_Add_Button_3.setFont(new Font("SansSerif", Font.BOLD, 15));
		CustomerPanelSection_Menu_Add_Button_3.setFocusable(false);
		CustomerPanelSection_Menu_Add_Button_3.setBorder(BorderFactory.createEmptyBorder());
		CustomerPanelSection_Menu_Add_Button_3.setBackground(Color.WHITE);
		CustomerPanelSection_Menu_Add_Button_3.setBounds(795, 296, 81, 29);
		CustomerPanel_MenuPanel.add(CustomerPanelSection_Menu_Add_Button_3);
		CustomerPanelSection_Menu_Add_Button_4.setFont(new Font("SansSerif", Font.BOLD, 15));
		CustomerPanelSection_Menu_Add_Button_4.setFocusable(false);
		CustomerPanelSection_Menu_Add_Button_4.setBorder(BorderFactory.createEmptyBorder());
		CustomerPanelSection_Menu_Add_Button_4.setBackground(Color.WHITE);
		CustomerPanelSection_Menu_Add_Button_4.setBounds(204, 558, 81, 29);
		CustomerPanel_MenuPanel.add(CustomerPanelSection_Menu_Add_Button_4);
		CustomerPanelSection_Menu_Add_Button_5.setFont(new Font("SansSerif", Font.BOLD, 15));
		CustomerPanelSection_Menu_Add_Button_5.setFocusable(false);
		CustomerPanelSection_Menu_Add_Button_5.setBorder(BorderFactory.createEmptyBorder());
		CustomerPanelSection_Menu_Add_Button_5.setBackground(Color.WHITE);
		CustomerPanelSection_Menu_Add_Button_5.setBounds(500, 558, 81, 29);
		CustomerPanel_MenuPanel.add(CustomerPanelSection_Menu_Add_Button_5);
		CustomerPanelSection_Menu_Add_Button_6.setFont(new Font("SansSerif", Font.BOLD, 15));
		CustomerPanelSection_Menu_Add_Button_6.setFocusable(false);
		CustomerPanelSection_Menu_Add_Button_6.setBorder(BorderFactory.createEmptyBorder());
		CustomerPanelSection_Menu_Add_Button_6.setBackground(Color.WHITE);
		CustomerPanelSection_Menu_Add_Button_6.setBounds(795, 559, 81, 29);
		CustomerPanel_MenuPanel.add(CustomerPanelSection_Menu_Add_Button_6);
				

		JSeparator CustoemrPanelSection_Menu_Seperator = new JSeparator();
		CustoemrPanelSection_Menu_Seperator.setOrientation(SwingConstants.VERTICAL);
		CustoemrPanelSection_Menu_Seperator.setBackground(Color.LIGHT_GRAY);
		CustoemrPanelSection_Menu_Seperator.setBounds(920, 0, 2, 686);
		CustomerPanel_MenuPanel.add(CustoemrPanelSection_Menu_Seperator);
		
		JLabel CustomerPanelSection_Menu_Title_Side_Label = new JLabel("Lists Item");
		CustomerPanelSection_Menu_Title_Side_Label.setFont(new Font("SansSerif", Font.BOLD, 30));
		CustomerPanelSection_Menu_Title_Side_Label.setBounds(1022, 23, 144, 51);
		CustomerPanel_MenuPanel.add(CustomerPanelSection_Menu_Title_Side_Label);
		CustomerPanelSection_Menu_ConfirmLists_Button.addActionListener(e ->  {
		    try {
		        t = (DefaultTableModel)AdminPanelSection_Menu_ListsItems_Table.getModel();
		        int rowCount = t.getRowCount();
		        
		    	if(rowCount <= 0) {
		    		AllinOneErrorsWindow a = new AllinOneErrorsWindow("Invalid! No item lists!", "", "", "","");
		        	a.setLocationRelativeTo(null);
		        	a.setResizable(false);
		        	a.setVisible(true);
					throw new Exception("Invalid! No item lists!");
		    	}
		        
		    	List<String> recipeName = new ArrayList<>();
		        List<Integer> recipePrice = new ArrayList<>();
		        List<Integer> recipeQuantity = new ArrayList<>();
		       
		        for(int i = 0; i < rowCount; i++) {
		            String RecipeName = t.getValueAt(i, 0).toString();
		            int RecipePrice = Integer.parseInt(t.getValueAt(i, 1).toString());
		            int Quantity = Integer.parseInt(t.getValueAt(i, 2).toString());
		            
		            System.out.println("Recipe Name: " + RecipeName);
		            System.out.println("Recipe Price: " + RecipePrice);
		            System.out.println("Quantity: " + Quantity);
		            
		            recipeName.add(RecipeName);
		            recipePrice.add(RecipePrice);
		            recipeQuantity.add(Quantity);    
		        }
		        
		        int totalPrice = 0;
		        for (int i = 0; i < recipePrice.size(); i++) {
		            int price = recipePrice.get(i);
		            int quantity = recipeQuantity.get(i);
		            totalPrice += price * quantity;
		        }

		        if (addNewBalance < totalPrice) {
		        	AllinOneErrorsWindow a = new AllinOneErrorsWindow("Insufficient balance!", "", "");
		        	a.setLocationRelativeTo(null);
		        	a.setResizable(false);
		        	a.setVisible(true);
		            throw new Exception("Insufficient balance!");
		        } else {
		            	
		            	AllinOneErrorsWindow a = new AllinOneErrorsWindow(recipeName,recipePrice, recipeQuantity, addNewBalance);
		            	a.setLocationRelativeTo(null);
		            	a.setResizable(false);
		            	a.setVisible(true);
		            	
		            	
		            	int newBal = addNewBalance -= totalPrice; 	
		            	CustomerPanel_Balance_CurrentBalance_TextField.setText(String.valueOf(newBal));
		            	CustomerPanelSection_Menu_YourBalanceAmount__TItle_Label.setText("PHP " +String.valueOf(newBal));    
		            	
		            	Database.setItemLists(recipeName, recipePrice, recipeQuantity, date.format(formatDate), time.format(formatTime));
		            	t.setRowCount(0);
		            }
		    } catch(Exception err) {
		        err.printStackTrace();
		    }
		});

		
		CustomerPanelSection_Menu_ConfirmLists_Button.setFont(new Font("SansSerif", Font.BOLD, 15));
		CustomerPanelSection_Menu_ConfirmLists_Button.setFocusable(false);
		CustomerPanelSection_Menu_ConfirmLists_Button.setBorder(BorderFactory.createEmptyBorder());
		CustomerPanelSection_Menu_ConfirmLists_Button.setBackground(Color.WHITE);
		CustomerPanelSection_Menu_ConfirmLists_Button.setBounds(952, 573, 126, 29);
		CustomerPanel_MenuPanel.add(CustomerPanelSection_Menu_ConfirmLists_Button);
	
		
		CustomerPanelSection_Menu_ListsItem_Remove_Button.addActionListener(e -> {
			t = (DefaultTableModel)AdminPanelSection_Menu_ListsItems_Table.getModel();
			int selectedRow = AdminPanelSection_Menu_ListsItems_Table.getSelectedRow();
			
			try {
				if(selectedRow >= 0) {
					t.removeRow(selectedRow);
				}
				else {
					AllinOneErrorsWindow a = new AllinOneErrorsWindow("Please select a row to remove!", "a","b","c","d","e","f");
					a.setVisible(true);
					a.setLocationRelativeTo(null);
					a.setResizable(false);
					throw new Exception("Please select a row to delete!");
				}
				
			}catch(Exception err) {
				err.printStackTrace();
			}
		});
		
		CustomerPanelSection_Menu_ListsItem_Remove_Button.setFont(new Font("SansSerif", Font.BOLD, 15));
		CustomerPanelSection_Menu_ListsItem_Remove_Button.setFocusable(false);
		CustomerPanelSection_Menu_ListsItem_Remove_Button.setBorder(BorderFactory.createEmptyBorder());
		CustomerPanelSection_Menu_ListsItem_Remove_Button.setBackground(Color.WHITE);
		CustomerPanelSection_Menu_ListsItem_Remove_Button.setBounds(1103, 573, 126, 29);
		CustomerPanel_MenuPanel.add(CustomerPanelSection_Menu_ListsItem_Remove_Button);
		
		
		// Quantity Labels
		AdminPanelSection_Menu_Quantity_Label_1.setFont(new Font("SansSerif", Font.BOLD, 12));
		AdminPanelSection_Menu_Quantity_Label_1.setBounds(88, 301, 27, 23);
		CustomerPanel_MenuPanel.add(AdminPanelSection_Menu_Quantity_Label_1);
		AdminPanelSection_Menu_Quantity_Label_2.setFont(new Font("SansSerif", Font.BOLD, 12));
		AdminPanelSection_Menu_Quantity_Label_2.setBounds(382, 301, 27, 23);
		CustomerPanel_MenuPanel.add(AdminPanelSection_Menu_Quantity_Label_2);
		AdminPanelSection_Menu_Quantity_Label_3.setFont(new Font("SansSerif", Font.BOLD, 12));
		AdminPanelSection_Menu_Quantity_Label_3.setBounds(679, 301, 27, 23);
		CustomerPanel_MenuPanel.add(AdminPanelSection_Menu_Quantity_Label_3);
		AdminPanelSection_Menu_Quantity_Label_4.setFont(new Font("SansSerif", Font.BOLD, 12));
		AdminPanelSection_Menu_Quantity_Label_4.setBounds(88, 563, 27, 23);
		CustomerPanel_MenuPanel.add(AdminPanelSection_Menu_Quantity_Label_4);
		AdminPanelSection_Menu_Quantity_Label_5.setFont(new Font("SansSerif", Font.BOLD, 12));
		AdminPanelSection_Menu_Quantity_Label_5.setBounds(382, 561, 27, 23);		
		CustomerPanel_MenuPanel.add(AdminPanelSection_Menu_Quantity_Label_5);
		AdminPanelSection_Menu_Quantity_Label_6.setFont(new Font("SansSerif", Font.BOLD, 12));
		AdminPanelSection_Menu_Quantity_Label_6.setBounds(679, 563, 27, 23);	
		CustomerPanel_MenuPanel.add(AdminPanelSection_Menu_Quantity_Label_6);	
		
		
		// Quantity Fields
		AdminPanelSection_Menu_Quantity_TextField_1.setBounds(124, 299, 70, 26);
		AdminPanelSection_Menu_Quantity_TextField_1.setColumns(10);
		CustomerPanel_MenuPanel.add(AdminPanelSection_Menu_Quantity_TextField_1);		
		AdminPanelSection_Menu_Quantity_TextField_2.setColumns(10);
		AdminPanelSection_Menu_Quantity_TextField_2.setBounds(418, 299, 70, 26);
		CustomerPanel_MenuPanel.add(AdminPanelSection_Menu_Quantity_TextField_2);		
		AdminPanelSection_Menu_Quantity_TextField_3.setColumns(10);
		AdminPanelSection_Menu_Quantity_TextField_3.setBounds(715, 299, 70, 26);		
		CustomerPanel_MenuPanel.add(AdminPanelSection_Menu_Quantity_TextField_3);		
		AdminPanelSection_Menu_Quantity_TextField_4.setColumns(10);
		AdminPanelSection_Menu_Quantity_TextField_4.setBounds(124, 561, 70, 26);
		CustomerPanel_MenuPanel.add(AdminPanelSection_Menu_Quantity_TextField_4);		
		AdminPanelSection_Menu_Quantity_TextField_5.setColumns(10);
		AdminPanelSection_Menu_Quantity_TextField_5.setBounds(418, 559, 70, 26);		
		CustomerPanel_MenuPanel.add(AdminPanelSection_Menu_Quantity_TextField_5);		
		AdminPanelSection_Menu_Quantity_TextField_6.setColumns(10);
		AdminPanelSection_Menu_Quantity_TextField_6.setBounds(715, 561, 70, 26);	
		CustomerPanel_MenuPanel.add(AdminPanelSection_Menu_Quantity_TextField_6);
		
		
		AdminPanelSection_Menu_ListsItem_ScrollPane.setBounds(952, 94, 277, 403);
		CustomerPanel_MenuPanel.add(AdminPanelSection_Menu_ListsItem_ScrollPane);
		AdminPanelSection_Menu_ListsItems_Table.setModel(new DefaultTableModel(
			new Object[][] {
			},
			new String[] {
				"Name", "Price", "Quantity"
			}
		));
		AdminPanelSection_Menu_ListsItem_ScrollPane.setViewportView(AdminPanelSection_Menu_ListsItems_Table);
		CustomerPanelSection_Menu_ListsItem_YourBalance_Title_Label.setFont(new Font("SansSerif", Font.BOLD, 20));
		CustomerPanelSection_Menu_ListsItem_YourBalance_Title_Label.setBounds(968, 520, 135, 29);
		
		CustomerPanel_MenuPanel.add(CustomerPanelSection_Menu_ListsItem_YourBalance_Title_Label);
		CustomerPanelSection_Menu_YourBalanceAmount__TItle_Label.setFont(new Font("SansSerif", Font.BOLD, 20));
		CustomerPanelSection_Menu_YourBalanceAmount__TItle_Label.setBounds(1113, 520, 101, 29);
		
		CustomerPanel_MenuPanel.add(CustomerPanelSection_Menu_YourBalanceAmount__TItle_Label);
		
		JPanel CustomerPanel_BalancePanel = new JPanel();
		tabbedPane.addTab("New tab", null, CustomerPanel_BalancePanel, null);
		CustomerPanel_BalancePanel.setLayout(null);
		
		JLabel CustomerPanel_Balance_CurrentBalance_Label = new JLabel("Current Balance:");
		CustomerPanel_Balance_CurrentBalance_Label.setFont(new Font("SansSerif", Font.BOLD, 30));
		CustomerPanel_Balance_CurrentBalance_Label.setBounds(396, 214, 253, 58);
		CustomerPanel_BalancePanel.add(CustomerPanel_Balance_CurrentBalance_Label);
		
		CustomerPanel_Balance_CurrentBalance_TextField = new JTextField();
		CustomerPanel_Balance_CurrentBalance_TextField.setEditable(false);
		CustomerPanel_Balance_CurrentBalance_TextField.setColumns(10);
		CustomerPanel_Balance_CurrentBalance_TextField.setBounds(669, 220, 221, 44);
		CustomerPanel_BalancePanel.add(CustomerPanel_Balance_CurrentBalance_TextField);
		
		CustomerPanelSection_Balance_Addbbalance_Button.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(e.getSource() == CustomerPanelSection_Balance_Addbbalance_Button) {
					AddBalancePanelSection addBal = new AddBalancePanelSection();
					addBal.setVisible(true);
					addBal.setLocationRelativeTo(null);
					addBal.setResizable(false);
				}
			}
		});
		
		CustomerPanelSection_Balance_Addbbalance_Button.setFont(new Font("SansSerif", Font.BOLD, 15));
		CustomerPanelSection_Balance_Addbbalance_Button.setFocusable(false);
		CustomerPanelSection_Balance_Addbbalance_Button.setBorder(BorderFactory.createEmptyBorder());
		CustomerPanelSection_Balance_Addbbalance_Button.setBackground(new Color(255,255,255));
		CustomerPanelSection_Balance_Addbbalance_Button.setBounds(498, 308, 359, 50);
		CustomerPanel_BalancePanel.add(CustomerPanelSection_Balance_Addbbalance_Button);
		CustomerPanelSection_Balance_Title_Label.setFont(new Font("SansSerif", Font.BOLD, 30));
		CustomerPanelSection_Balance_Title_Label.setBounds(517, 43, 253, 51);
		
		CustomerPanel_BalancePanel.add(CustomerPanelSection_Balance_Title_Label);
		
		for(JButton b : AllButtons) {
			
			b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
			
			b.addMouseListener(new MouseAdapter() {
				@Override
				public void mouseEntered(MouseEvent e) {
					if(e.getSource() == b) {
						b.setBackground(new Color(192,192,192));
					}
				}
			});
			b.addMouseListener(new MouseAdapter() {
				@Override
				public void mouseExited(MouseEvent e) {
					if(e.getSource() == b) {
						b.setBackground(new Color(255,255,255));
					}
				}
			});
		}
		
		JPanel CustomerPanel_AccountPanel = new JPanel();
		tabbedPane.addTab("New tab", null, CustomerPanel_AccountPanel, null);
		CustomerPanel_AccountPanel.setLayout(null);
		
		JLabel CustomerPanelSection_Account_FirstName_Label = new JLabel("First Name*");
		CustomerPanelSection_Account_FirstName_Label.setFont(new Font("SansSerif", Font.BOLD, 30));
		CustomerPanelSection_Account_FirstName_Label.setBounds(113, 183, 170, 35);
		CustomerPanel_AccountPanel.add(CustomerPanelSection_Account_FirstName_Label);
		
		CustomerPanelSection_Account_FirstName_TextField.setColumns(10);
		CustomerPanelSection_Account_FirstName_TextField.setBounds(313, 174, 286, 44);
		CustomerPanelSection_Account_FirstName_TextField.setBorder(BorderFactory.createEmptyBorder(6,6,6,6));
		CustomerPanel_AccountPanel.add(CustomerPanelSection_Account_FirstName_TextField);
		
		JButton CustomerPanelSection_Account_SaveChanges_Button = new JButton("Save Changes");
		
		CustomerPanelSection_Account_SaveChanges_Button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		CustomerPanelSection_Account_SaveChanges_Button.setFocusable(false);
		CustomerPanelSection_Account_SaveChanges_Button.setBorder(BorderFactory.createEmptyBorder());
		
		CustomerPanelSection_Account_SaveChanges_Button.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				if(e.getSource() == CustomerPanelSection_Account_SaveChanges_Button) {
					CustomerPanelSection_Account_SaveChanges_Button.setBackground(new Color(192,192,192));
				}
			}
		});
		
		CustomerPanelSection_Account_SaveChanges_Button.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseExited(MouseEvent e) {
				if(e.getSource() == CustomerPanelSection_Account_SaveChanges_Button) {
					CustomerPanelSection_Account_SaveChanges_Button.setBackground(new Color(255,255,255));
				}
			}
		});			
		CustomerPanelSection_Account_SaveChanges_Button.addActionListener(e -> {
			 boolean isTheSame = fname.equals(CustomerPanelSection_Account_FirstName_TextField.getText()) && lname.equals(CustomerPanelSection_Account_LastName_TextField.getText())
		  			   && email.equals(CustomerPanelSection_Account_Email_TextField.getText()) && password.equals(CustomerPanelSection_Account_Password_TextField.getText());

					try {
						  if(isTheSame) {
							  AllinOneErrorsWindow a = new AllinOneErrorsWindow("Invalid Changes!","a","b","c","d","e");
							  a.setVisible(true);
							  a.setLocationRelativeTo(null);
							  a.setResizable(false);
							  throw new Exception("Cridentials must be change at least only once!");  
						  }
						  else {
							  Database.UpdateUserCridentials(CustomerPanelSection_Account_FirstName_TextField.getText(), CustomerPanelSection_Account_LastName_TextField.getText(), 
									  						 CustomerPanelSection_Account_Email_TextField.getText(),  CustomerPanelSection_Account_Password_TextField.getText(),
									  						 CustomerPanelSection_Account_Recoverycode_TextField.getText());
							  AllinOneErrorsWindow a = new AllinOneErrorsWindow("Sucessfully Updated!","a","b","c","d","e");
							  a.setVisible(true);
							  a.setLocationRelativeTo(null);
							  a.setResizable(false);
						  }
					}catch(Exception err) {
						  err.printStackTrace();
					}
		});
		
		CustomerPanelSection_Account_SaveChanges_Button.setFont(new Font("SansSerif", Font.BOLD, 15));
		CustomerPanelSection_Account_SaveChanges_Button.setFocusable(false);
		CustomerPanelSection_Account_SaveChanges_Button.setBorder(BorderFactory.createEmptyBorder());
		CustomerPanelSection_Account_SaveChanges_Button.setBackground(Color.WHITE);
		CustomerPanelSection_Account_SaveChanges_Button.setBounds(419, 477, 649, 52);
		CustomerPanel_AccountPanel.add(CustomerPanelSection_Account_SaveChanges_Button);
		
		JLabel CustomerPanelSection_Account_LastName_Label = new JLabel("Last name*");
		CustomerPanelSection_Account_LastName_Label.setFont(new Font("SansSerif", Font.BOLD, 30));
		CustomerPanelSection_Account_LastName_Label.setBounds(657, 170, 170, 35);
		CustomerPanel_AccountPanel.add(CustomerPanelSection_Account_LastName_Label);
		
		JLabel CustomerPanelSection_Account_Email_Label = new JLabel("Email*");
		CustomerPanelSection_Account_Email_Label.setFont(new Font("SansSerif", Font.BOLD, 30));
		CustomerPanelSection_Account_Email_Label.setBounds(137, 288, 105, 35);
		CustomerPanel_AccountPanel.add(CustomerPanelSection_Account_Email_Label);
		
		JLabel CustomerPanelSection_Account_Password_Label = new JLabel("Password*");
		CustomerPanelSection_Account_Password_Label.setFont(new Font("SansSerif", Font.BOLD, 30));
		CustomerPanelSection_Account_Password_Label.setBounds(657, 288, 170, 35);
		CustomerPanel_AccountPanel.add(CustomerPanelSection_Account_Password_Label);
		
		JLabel CustomerPanelSection_Account_Recoverycode_Label = new JLabel("Recoverycode*");
		CustomerPanelSection_Account_Recoverycode_Label.setFont(new Font("SansSerif", Font.BOLD, 30));
		CustomerPanelSection_Account_Recoverycode_Label.setBounds(68, 386, 224, 35);
		CustomerPanel_AccountPanel.add(CustomerPanelSection_Account_Recoverycode_Label);
		
		CustomerPanelSection_Account_LastName_TextField.setColumns(10);
		CustomerPanelSection_Account_LastName_TextField.setBounds(850, 174, 286, 44);
		CustomerPanelSection_Account_LastName_TextField.setBorder(BorderFactory.createEmptyBorder(6,6,6,6));
		CustomerPanel_AccountPanel.add(CustomerPanelSection_Account_LastName_TextField);
		
		CustomerPanelSection_Account_Email_TextField.setColumns(10);
		CustomerPanelSection_Account_Email_TextField.setBounds(313, 288, 286, 44);
		CustomerPanelSection_Account_Email_TextField.setBorder(BorderFactory.createEmptyBorder(6,6,6,6));
		CustomerPanel_AccountPanel.add(CustomerPanelSection_Account_Email_TextField);
		
		CustomerPanelSection_Account_Password_TextField.setColumns(10);
		CustomerPanelSection_Account_Password_TextField.setBounds(850, 279, 286, 44);
		CustomerPanelSection_Account_Password_TextField.setBorder(BorderFactory.createEmptyBorder(6,6,6,6));
		CustomerPanel_AccountPanel.add(CustomerPanelSection_Account_Password_TextField);
		
		CustomerPanelSection_Account_Recoverycode_TextField.setColumns(10);
		CustomerPanelSection_Account_Recoverycode_TextField.setBounds(313, 386, 804, 44);
		CustomerPanelSection_Account_Recoverycode_TextField.setEditable(false);
		CustomerPanel_AccountPanel.add(CustomerPanelSection_Account_Recoverycode_TextField);
		CustomerPanelSection_Account_Title_Label.setFont(new Font("SansSerif", Font.BOLD, 30));
		CustomerPanelSection_Account_Title_Label.setBounds(460, 39, 307, 51);
		
		CustomerPanel_AccountPanel.add(CustomerPanelSection_Account_Title_Label);
		
		theader.setFont(new Font("SansSerif", Font.BOLD, 15));
		DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
		centerRenderer.setHorizontalAlignment(JLabel.CENTER);
		for (int i = 0; i < AdminPanelSection_Menu_ListsItems_Table.getColumnCount(); i++){
			AdminPanelSection_Menu_ListsItems_Table.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
		}
		
		// LogoutButton that will directly go to the LoginSection
		JButton CustomerPanel_LogoutBtn = new JButton("< Logout");
		CustomerPanel_LogoutBtn.setFont(new Font("SansSerif", Font.PLAIN, 25));
		CustomerPanel_LogoutBtn.setBounds(58, 611, 136, 41);
		CustomerPanel_LogoutBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		CustomerPanel_LogoutBtn.setBackground(new Color(255,255,255));
		CustomerPanel_LogoutBtn.setBorder(BorderFactory.createEmptyBorder());
		CustomerPanel_LogoutBtn.setFocusable(false);
			
		CustomerPanel_LogoutBtn.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				if(e.getSource() == CustomerPanel_LogoutBtn) {
					CustomerPanel_LogoutBtn.setBackground(new Color(192,192,192));
				}
			}
		});	
		CustomerPanel_LogoutBtn.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseExited(MouseEvent e) {
				if(e.getSource() == CustomerPanel_LogoutBtn) {
					CustomerPanel_LogoutBtn.setBackground(new Color(255,255,255));
				}
			}
		});
		CustomerPanel_LogoutBtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(e.getSource() == CustomerPanel_LogoutBtn) {
					LoginSection login = new LoginSection("Customer");
					login.setVisible(true);
					login.setResizable(false);
					login.setLocationRelativeTo(null);
					dispose();
				}
			}
		});
		contentPane.add(CustomerPanel_LogoutBtn);
		
		JLabel CustomerPanel_CatagoryTitle = new JLabel("Customer");
		CustomerPanel_CatagoryTitle.setForeground(Color.WHITE);
		CustomerPanel_CatagoryTitle.setFont(new Font("SansSerif", Font.PLAIN, 35));
		CustomerPanel_CatagoryTitle.setBounds(53, 22, 180, 52);
		contentPane.add(CustomerPanel_CatagoryTitle);
		
	}
	
	public static void getNewBalance(int newBalance) {
		addNewBalance += newBalance;
		System.out.println(newBalance);
		System.out.println(addNewBalance);
		CustomerPanel_Balance_CurrentBalance_TextField.setText("PHP " +String.valueOf(addNewBalance));
		CustomerPanelSection_Menu_YourBalanceAmount__TItle_Label.setText("PHP " + String.valueOf(addNewBalance));
	}
	
	public void getRecipesFromDatabase() {
		 try (Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/createanaccount", "root", "lesterandig17@gmail.com")) {
	            try (PreparedStatement p = con.prepareStatement("SELECT * FROM images LIMIT 6")) {
	                ResultSet rs = p.executeQuery();
	                int row = 0;
	                while (rs.next() && row < RecipeImageLabels.length) {
	                    String RecipeName = rs.getString("RecipeName");
	                    int RecipePrice = rs.getInt("RecipePrice");
	                    byte[] imageData = rs.getBytes("imageData");
	                    
	                    ImageIcon newIcon = new ImageIcon(imageData);
	                    
	                    RecipeNameLabels[row].setText(RecipeName);
	                    RecipePriceLabels[row].setText(String.valueOf(RecipePrice));
	                    RecipeImageLabels[row].setIcon(newIcon);
	                    row++;
	                          
	                }
	                rs.close();
	                p.close();
	            }
		  } catch (Exception e) {e.printStackTrace();}
	}
	
	public void addActionListenersToAddButtons() {
	    for (int i = 0; i < RecipeButtons.length; i++) {
	        int index = i;
	        RecipeButtons[i].addActionListener(e -> {
	        	
	            try {
	            	
	                String quantityText = QuantityTextFields[index].getText();
	                if (quantityText.matches("\\d+\\.\\d+") || quantityText.isEmpty()) {
	                    AllinOneErrorsWindow a = new AllinOneErrorsWindow("Invalid Quantity!", "");
	                    a.setVisible(true);
	                    a.setLocationRelativeTo(null);
	                    a.setResizable(false);
	                    throw new NumberFormatException("Quantity must be an integer!");
	                }
	                
	                int intQuantity = Integer.parseInt(quantityText);
	                if (intQuantity <= 0) {
	                    AllinOneErrorsWindow a = new AllinOneErrorsWindow("Quantity must be a positive integer!");
	                    a.setVisible(true);
	                    a.setLocationRelativeTo(null);
	                    a.setResizable(false);
	                    throw new NumberFormatException("Quantity must be a positive integer!");
	                }
	                
	                try {
	                	
	                	if(RecipeNameLabels[index].getText().equals("Null") || RecipePriceLabels[index].getText().equals("0")) {
	                		AllinOneErrorsWindow a = new AllinOneErrorsWindow("Invalid!", "a","b","c","d","e","f","g");
	                		a.setVisible(true);
	                		a.setLocationRelativeTo(null);
	                		a.setResizable(false);
	                		throw new Exception("Invalid!");
	                	}
	                	
	                	t = (DefaultTableModel) AdminPanelSection_Menu_ListsItems_Table.getModel();
	                	String recipeName = RecipeNameLabels[index].getText();
	                	int recipePrice = Integer.parseInt(RecipePriceLabels[index].getText());
	                	t.addRow(new Object[]{recipeName, recipePrice, intQuantity});
	                	QuantityTextFields[index].setText("");	     
	                	
	                }catch(Exception error) {
	                	error.printStackTrace();
	                }
	            } catch (NumberFormatException err) {
	                err.printStackTrace();
	            }
	        });
	    }
	}

	public static void getCustomerUsersInfo(String FirstName, String LastName,String Email, String Password, String RecoveryCode) {
		
		  CustomerPanelSection_Account_FirstName_TextField.setText(FirstName);
		  CustomerPanelSection_Account_LastName_TextField.setText(LastName);
		  CustomerPanelSection_Account_Email_TextField.setText(Email);
		  CustomerPanelSection_Account_Password_TextField.setText(Password); 
		  CustomerPanelSection_Account_Recoverycode_TextField.setText(RecoveryCode);
		  
		  fname = FirstName;
		  lname = LastName;
		  email = Email;
		  password = Password;
		  recoverycode = RecoveryCode;
	}
}
