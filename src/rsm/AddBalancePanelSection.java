package rsm;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.JButton;
import java.awt.Color;
import java.awt.Cursor;

import javax.swing.BorderFactory;
import javax.swing.JTextField;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.ActionEvent;

public class AddBalancePanelSection extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private static JTextField AddBalancePanelSection_HowMuch_TextField;

	public AddBalancePanelSection() {
		setTitle("Restaurant Management System");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 524, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel AddBalancePanelSection_Title_Label = new JLabel("PHP Currency");
		AddBalancePanelSection_Title_Label.setFont(new Font("SansSerif", Font.BOLD, 30));
		AddBalancePanelSection_Title_Label.setBounds(155, 23, 210, 51);
		contentPane.add(AddBalancePanelSection_Title_Label);
		
		JLabel AddBalancePanelSection_HowMuch_Label = new JLabel("How much?:");
		AddBalancePanelSection_HowMuch_Label.setFont(new Font("SansSerif", Font.BOLD, 20));
		AddBalancePanelSection_HowMuch_Label.setBounds(78, 118, 128, 26);
		contentPane.add(AddBalancePanelSection_HowMuch_Label);
		
		AddBalancePanelSection_HowMuch_TextField = new JTextField();
		AddBalancePanelSection_HowMuch_TextField.setColumns(10);
		AddBalancePanelSection_HowMuch_TextField.setBounds(216, 118, 221, 29);
		AddBalancePanelSection_HowMuch_TextField.setBorder(BorderFactory.createEmptyBorder(6,6,6,6));
		contentPane.add(AddBalancePanelSection_HowMuch_TextField);
		
		JButton AddBalancePanelSection_Confirm_Button = new JButton("Confirm");
		AddBalancePanelSection_Confirm_Button.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(e.getSource() == AddBalancePanelSection_Confirm_Button) {
					try {	
						
					if(!AddBalancePanelSection_HowMuch_TextField.getText().isEmpty()) {
						int addBal = Integer.parseInt(AddBalancePanelSection_HowMuch_TextField.getText());
						if(addBal >= 1 && addBal <= 100000) {
							CustomerPanelSection.getNewBalance(addBal);
							System.out.println("New Balanced Added (STRING) " + AddBalancePanelSection_HowMuch_TextField.getText());
							System.out.println("New Balanced Added (INT) " + addBal);
							dispose();
						}
						else {
							throw new Exception("New Amount must be between 1 to 100,000");
						}
					}else {
						throw new Exception("Invalid amount!");
					}
				}catch(Exception err) {
					err.printStackTrace();
				}
			}
		}
	});
		
		AddBalancePanelSection_Confirm_Button.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				if(e.getSource() == AddBalancePanelSection_Confirm_Button) {
					AddBalancePanelSection_Confirm_Button.setBackground(new Color(192,192,192));
				}
			}
		});
		AddBalancePanelSection_Confirm_Button.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseExited(MouseEvent e) {
				if(e.getSource() == AddBalancePanelSection_Confirm_Button) {
					AddBalancePanelSection_Confirm_Button.setBackground(new Color(255,255,255));
				}
			}
		});
		
		AddBalancePanelSection_Confirm_Button.setFont(new Font("SansSerif", Font.BOLD, 15));
		AddBalancePanelSection_Confirm_Button.setFocusable(false);
		AddBalancePanelSection_Confirm_Button.setBorder(BorderFactory.createEmptyBorder());
		AddBalancePanelSection_Confirm_Button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		AddBalancePanelSection_Confirm_Button.setBackground(new Color(255,255,255));
		AddBalancePanelSection_Confirm_Button.setBounds(122, 198, 264, 29);
		contentPane.add(AddBalancePanelSection_Confirm_Button);
		
	}
	
	
	public static void getNewBalanceAfterPurchased(int newBalance) {
		AddBalancePanelSection_HowMuch_TextField.setText(String.valueOf(newBalance));
	}

}
