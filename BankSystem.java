import javax.swing.*;
import java.awt.*;

public class BankSystem extends JFrame {

    double balance = 1000;
    int deposits = 0;
    int withdrawals = 0;

    JLabel balanceLabel, depositLabel, withdrawLabel;
    ChartPanel chart;

    public BankSystem() {

        setTitle("Bank Dashboard");
        setSize(900, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // -------- TOP CARDS --------
        JPanel top = new JPanel(new GridLayout(1, 3, 10, 10));
        top.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));

        balanceLabel = createCard("Balance", balance);
        depositLabel = createCard("Deposits", deposits);
        withdrawLabel = createCard("Withdrawals", withdrawals);

        top.add(balanceLabel);
        top.add(depositLabel);
        top.add(withdrawLabel);

        add(top, BorderLayout.NORTH);

        // -------- CHART --------
        chart = new ChartPanel();
        add(chart, BorderLayout.CENTER);

        // -------- BUTTONS --------
        JPanel bottom = new JPanel();

        JButton depositBtn = new JButton("Deposit 500");
        JButton withdrawBtn = new JButton("Withdraw 300");

        depositBtn.addActionListener(e -> {
            balance += 500;
            deposits += 500;
            updateUIData();
        });

        withdrawBtn.addActionListener(e -> {
            if (balance >= 300) {
                balance -= 300;
                withdrawals += 300;
                updateUIData();
            } else {
                JOptionPane.showMessageDialog(this, "Insufficient Balance");
            }
        });

        bottom.add(depositBtn);
        bottom.add(withdrawBtn);

        add(bottom, BorderLayout.SOUTH);

        setVisible(true);
    }

    // -------- CARD UI --------
    private JLabel createCard(String title, double value) {
        JLabel label = new JLabel("", JLabel.CENTER);
        label.setFont(new Font("Arial", Font.BOLD, 16));
        label.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        label.setOpaque(true);
        label.setBackground(Color.WHITE);
        label.setText("<html><center>" + title + "<br><b>" + value + "</b></center></html>");
        return label;
    }

    // -------- UPDATE UI --------
    private void updateUIData() {
        balanceLabel.setText("<html><center>Balance<br><b>" + balance + "</b></center></html>");
        depositLabel.setText("<html><center>Deposits<br><b>" + deposits + "</b></center></html>");
        withdrawLabel.setText("<html><center>Withdrawals<br><b>" + withdrawals + "</b></center></html>");
        chart.repaint();
    }

    // -------- CUSTOM CHART PANEL --------
    class ChartPanel extends JPanel {

        protected void paintComponent(Graphics g) {
            super.paintComponent(g);

            int width = getWidth();
            int height = getHeight();

            int barWidth = 100;

            int max = Math.max(deposits, withdrawals);
            if (max == 0) max = 1;

            int depHeight = (int)((double)deposits / max * (height - 100));
            int witHeight = (int)((double)withdrawals / max * (height - 100));

            // Deposits bar
            g.setColor(Color.GREEN);
            g.fillRect(width/3 - barWidth/2, height - depHeight - 50, barWidth, depHeight);
            g.setColor(Color.BLACK);
            g.drawString("Deposits", width/3 - 30, height - 20);

            // Withdrawals bar
            g.setColor(Color.RED);
            g.fillRect(2*width/3 - barWidth/2, height - witHeight - 50, barWidth, witHeight);
            g.setColor(Color.BLACK);
            g.drawString("Withdrawals", 2*width/3 - 40, height - 20);
        }
    }

    public static void main(String[] args) {
        new BankSystem();
    }
}