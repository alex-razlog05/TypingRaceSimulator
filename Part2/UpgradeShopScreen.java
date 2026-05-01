import javax.swing.*;
import java.awt.*;

// lets players spend their earnings on upgrades like keyboards, wrist support, headphones and energy drinks
public class UpgradeShopScreen extends JFrame {

    private static final String[] UPGRADE_NAMES = {
        "Mechanical Keyboard",
        "Wrist Support",
        "Noise-Cancelling Headphones",
        "Energy Drink"
    };

    private static final double[] UPGRADE_COSTS = { 60, 40, 50, 30 };

    private static final String[] UPGRADE_DESC = {
        "+0.05 accuracy (speed boost)",
        "Reduces burnout duration by 1 turn",
        "+0.03 accuracy (fewer mistypes)",
        "+0.05 acc first half, -0.05 second half"
    };

    private JLabel[] earningsLabels;

    public UpgradeShopScreen() {
        setTitle("Upgrade Shop");
        setSize(750, 520);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JLabel title = new JLabel("UPGRADE SHOP", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 22));
        title.setBorder(BorderFactory.createEmptyBorder(15, 0, 10, 0));
        add(title, BorderLayout.NORTH);

        JPanel main = new JPanel();
        main.setLayout(new BoxLayout(main, BoxLayout.Y_AXIS));
        main.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        int n = GameState.seatCount;
        earningsLabels = new JLabel[n];

        for (int i = 0; i < n; i++) {
            final int idx = i;
            Typist t = GameState.typists[i];

            JPanel typistPanel = new JPanel();
            typistPanel.setLayout(new BoxLayout(typistPanel, BoxLayout.Y_AXIS));
            typistPanel.setBorder(BorderFactory.createTitledBorder(
                t.getSymbol() + " " + t.getName()
            ));

            earningsLabels[i] = new JLabel(String.format("Balance: £%.0f", GameState.earnings[i]));
            earningsLabels[i].setFont(new Font("Arial", Font.BOLD, 13));
            typistPanel.add(earningsLabels[i]);
            typistPanel.add(Box.createVerticalStrut(6));

            JPanel upgradeRow = new JPanel(new FlowLayout(FlowLayout.LEFT));

            for (int u = 0; u < UPGRADE_NAMES.length; u++) {
                final int upgradeIdx = u;

                JButton btn = new JButton(
                    "<html><center>" + UPGRADE_NAMES[u] +
                    "<br><small>£" + (int)UPGRADE_COSTS[u] + "</small><br>" +
                    "<small>" + UPGRADE_DESC[u] + "</small></center></html>"
                );
                btn.setPreferredSize(new Dimension(160, 80));

                btn.addActionListener(e -> {
                    if (GameState.earnings[idx] < UPGRADE_COSTS[upgradeIdx]) {
                        JOptionPane.showMessageDialog(this,
                            "Not enough funds!", "Insufficient Earnings",
                            JOptionPane.WARNING_MESSAGE);
                        return;
                    }

                    GameState.earnings[idx] -= UPGRADE_COSTS[upgradeIdx];
                    applyUpgrade(t, upgradeIdx);
                    earningsLabels[idx].setText(
                        String.format("Balance: £%.0f", GameState.earnings[idx])
                    );

                    JOptionPane.showMessageDialog(this,
                        UPGRADE_NAMES[upgradeIdx] + " purchased for " + t.getName() + "!",
                        "Purchase Successful", JOptionPane.INFORMATION_MESSAGE);
                });

                upgradeRow.add(btn);
            }

            typistPanel.add(upgradeRow);
            main.add(typistPanel);
            main.add(Box.createVerticalStrut(8));
        }

        add(new JScrollPane(main), BorderLayout.CENTER);

        JPanel bottom = new JPanel(new FlowLayout());

        JButton continueBtn = new JButton("Continue to Leaderboard");
        continueBtn.addActionListener(e -> {
            dispose();
            new LeaderboardScreen();
        });

        JButton skipBtn = new JButton("Skip Shop");
        skipBtn.addActionListener(e -> {
            dispose();
            new LeaderboardScreen();
        });

        bottom.add(continueBtn);
        bottom.add(skipBtn);
        add(bottom, BorderLayout.SOUTH);

        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void applyUpgrade(Typist t, int upgradeIdx) {
        switch (upgradeIdx) {
            case 0: // mechanical keyboard
                t.setAccuracy(Math.min(1.0, t.getAccuracy() + 0.05));
                break;
            case 1: // wrist support
                t.setHasWristSupport(true);
                break;
            case 2: // headphones
                t.setHasHeadphones(true);
                break;
            case 3: // energy drink
                t.setHasEnergyDrink(true);
                break;
        }
    }
}