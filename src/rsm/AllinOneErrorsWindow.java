package rsm;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

public class AllinOneErrorsWindow extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	JButton CreateAnACcountErrorBtn = new JButton("OK");
	JLabel Error_Text_label = new JLabel("");
	
	// this constructor handle the Category class
	public AllinOneErrorsWindow() {
		
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 330, 136);
		contentPane = new JPanel();
		contentPane.setBackground(Color.DARK_GRAY);
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel errorText = new JLabel("Error Selected!");
		errorText.setForeground(Color.RED);
		errorText.setFont(new Font("SansSerif", Font.PLAIN, 20));
		errorText.setBounds(92, 10, 135, 37);
		contentPane.add(errorText);
		
		JButton CatagoryErrorBtn = new JButton("OK");
		CatagoryErrorBtn.setForeground(new Color(0, 0, 0));
		CatagoryErrorBtn.setBackground(new Color(255,255,255));
		
		CatagoryErrorBtn.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				if(e.getSource() == CatagoryErrorBtn) {
					CatagoryErrorBtn.setBackground(new Color(192,192,192));
					CatagoryErrorBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
				}
			}
			@Override
			public void mouseExited(MouseEvent e) {
				if(e.getSource() == CatagoryErrorBtn) {
					CatagoryErrorBtn.setBackground(new Color(255,255,255));
				}
			}
		});
		
		
		CatagoryErrorBtn.setFont(new Font("SansSerif", Font.PLAIN, 13));
		CatagoryErrorBtn.setBounds(120, 57, 85, 21);
		CatagoryErrorBtn.setBorder(BorderFactory.createEmptyBorder());
		CatagoryErrorBtn.setFocusable(false);
		CatagoryErrorBtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(e.getSource() == CatagoryErrorBtn){
					dispose();
				}
			}
		});
		
		contentPane.add(CatagoryErrorBtn);
	}
	
	// this constructor handle the CreateAnAccountSection class
	public AllinOneErrorsWindow(boolean isValidfirstName,
								boolean isValidlastName,
								boolean isValidEmail,
								boolean isValidPassword,
							    boolean isValidRecoveryCode,
							    boolean isPwordAndConfirmPwordMatch
							    ){

	    
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 295, 136);
		contentPane = new JPanel();
		contentPane.setBackground(Color.DARK_GRAY);
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		
		
		if(!isValidfirstName) {
			Error_Text_label.setBounds(60, 10, 168, 37);
			Error_Text_label.setText("Invalid First Name!");
			Error_Text_label.setForeground(Color.RED);
		}
		else if(!isValidlastName) {
			Error_Text_label.setBounds(60, 10, 168, 37);
			Error_Text_label.setText("Invalid Last Name!");
			Error_Text_label.setForeground(Color.RED);
		}
		else if(!isValidEmail) {
			Error_Text_label.setBounds(88, 10, 121, 37);	
			Error_Text_label.setText("Invalid Email!");
			Error_Text_label.setForeground(Color.RED);
			CreateAnACcountErrorBtn.setBounds(106, 57, 85, 21);
		}
		else if(!isValidPassword) {
			Error_Text_label.setBounds(69, 10, 158, 37);
			Error_Text_label.setText("Invalid Password!");
			Error_Text_label.setForeground(Color.RED);
		}
		else if(!isPwordAndConfirmPwordMatch) {
			Error_Text_label.setBounds(39, 10, 206, 37);
			Error_Text_label.setText("Invalid Confirm Password!");
			Error_Text_label.setForeground(Color.RED);
		}
		else if(!isValidRecoveryCode) {
			Error_Text_label.setBounds(39, 10, 206, 37);
			Error_Text_label.setText("Invalid Recovery Code!");
			Error_Text_label.setForeground(Color.RED);
		}
		else {
			Error_Text_label.setBounds(31, 10, 228, 37);  
			Error_Text_label.setText("Successfully Registered!");
			Error_Text_label.setForeground(Color.GREEN);
		}
		
		
		contentPane.setLayout(null);
		Error_Text_label.setBounds(39, 10, 206, 37);
		Error_Text_label.setFont(new Font("SansSerif", Font.PLAIN, 20));
		contentPane.add(Error_Text_label);
		CreateAnACcountErrorBtn.setBounds(103, 57, 85, 21);
		CreateAnACcountErrorBtn.setForeground(new Color(0, 0, 0));
		CreateAnACcountErrorBtn.setBackground(new Color(255,255,255));
		CreateAnACcountErrorBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		
		CreateAnACcountErrorBtn.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				if(e.getSource() == CreateAnACcountErrorBtn){
					CreateAnACcountErrorBtn.setBackground(new Color(192,192,192)); 
				}
			}
			
			@Override
			public void mouseExited(MouseEvent e){
				if(e.getSource() == CreateAnACcountErrorBtn) {
					CreateAnACcountErrorBtn.setBackground(new Color(255,255,255));
				}
			}
			
			@Override
			public void mouseClicked(MouseEvent e) {
				if(e.getSource() == CreateAnACcountErrorBtn){
					dispose();
				}				
			}
		});
		
		
		CreateAnACcountErrorBtn.setFont(new Font("SansSerif", Font.PLAIN, 13));
		CreateAnACcountErrorBtn.setBorder(BorderFactory.createEmptyBorder());
		CreateAnACcountErrorBtn.setFocusable(false);
		contentPane.add(CreateAnACcountErrorBtn);
	}

	// this constructor handle the ForgotPasswordSection class
	public AllinOneErrorsWindow(String errorTitle) {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 266, 136);
		contentPane = new JPanel();
		contentPane.setBackground(Color.DARK_GRAY);
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel forgotPasswordErrorTitle = new JLabel(errorTitle);
		forgotPasswordErrorTitle.setForeground(errorTitle.equals("Sucessfully Updated!") ? Color.GREEN : Color.RED);
		
		forgotPasswordErrorTitle.setFont(new Font("SansSerif", Font.PLAIN, 20));
		forgotPasswordErrorTitle.setBounds(63, 10, 139, 37);
		contentPane.add(forgotPasswordErrorTitle);
		
		JButton forgotPasswordErrorBtn = new JButton("OK");
		forgotPasswordErrorBtn.setForeground(new Color(0, 0, 0));
		forgotPasswordErrorBtn.setBackground(new Color(255,255,255));
	
		forgotPasswordErrorBtn.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				if(e.getSource() == forgotPasswordErrorBtn) {
					forgotPasswordErrorBtn.setBackground(new Color(192,192,192));
					forgotPasswordErrorBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
				}
			}
			@Override
			public void mouseExited(MouseEvent e) {
				if(e.getSource() == forgotPasswordErrorBtn) {
					forgotPasswordErrorBtn.setBackground(new Color(255,255,255));
				}
			}
		});
		
		
		forgotPasswordErrorBtn.setFont(new Font("SansSerif", Font.PLAIN, 13));
		forgotPasswordErrorBtn.setBounds(89, 57, 85, 21);
		forgotPasswordErrorBtn.setBorder(BorderFactory.createEmptyBorder());
		forgotPasswordErrorBtn.setFocusable(false);
		
		forgotPasswordErrorBtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(e.getSource() == forgotPasswordErrorBtn){
					dispose();
				}
			}
		});
		
		contentPane.add(forgotPasswordErrorBtn);
	} 
	
	// this constructor handles the LoginSection
    public AllinOneErrorsWindow(String a, String b, String c, String d) {
    	setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 266, 136);
        contentPane = new JPanel();
        contentPane.setBackground(Color.DARK_GRAY);
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null);
        	
        JLabel forgotPasswordErrorTitle = new JLabel("Invalid Cridentials!");
        forgotPasswordErrorTitle.setForeground(Color.RED);
        forgotPasswordErrorTitle.setFont(new Font("SansSerif", Font.PLAIN, 20));
        forgotPasswordErrorTitle.setBounds(45, 10, 165, 30);
        
        JButton forgotPasswordOk_Button = new JButton("OK");
        forgotPasswordOk_Button.setFont(new Font("SansSerif", Font.PLAIN, 13));
        forgotPasswordOk_Button.setBounds(88, 57, 85, 21);
        forgotPasswordOk_Button.setBorder(BorderFactory.createEmptyBorder());
        forgotPasswordOk_Button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        forgotPasswordOk_Button.setBackground(new Color(255,255,255));
        forgotPasswordOk_Button.setFocusable(false);

          
        forgotPasswordOk_Button.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				if(e.getSource() == forgotPasswordOk_Button) {
					forgotPasswordOk_Button.setBackground(new Color(192,192,192));
				}
			}
		});
        forgotPasswordOk_Button.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseExited(MouseEvent e) {
				if(e.getSource() == forgotPasswordOk_Button) {
					forgotPasswordOk_Button.setBackground(new Color(255,255,255));
				}
			}
		});
        forgotPasswordOk_Button.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (e.getSource() == forgotPasswordOk_Button) {
                    dispose();
                }
            }
        });

        contentPane.add(forgotPasswordErrorTitle);
        contentPane.add(forgotPasswordOk_Button);
    }	
	
	
	// this constructor handles the AdminPanelSection (1)
    public AllinOneErrorsWindow(String ImageName, byte[] ImageData, String Recipename, int price, int selected) {
    	setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 266, 136);
        contentPane = new JPanel();
        contentPane.setBackground(Color.DARK_GRAY);
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null);
        
        JLabel forgotPasswordErrorTitle = new JLabel();
        forgotPasswordErrorTitle.setFont(new Font("SansSerif", Font.PLAIN, 20));
        forgotPasswordErrorTitle.setBounds(26, 10, 216, 30);
        
        JButton forgotPasswordOk_Button = new JButton("OK");
        forgotPasswordOk_Button.setFont(new Font("SansSerif", Font.PLAIN, 13));
        forgotPasswordOk_Button.setBounds(88, 57, 85, 21);
        forgotPasswordOk_Button.setBorder(BorderFactory.createEmptyBorder());
        forgotPasswordOk_Button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        forgotPasswordOk_Button.setBackground(new Color(255,255,255));
        forgotPasswordOk_Button.setFocusable(false);

        forgotPasswordErrorTitle.setText("Successfully deployed!");
        forgotPasswordErrorTitle.setForeground(Color.GREEN);
          
        forgotPasswordOk_Button.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				if(e.getSource() == forgotPasswordOk_Button) {
					forgotPasswordOk_Button.setBackground(new Color(192,192,192));
				}
			}
		});
        forgotPasswordOk_Button.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseExited(MouseEvent e) {
				if(e.getSource() == forgotPasswordOk_Button) {
					forgotPasswordOk_Button.setBackground(new Color(255,255,255));
				}
			}
		});
        forgotPasswordOk_Button.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (e.getSource() == forgotPasswordOk_Button) {
                    dispose();
                }
            }
        });

        contentPane.add(forgotPasswordErrorTitle);
        contentPane.add(forgotPasswordOk_Button);
    }	
    
    
	// this constructor handles the AdminPanelSection (2)
    public AllinOneErrorsWindow(String Title, String a, String b, String c, String d, String e, String f) {
    	setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    	JLabel forgotPasswordErrorTitle = new JLabel(Title);
    	JButton forgotPasswordOk_Button = new JButton("OK");
    	
    	if(Title.equals("Fields must not be empty!")) {
    		forgotPasswordErrorTitle.setBounds(21, 10, 250, 30);
    		forgotPasswordOk_Button.setBounds(98, 56, 85, 21);
    		setBounds(100, 100, 290, 136);     
    	}else if(Title.equals("Please select a row to remove!")) {
    		forgotPasswordErrorTitle.setBounds(28, 10, 280, 30);
    		forgotPasswordOk_Button.setBounds(129, 56, 85, 21);
    		setBounds(100, 100, 350, 136);    
    	}else if(Title.equals("Please select a row to delete!")) {
    		forgotPasswordErrorTitle.setBounds(28, 10, 280, 30);
    		forgotPasswordOk_Button.setBounds(120, 56, 85, 21);
    		setBounds(100, 100, 333, 136);       		
    	}else if(Title.equals("Please select a row to update!")) {
    		forgotPasswordErrorTitle.setBounds(28, 10, 280, 30);
    		forgotPasswordOk_Button.setBounds(124, 56, 85, 21);
    		setBounds(100, 100, 340, 136);    
    	}else if(Title.equals("Invalid fields!")) {
    		forgotPasswordErrorTitle.setBounds(83, 10, 250, 30);
    		forgotPasswordOk_Button.setBounds(98, 56, 85, 21);
    		setBounds(100, 100, 290, 136);    
    	}
    	else {    		
    		forgotPasswordErrorTitle.setBounds(26, 10, 216, 30);
    		forgotPasswordOk_Button.setBounds(88, 57, 85, 21);
    		setBounds(100, 100, 266, 136);    		
    	}
        contentPane = new JPanel();
        contentPane.setBackground(Color.DARK_GRAY);
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null);
        
        forgotPasswordErrorTitle.setFont(new Font("SansSerif", Font.PLAIN, 20));     
        forgotPasswordOk_Button.setFont(new Font("SansSerif", Font.PLAIN, 13));
        forgotPasswordOk_Button.setBorder(BorderFactory.createEmptyBorder());
        forgotPasswordOk_Button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        forgotPasswordOk_Button.setBackground(new Color(255,255,255));
        forgotPasswordOk_Button.setFocusable(false);
        forgotPasswordErrorTitle.setForeground(Color.RED);
          
        forgotPasswordOk_Button.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				if(e.getSource() == forgotPasswordOk_Button) {
					forgotPasswordOk_Button.setBackground(new Color(192,192,192));
				}
			}
		});
        forgotPasswordOk_Button.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseExited(MouseEvent e) {
				if(e.getSource() == forgotPasswordOk_Button) {
					forgotPasswordOk_Button.setBackground(new Color(255,255,255));
				}
			}
		});
        forgotPasswordOk_Button.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (e.getSource() == forgotPasswordOk_Button) {
                    dispose();
                }
            }
        });

        contentPane.add(forgotPasswordErrorTitle);
        contentPane.add(forgotPasswordOk_Button);
    }
    
    
	// this constructor handles the CustomerPanelSection (Balance Field)
	public AllinOneErrorsWindow(String title, String a, String e, String f, String g) {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 270, 136);
        contentPane = new JPanel();
        contentPane.setBackground(Color.DARK_GRAY);
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null);
        
        JLabel forgotPasswordErrorTitle = new JLabel(title);
        forgotPasswordErrorTitle.setFont(new Font("SansSerif", Font.PLAIN, 20));
        forgotPasswordErrorTitle.setForeground(Color.RED);
        forgotPasswordErrorTitle.setBounds(36, 10, 210, 30);
        
        JButton forgotPasswordOk_Button = new JButton("OK");
        forgotPasswordOk_Button.setFont(new Font("SansSerif", Font.PLAIN, 13));
        forgotPasswordOk_Button.setBounds(87, 57, 85, 21);
        forgotPasswordOk_Button.setBorder(BorderFactory.createEmptyBorder());
        forgotPasswordOk_Button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        forgotPasswordOk_Button.setBackground(new Color(255,255,255));
        forgotPasswordOk_Button.setFocusable(false);   
   
        
        forgotPasswordOk_Button.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				if(e.getSource() == forgotPasswordOk_Button) {
					forgotPasswordOk_Button.setBackground(new Color(192,192,192));
				}
			}
		});
        forgotPasswordOk_Button.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseExited(MouseEvent e) {
				if(e.getSource() == forgotPasswordOk_Button) {
					forgotPasswordOk_Button.setBackground(new Color(255,255,255));
				}
			}
		});
          
        forgotPasswordOk_Button.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (e.getSource() == forgotPasswordOk_Button) {
                    dispose();
                }
            }
        });
        
        
      
        contentPane.add(forgotPasswordErrorTitle);
        contentPane.add(forgotPasswordOk_Button);
	}
    
	// this constructor handles the CustomerPanelSection (Balance Field)
	public AllinOneErrorsWindow(String title, String a, String e) {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 266, 136);
        contentPane = new JPanel();
        contentPane.setBackground(Color.DARK_GRAY);
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null);
        
        JLabel forgotPasswordErrorTitle = new JLabel(title);
        forgotPasswordErrorTitle.setFont(new Font("SansSerif", Font.PLAIN, 20));
        forgotPasswordErrorTitle.setForeground(Color.RED);
        forgotPasswordErrorTitle.setBounds(36, 10, 210, 30);
        
        JButton forgotPasswordOk_Button = new JButton("OK");
        forgotPasswordOk_Button.setFont(new Font("SansSerif", Font.PLAIN, 13));
        forgotPasswordOk_Button.setBounds(87, 57, 85, 21);
        forgotPasswordOk_Button.setBorder(BorderFactory.createEmptyBorder());
        forgotPasswordOk_Button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        forgotPasswordOk_Button.setFocusable(false);

        
        forgotPasswordOk_Button.setBackground(new Color(255,255,255));
        forgotPasswordOk_Button.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				if(e.getSource() == forgotPasswordOk_Button) {
					forgotPasswordOk_Button.setBackground(new Color(192,192,192));
				}
			}
		});
        forgotPasswordOk_Button.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseExited(MouseEvent e) {
				if(e.getSource() == forgotPasswordOk_Button) {
					forgotPasswordOk_Button.setBackground(new Color(255,255,255));
				}
			}
		});
          
        forgotPasswordOk_Button.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (e.getSource() == forgotPasswordOk_Button) {
                    dispose();
                }
            }
        });
        

        contentPane.add(forgotPasswordErrorTitle);
        contentPane.add(forgotPasswordOk_Button);
	}
    
	// this constructor handles the CustomerPanelSection (Quantity Fields)
	public AllinOneErrorsWindow(String getQuantity, String a) {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 266, 136);
        contentPane = new JPanel();
        contentPane.setBackground(Color.DARK_GRAY);
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null);
        
        JLabel forgotPasswordErrorTitle = new JLabel(getQuantity);
        forgotPasswordErrorTitle.setFont(new Font("SansSerif", Font.PLAIN, 20));
        forgotPasswordErrorTitle.setForeground(Color.RED);
        forgotPasswordErrorTitle.setBounds(59, 10, 156, 30);
        
        JButton forgotPasswordOk_Button = new JButton("OK");
        forgotPasswordOk_Button.setFont(new Font("SansSerif", Font.PLAIN, 13));
        forgotPasswordOk_Button.setBounds(87, 57, 85, 21);
        forgotPasswordOk_Button.setBorder(BorderFactory.createEmptyBorder());
        forgotPasswordOk_Button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        forgotPasswordOk_Button.setBackground(new Color(255,255,255));
        forgotPasswordOk_Button.setFocusable(false);

        
        forgotPasswordOk_Button.addMouseListener(new MouseAdapter() {
   			@Override
   			public void mouseEntered(MouseEvent e) {
   				if(e.getSource() == forgotPasswordOk_Button) {
   					forgotPasswordOk_Button.setBackground(new Color(192,192,192));
   				}
   			}
   		});
           forgotPasswordOk_Button.addMouseListener(new MouseAdapter() {
   			@Override
   			public void mouseExited(MouseEvent e) {
   				if(e.getSource() == forgotPasswordOk_Button) {
   					forgotPasswordOk_Button.setBackground(new Color(255,255,255));
   				}
   			}
   		});
             
          
        forgotPasswordOk_Button.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (e.getSource() == forgotPasswordOk_Button) {
                    dispose();
                }
            }
        });

        contentPane.add(forgotPasswordErrorTitle);
        contentPane.add(forgotPasswordOk_Button);
	}
	
	public AllinOneErrorsWindow(String title, String a, String b, String c, String d, String e, String f, String g) {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 266, 136);
        contentPane = new JPanel();
        contentPane.setBackground(Color.DARK_GRAY);
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null);
        
        JLabel forgotPasswordErrorTitle = new JLabel(title);
        forgotPasswordErrorTitle.setFont(new Font("SansSerif", Font.PLAIN, 20));
        forgotPasswordErrorTitle.setForeground(Color.RED);
        forgotPasswordErrorTitle.setBounds(97, 11, 72, 30);
        
        JButton forgotPasswordOk_Button = new JButton("OK");
        forgotPasswordOk_Button.setFont(new Font("SansSerif", Font.PLAIN, 13));
        forgotPasswordOk_Button.setBounds(87, 57, 85, 21);
        forgotPasswordOk_Button.setBorder(BorderFactory.createEmptyBorder());
        forgotPasswordOk_Button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        forgotPasswordOk_Button.setBackground(new Color(255,255,255));
        forgotPasswordOk_Button.setFocusable(false);

        
        forgotPasswordOk_Button.addMouseListener(new MouseAdapter() {
   			@Override
   			public void mouseEntered(MouseEvent e) {
   				if(e.getSource() == forgotPasswordOk_Button) {
   					forgotPasswordOk_Button.setBackground(new Color(192,192,192));
   				}
   			}
   		});
           forgotPasswordOk_Button.addMouseListener(new MouseAdapter() {
   			@Override
   			public void mouseExited(MouseEvent e) {
   				if(e.getSource() == forgotPasswordOk_Button) {
   					forgotPasswordOk_Button.setBackground(new Color(255,255,255));
   				}
   			}
   		});
             
          
        forgotPasswordOk_Button.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (e.getSource() == forgotPasswordOk_Button) {
                    dispose();
                }
            }
        });

        contentPane.add(forgotPasswordErrorTitle);
        contentPane.add(forgotPasswordOk_Button);
	}
	
	// this constructor handles the CustomerPanelSection (Updating new credentials)
		public AllinOneErrorsWindow(String title, String a, String e, String f, String g, String h) {
			setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	        setBounds(100, 100, 266, 136);
	        contentPane = new JPanel();
	        contentPane.setBackground(Color.DARK_GRAY);
	        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
	        setContentPane(contentPane);
	        contentPane.setLayout(null);
	        
	        JLabel forgotPasswordErrorTitle = new JLabel(title);
	        forgotPasswordErrorTitle.setFont(new Font("SansSerif", Font.PLAIN, 20));
	        forgotPasswordErrorTitle.setForeground(title.equals("Invalid Changes!") ? Color.RED : Color.GREEN);
	        forgotPasswordErrorTitle.setBounds(36, 10, 210, 30);
	        
	        JButton forgotPasswordOk_Button = new JButton("OK");
	        forgotPasswordOk_Button.setFont(new Font("SansSerif", Font.PLAIN, 13));
	        forgotPasswordOk_Button.setBounds(87, 57, 85, 21);
	        forgotPasswordOk_Button.setBorder(BorderFactory.createEmptyBorder());
	        forgotPasswordOk_Button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
	        forgotPasswordOk_Button.setFocusable(false);

	        
	        forgotPasswordOk_Button.setBackground(new Color(255,255,255));
	        forgotPasswordOk_Button.addMouseListener(new MouseAdapter() {
				@Override
				public void mouseEntered(MouseEvent e) {
					if(e.getSource() == forgotPasswordOk_Button) {
						forgotPasswordOk_Button.setBackground(new Color(192,192,192));
					}
				}
			});
	        forgotPasswordOk_Button.addMouseListener(new MouseAdapter() {
				@Override
				public void mouseExited(MouseEvent e) {
					if(e.getSource() == forgotPasswordOk_Button) {
						forgotPasswordOk_Button.setBackground(new Color(255,255,255));
					}
				}
			});
	          
	        forgotPasswordOk_Button.addActionListener(new ActionListener() {
	            public void actionPerformed(ActionEvent e) {
	                if (e.getSource() == forgotPasswordOk_Button) {
	                    dispose();
	                }
	            }
	        });
	        

	        contentPane.add(forgotPasswordErrorTitle);
	        contentPane.add(forgotPasswordOk_Button);
		}
		
		// this constructor handles the ReceiptPanelSection 
		public AllinOneErrorsWindow(List<String> recipeName, List<Integer> recipePrice, List<Integer> recipeQuantity, int AccBalance) {
			setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	        setBounds(100, 100, 293, 179);
	        contentPane = new JPanel();
	        contentPane.setBackground(Color.DARK_GRAY);
	        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
	        setContentPane(contentPane);
	        contentPane.setLayout(null);
	             
			JLabel forgotPasswordErrorTitle = new JLabel("Purchased sucessfully!");
		    forgotPasswordErrorTitle.setFont(new Font("SansSerif", Font.PLAIN, 20));
		    forgotPasswordErrorTitle.setForeground(Color.GREEN);
		    forgotPasswordErrorTitle.setBounds(41, 24, 210, 30);
		    contentPane.add(forgotPasswordErrorTitle);
	        
			JButton ShowReceiptButton = new JButton("Show Receipt");
			ShowReceiptButton.setFont(new Font("SansSerif", Font.PLAIN, 13));
			ShowReceiptButton.setBounds(148, 97, 101, 21);
			ShowReceiptButton.setBorder(BorderFactory.createEmptyBorder());
			ShowReceiptButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
			ShowReceiptButton.setBackground(new Color(255,255,255));
			ShowReceiptButton.setFocusable(false);
			contentPane.add(ShowReceiptButton);
			
			ShowReceiptButton.addMouseListener(new MouseAdapter() {
				@Override
				public void mouseEntered(MouseEvent e) {
					if(e.getSource() == ShowReceiptButton) {
						ShowReceiptButton.setBackground(new Color(192,192,192));
					}
				}
			});
			ShowReceiptButton.addMouseListener(new MouseAdapter() {
				@Override
				public void mouseExited(MouseEvent e) {
					if(e.getSource() == ShowReceiptButton) {
						ShowReceiptButton.setBackground(new Color(255,255,255));
					}
				}
			});
			
			ShowReceiptButton.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					if (e.getSource() == ShowReceiptButton) {
						ReceiptPanelSection r = new ReceiptPanelSection(recipeName, recipePrice, recipeQuantity, AccBalance);
						r.setResizable(false);
						r.setVisible(true);
						r.showReceipt();
						r.setLocationRelativeTo(null);
						dispose();
					}
				}
			});
				
			JButton CloseButton = new JButton("Close");
			CloseButton.setFont(new Font("SansSerif", Font.PLAIN, 13));
			CloseButton.setBounds(40, 97, 86, 21);
			CloseButton.setBorder(BorderFactory.createEmptyBorder());
			CloseButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
			CloseButton.setBackground(new Color(255,255,255));
			CloseButton.setFocusable(false);
			contentPane.add(CloseButton);
			
			CloseButton.addMouseListener(new MouseAdapter() {
				@Override
				public void mouseEntered(MouseEvent e) {
					if(e.getSource() == CloseButton) {
						CloseButton.setBackground(new Color(192,192,192));
					}
				}
			});
			CloseButton.addMouseListener(new MouseAdapter() {
				@Override
				public void mouseExited(MouseEvent e) {
					if(e.getSource() == CloseButton) {
						CloseButton.setBackground(new Color(255,255,255));
					}
				}
			});
			
			CloseButton.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					if (e.getSource() == CloseButton) {
						dispose();
					}
				}
			});
		    
		}
}
