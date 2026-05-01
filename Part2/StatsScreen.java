import javax.swing.*;
import java.awt.*;

// shows the results of a completed race including wpm, accuracy, burnouts and earnings for each typist
public class StatsScreen extends JFrame {

    public StatsScreen(int winnerIndex, long timeMs) {

        setTitle("Race Results");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JLabel title = new JLabel("RACE RESULTS", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 24));
        title.setBorder(BorderFactory.createEmptyBorder(20, 0, 15, 0));
        add(title, BorderLayout.NORTH);

        JPanel main = new JPanel();
        main.setLayout(new BoxLayout(main, BoxLayout.Y_AXIS));
        main.setBorder(BorderFactory.createEmptyBorder(10, 40, 10, 40));

        for (int i = 0; i < GameState.seatCount; i++) {

            Typist t = GameState.typists[i];

            double wpm = t.calculateWPM(GameState.passage.length(), timeMs);
            double actualAcc = t.getActualAccuracy();
            double accuracy = actualAcc * 100;

            TypistStats stats = GameState.getOrCreateStats(t.getName());

            double prevAvgAcc = stats.getAverageAccuracy();

            int burnouts = GameState.burnoutCounts[i];
            boolean won = (i == winnerIndex);

            // save
            stats.recordRace(wpm, accuracy, burnouts, won, GameState.earnings[i]);

            // calc
            double newAvgAcc = stats.getAverageAccuracy();
            double change = newAvgAcc - prevAvgAcc;

            JPanel row = new JPanel(new GridLayout(1, 5, 10, 5));

            JLabel name = new JLabel((won ? "W" : "") + t.getSymbol() + " " + t.getName());
            JLabel wpmLabel = new JLabel(String.format("WPM: %.0f", wpm));
            JLabel accLabel = new JLabel(String.format("Acc: %.0f%% (%+.1f)", accuracy, change));
            JLabel burnLabel = new JLabel("Burnouts: " + burnouts);
            JLabel earnLabel = new JLabel("£" + String.format("%.0f", GameState.earnings[i]));
            JLabel sponsorLabel = new JLabel("Sponsor: " + t.getSponsor());

            if (change > 0) accLabel.setForeground(new Color(0,150,0));
            else if (change < 0) accLabel.setForeground(Color.RED);

            row.add(name);
            row.add(wpmLabel);
            row.add(accLabel);
            row.add(burnLabel);
            row.add(earnLabel);
            row.add(sponsorLabel);

            main.add(row);
            main.add(Box.createVerticalStrut(10));
        }

        add(main, BorderLayout.CENTER);

        JPanel bottom = new JPanel();

        JButton upgradeBtn = new JButton("Upgrade Shop");
        upgradeBtn.addActionListener(e -> {
            dispose();
            new UpgradeShopScreen();
        });

        JButton compareBtn = new JButton("Compare");
        compareBtn.addActionListener(e -> {

            String[] names = new String[GameState.seatCount];
            for (int i = 0; i < names.length; i++) {
                names[i] = GameState.typists[i].getName();
            }

            String t1 = (String) JOptionPane.showInputDialog(
                this, "Select first typist:", "Compare",
                JOptionPane.PLAIN_MESSAGE, null, names, names[0]);

            String t2 = (String) JOptionPane.showInputDialog(
                this, "Select second typist:", "Compare",
                JOptionPane.PLAIN_MESSAGE, null, names, names[1]);

            if (t1 != null && t2 != null && !t1.equals(t2)) {

                TypistStats s1 = GameState.getOrCreateStats(t1);
                TypistStats s2 = GameState.getOrCreateStats(t2);

                String msg =
                    t1 + " vs " + t2 + "\n\n" +
                    "Avg WPM: " + (int)s1.getAverageWPM() + " vs " + (int)s2.getAverageWPM() + "\n" +
                    "Win Rate: " + (int)(s1.getWinRate()*100) + "% vs " + (int)(s2.getWinRate()*100) + "%\n" +
                    "Earnings: £" + (int)s1.getTotalEarnings() + " vs £" + (int)s2.getTotalEarnings();

                JOptionPane.showMessageDialog(this, msg);
            }
        });

        JButton graphBtn = new JButton("View WPM Graph");
        graphBtn.addActionListener(e -> {

            String[] names = new String[GameState.seatCount];
            for (int i = 0; i < names.length; i++) {
                names[i] = GameState.typists[i].getName();
            }

            String selected = (String) JOptionPane.showInputDialog(
                this, "Select typist:", "Graph",
                JOptionPane.PLAIN_MESSAGE, null, names, names[0]);

            if (selected != null) {
                TypistStats stats = GameState.getOrCreateStats(selected);

                JFrame graphFrame = new JFrame(selected + " WPM Graph");
                graphFrame.setSize(650, 350);
                graphFrame.add(new WPMGraphPanel(stats.getWpmHistory()));
                graphFrame.setLocationRelativeTo(null);
                graphFrame.setVisible(true);
            }
        });

        JButton exitBtn = new JButton("Exit");
        exitBtn.addActionListener(e -> System.exit(0));

        bottom.add(compareBtn);
        bottom.add(graphBtn);
        bottom.add(upgradeBtn);
        bottom.add(exitBtn);

        add(bottom, BorderLayout.SOUTH);

        setLocationRelativeTo(null);
        setVisible(true);
    }
}