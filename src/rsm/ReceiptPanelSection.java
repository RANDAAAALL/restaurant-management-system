package rsm;

import java.awt.Color;
import java.awt.Font;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSeparator;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

public class ReceiptPanelSection extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private List<String> RecipeName;
    private List<Integer> RecipePrice;
    private List<Integer> RecipeQuantity;
    private int Balance;

    public ReceiptPanelSection(List<String> recipeName, List<Integer> recipePrice, List<Integer> recipeQuantity, int AccBalance) {
    	setTitle("Restaurant Management System");
        this.RecipeName = recipeName;
        this.RecipePrice = recipePrice;
        this.RecipeQuantity = recipeQuantity;
        this.Balance = AccBalance;
    }

    public void showReceipt() {
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setBounds(100, 100, 450, 700);
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

        setContentPane(contentPane);
        contentPane.setLayout(null);

        JLabel ReceiptPanelSection_Title_1 = new JLabel("Receipt");
        ReceiptPanelSection_Title_1.setFont(new Font("SansSerif", Font.BOLD, 30));
        ReceiptPanelSection_Title_1.setBounds(161, 10, 115, 51);
        contentPane.add(ReceiptPanelSection_Title_1);

        JSeparator separatorTitle = new JSeparator();
        separatorTitle.setBackground(new Color(0, 0, 0));
        separatorTitle.setForeground(new Color(160, 160, 160));
        separatorTitle.setBounds(32, 60, 359, 2);
        contentPane.add(separatorTitle);

        JLabel ReceiptPanelSection_Title_2 = new JLabel("Randall Restaurant");
        ReceiptPanelSection_Title_2.setFont(new Font("SansSerif", Font.BOLD, 20));
        ReceiptPanelSection_Title_2.setBounds(129, 89, 182, 51);
        contentPane.add(ReceiptPanelSection_Title_2);

        JLabel ReceiptPanelSection_ItemName_Title = new JLabel("Item");
        ReceiptPanelSection_ItemName_Title.setFont(new Font("SansSerif", Font.BOLD, 16));
        ReceiptPanelSection_ItemName_Title.setBounds(53, 179, 38, 26);
        contentPane.add(ReceiptPanelSection_ItemName_Title);

        JLabel ReceiptPanelSection_ItemPrice_Title = new JLabel("Price");
        ReceiptPanelSection_ItemPrice_Title.setFont(new Font("SansSerif", Font.BOLD, 16));
        ReceiptPanelSection_ItemPrice_Title.setBounds(190, 179, 50, 26);
        contentPane.add(ReceiptPanelSection_ItemPrice_Title);

        JLabel ReceiptPanelSection_ItemQuantity_Title = new JLabel("Quantity");
        ReceiptPanelSection_ItemQuantity_Title.setFont(new Font("SansSerif", Font.BOLD, 16));
        ReceiptPanelSection_ItemQuantity_Title.setBounds(305, 179, 65, 26);
        contentPane.add(ReceiptPanelSection_ItemQuantity_Title);

        JSeparator separator = new JSeparator();
        separator.setBackground(new Color(0, 0, 0));
        separator.setForeground(new Color(160, 160, 160));
        separator.setBounds(32, 215, 359, 2);
        contentPane.add(separator);

        for (int i = 0; i < RecipeName.size(); i++) {
            int yOffset = 1; 
            JLabel nameLabel = new JLabel(i + 1 + " " + RecipeName.get(i));
            nameLabel.setFont(new Font("SansSerif", Font.PLAIN, 14));
            nameLabel.setBounds(53, 225 + i * 30 + yOffset, 150, 26); 
            contentPane.add(nameLabel);

            JLabel priceLabel = new JLabel("PHP " + RecipePrice.get(i));
            priceLabel.setFont(new Font("SansSerif", Font.PLAIN, 14));
            priceLabel.setBounds(190, 225 + i * 30 + yOffset, 80, 26); 
            contentPane.add(priceLabel);

            JLabel quantityLabel = new JLabel(RecipeQuantity.get(i).toString());
            quantityLabel.setFont(new Font("SansSerif", Font.PLAIN, 14));
            quantityLabel.setBounds(305, 225 + i * 30 + yOffset, 65, 26); 
            quantityLabel.setHorizontalAlignment(SwingConstants.CENTER);
            contentPane.add(quantityLabel);
        }

        JSeparator separatorTotal = new JSeparator();
        separatorTotal.setBackground(new Color(0, 0, 0));
        separatorTotal.setForeground(new Color(160, 160, 160));
        separatorTotal.setBounds(32, 225 + RecipeName.size() * 30 + 10, 359, 2);
        contentPane.add(separatorTotal);

        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("hh:mm a");
        DateTimeFormatter dtfDate = DateTimeFormatter.ofPattern("MM-dd-yy");
        LocalDateTime now = LocalDateTime.now();

        JLabel timeLabel = new JLabel("Time: " + dtf.format(now));
        timeLabel.setFont(new Font("SansSerif", Font.PLAIN, 14));
        timeLabel.setBounds(53, 225 + RecipeName.size() * 30 + 30, 150, 26); 
        contentPane.add(timeLabel);

        JLabel dateLabel = new JLabel("Date: " + dtfDate.format(now));
        dateLabel.setFont(new Font("SansSerif", Font.PLAIN, 14));
        dateLabel.setBounds(53, 225 + RecipeName.size() * 30 + 60, 150, 26);
        contentPane.add(dateLabel);

        JLabel totalLabel = new JLabel("Subtotal:");
        totalLabel.setFont(new Font("SansSerif", Font.BOLD, 14));
        totalLabel.setBounds(190, 225 + RecipeName.size() * 30 + 30, 80, 26); 
        contentPane.add(totalLabel);

        JLabel totalAmountLabel = new JLabel("PHP " +calculateTotal());
        totalAmountLabel.setFont(new Font("SansSerif", Font.PLAIN, 13));
        totalAmountLabel.setBounds(305, 225 + RecipeName.size() * 30 + 30, 65, 26); 
        totalAmountLabel.setHorizontalAlignment(SwingConstants.CENTER);
        contentPane.add(totalAmountLabel);

        JLabel receivedLabel = new JLabel("Received:");
        receivedLabel.setFont(new Font("SansSerif", Font.BOLD, 14));
        receivedLabel.setBounds(190, 225 + RecipeName.size() * 30 + 60, 80, 26);
        contentPane.add(receivedLabel);
        
        JLabel receivedAmountLabel = new JLabel(" PHP " + Balance);
        receivedAmountLabel.setFont(new Font("SansSerif", Font.PLAIN, 13));
        receivedAmountLabel.setBounds(305, 225 + RecipeName.size() * 30 + 60, 65, 26);
        receivedAmountLabel.setHorizontalAlignment(SwingConstants.CENTER);
        contentPane.add(receivedAmountLabel);
          
        JSeparator separatorNewBalance = new JSeparator();
        separatorNewBalance.setBackground(new Color(0, 0, 0));
        separatorNewBalance.setForeground(new Color(160, 160, 160));
        separatorNewBalance.setBounds(32, 225 + RecipeName.size() * 30 + 90 - 2, 359, 2); 
        contentPane.add(separatorNewBalance);
        
        JLabel newBalanceLabel = new JLabel("New Bal:");
        newBalanceLabel.setFont(new Font("SansSerif", Font.BOLD, 14));
        newBalanceLabel.setBounds(190, 225 + RecipeName.size() * 30 + 90, 80, 26); 
        contentPane.add(newBalanceLabel);

        JLabel newBalanceAmountLabel = new JLabel("PHP " + (Balance - calculateTotal()));
        newBalanceAmountLabel.setFont(new Font("SansSerif", Font.PLAIN, 13));
        newBalanceAmountLabel.setBounds(305, 225 + RecipeName.size() * 30 + 90, 65, 26); 
        newBalanceAmountLabel.setHorizontalAlignment(SwingConstants.CENTER);
        contentPane.add(newBalanceAmountLabel);     

    }

    private int calculateTotal() {
        int total = 0;
        for (int i = 0; i < RecipePrice.size(); i++) {
            total += RecipePrice.get(i) * RecipeQuantity.get(i);
        }
        return total;
    }
}
