package rsm;

//Libraries
import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import javax.swing.JProgressBar;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.ImageIcon;

public class ProgressBar extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	public JProgressBar progressBar;
	private JLabel loadingPercentage;
	JLabel ProgressBar_WaitLabel = new JLabel("Please wait...");
	private JLabel ProgressBarTitle;
	
	public ProgressBar() {
		
		setTitle("Restaurant Management System");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 758, 468);
		contentPane = new JPanel();
		contentPane.setForeground(new Color(255, 255, 255));
		contentPane.setBackground(Color.DARK_GRAY);
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		ProgressBar_WaitLabel.setBackground(new Color(240, 240, 240));
		ProgressBar_WaitLabel.setBounds(34, 385, 151, 33);
		ProgressBar_WaitLabel.setFont(new Font("SansSerif", Font.PLAIN, 25));
		ProgressBar_WaitLabel.setForeground(new Color(255, 255, 255));
		contentPane.add(ProgressBar_WaitLabel);
		
		loadingPercentage = new JLabel("");
		loadingPercentage.setBackground(new Color(255, 255, 255));
		loadingPercentage.setBounds(361, 385, 71, 33);
		loadingPercentage.setForeground(new Color(255, 255, 255));
		loadingPercentage.setFont(new Font("SansSerif", Font.PLAIN, 25));
		contentPane.add(loadingPercentage);
		
		progressBar = new JProgressBar();
		progressBar.setBackground(new Color(255, 255, 255));
		progressBar.setBounds(33, 420, 672, 4);
		progressBar.setForeground(new Color(238, 119, 0));
		progressBar.setBorder(BorderFactory.createEmptyBorder());
		contentPane.add(progressBar);
		
		ProgressBarTitle = new JLabel("");
		ProgressBarTitle.setIcon(new ImageIcon(ProgressBar.class.getResource("/imagess/Screenshot_2024-03-09_005119-removebg-preview (1).png")));
		ProgressBarTitle.setFont(new Font("SansSerif", Font.PLAIN, 30));
		ProgressBarTitle.setForeground(new Color(183, 91, 0));
		ProgressBarTitle.setBounds(152, 58, 392, 245);
		contentPane.add(ProgressBarTitle);
	}
	
	public void loadingPercent(int c) {
		loadingPercentage.setText(c + " %");
	}
}
