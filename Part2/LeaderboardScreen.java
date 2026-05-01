import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;

// displays a table ranking all typists by points, earnings, win rate and wpm stats
public class LeaderboardScreen extends JFrame {

    public LeaderboardScreen() {
        setTitle("Leaderboard");
        setSize(750, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JLabel title = new JLabel("LEADERBOARD", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 24));
        title.setBorder(BorderFactory.createEmptyBorder(20, 0, 15, 0));
        add(title, BorderLayout.NORTH);

        String[] columns = {"Rank", "Typist", "Points", "Earnings", "Win Rate", "Avg WPM", "Best WPM", "Badge"};
        Object[][] data = buildTableData();

        JTable table = new JTable(data, columns) {
            public boolean isCellEditable(int row, int col) {
                return false;
            }
        };

        table.setFont(new Font("Monospaced", Font.PLAIN, 13));
        table.setRowHeight(30);

        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 13));
        table.getTableHeader().setBackground(new Color(40, 80, 140));
        table.getTableHeader().setForeground(Color.WHITE);

        // highlight top 3
        table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int col) {

                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, col);

                if (row == 0) c.setBackground(Color.YELLOW);
                else if (row == 1) c.setBackground(Color.LIGHT_GRAY);
                else if (row == 2) c.setBackground(new Color(205, 127, 50));
                else c.setBackground(Color.WHITE);

                return c;
            }
        });

        add(new JScrollPane(table), BorderLayout.CENTER);

        // buttons
        JPanel bottom = new JPanel(new FlowLayout());

        JButton playAgainBtn = new JButton("Play Again");
        playAgainBtn.addActionListener(e -> {
            GameState.initRaceArrays();
            dispose();
            new ConfigScreen();
        });

        JButton exitBtn = new JButton("Exit");
        exitBtn.addActionListener(e -> System.exit(0));

        bottom.add(playAgainBtn);
        bottom.add(exitBtn);

        add(bottom, BorderLayout.SOUTH);

        setLocationRelativeTo(null);
        setVisible(true);
    }

    private Object[][] buildTableData() {
        int n = GameState.seatCount;

        Integer[] order = new Integer[n];
        for (int i = 0; i < n; i++) order[i] = i;

        java.util.Arrays.sort(order, (a, b) -> GameState.points[b] - GameState.points[a]);

        Object[][] data = new Object[n][8];

        for (int rank = 0; rank < n; rank++) {
            int i = order[rank];

            Typist t = GameState.typists[i];
            TypistStats stats = GameState.getOrCreateStats(t.getName());

            data[rank][0] = (rank + 1) + getRankSuffix(rank + 1);
            data[rank][1] = t.getSymbol() + " " + t.getName();
            data[rank][2] = GameState.points[i] + " pts";
            data[rank][3] = "£" + String.format("%.0f", GameState.earnings[i]);
            data[rank][4] = String.format("%.0f%%", stats.getWinRate() * 100);
            data[rank][5] = String.format("%.0f", stats.getAverageWPM()) + " WPM";
            data[rank][6] = String.format("%.0f", stats.getBestWPM()) + " WPM";
            String badge = stats.getCurrentBadge();

            if (badge.equals("Champion")) badge = "Champion";
            else if (badge.equals("Speed Demon")) badge = "Speed Demon";
            else if (badge.equals("Iron Fingers")) badge = "Iron Fingers";

            data[rank][7] = badge;
        }

        return data;
    }

    private String getRankSuffix(int rank) {
        if (rank % 100 >= 11 && rank % 100 <= 13) return "th";

        switch (rank % 10) {
            case 1: return "st";
            case 2: return "nd";
            case 3: return "rd";
            default: return "th";
        }
    }
}