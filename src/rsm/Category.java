package rsm;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JComboBox;
import java.awt.Color;
import java.awt.Cursor;

import javax.swing.JLabel;
import java.awt.Font;

import javax.swing.BorderFactory;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.ActionEvent;


public class Category extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	JComboBox<String> catagoryLists = new JComboBox<>();

	
	public Category() {
		setTitle("Restaurant Management System");
		setResizable(false);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JPanel panel = new JPanel();
		panel.setBackground(Color.DARK_GRAY);
		panel.setBounds(0, 0, 436, 263);
		contentPane.add(panel);
		panel.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("WELCOME");
		lblNewLabel.setFont(new Font("SansSerif", Font.PLAIN, 30));
		lblNewLabel.setForeground(new Color(255, 255, 255));
		lblNewLabel.setBounds(141, 10, 164, 78);
		panel.add(lblNewLabel);
		catagoryLists.setBackground(Color.WHITE);
		
		catagoryLists.setFont(new Font("SansSerif", Font.PLAIN, 20));
		catagoryLists.setModel(new DefaultComboBoxModel(new String[] {"Select Catagory", "Admin", "Customer"}));
		catagoryLists.setBounds(103, 106, 232, 32);
		catagoryLists.setBorder(BorderFactory.createEmptyBorder());
		catagoryLists.setFocusable(false);
		panel.add(catagoryLists);
		
		JButton CatagoryBtn = new JButton("Submit");
		CatagoryBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		CatagoryBtn.setBorder(BorderFactory.createEmptyBorder());
		CatagoryBtn.setBackground(new Color(255,255,255));
		CatagoryBtn.setFocusable(false);
		
		CatagoryBtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(e.getSource() == CatagoryBtn && (String)catagoryLists.getSelectedItem() == "Select Catagory"){
					AllinOneErrorsWindow error = new AllinOneErrorsWindow();
					error.setVisible(true);
					error.setLocationRelativeTo(null);
					error.setResizable(false);
				}
				else {
					LoginSection login = new LoginSection((String)catagoryLists.getSelectedItem());
					login.setVisible(true);
					login.setLocationRelativeTo(null);		
					dispose();
				}
			}
		});
		
		CatagoryBtn.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				if(e.getSource() == CatagoryBtn) {
					CatagoryBtn.setBackground(new Color(192,192,192));
				}
			}
			
			@Override
			public void mouseExited(MouseEvent e) {
				if(e.getSource() == CatagoryBtn) {
					CatagoryBtn.setBackground(new Color(255,255,255));
				}
			}
		});
		
		CatagoryBtn.setBounds(154, 161, 132, 32);
		panel.add(CatagoryBtn);

	}
}
