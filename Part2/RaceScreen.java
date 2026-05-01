import javax.swing.*;
import javax.swing.text.*;
import java.awt.*;

// runs the actual typing race, simulating each typist taking turns to type and handling burnout mechanics
public class RaceScreen extends JFrame {

    private Timer timer;
    private long startTime;
    private int winnerIndex = -1;
    private int turnCount = 0;

    private JTextPane[] passagePanes;
    private JLabel[] statusLabels;

    private static final int TURN_DELAY_MS = 150;
    private static final int BURNOUT_TURNS = 3;

    public RaceScreen() {
        setTitle("Typing Race!");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // reset typists
        for (Typist t : GameState.typists) {
            t.resetToStart();
        }

        JLabel title = new JLabel("RACE IN PROGRESS...", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        title.setBorder(BorderFactory.createEmptyBorder(15, 0, 10, 0));
        add(title, BorderLayout.NORTH);

        JPanel lanesPanel = new JPanel();
        lanesPanel.setLayout(new BoxLayout(lanesPanel, BoxLayout.Y_AXIS));
        lanesPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        passagePanes = new JTextPane[GameState.seatCount];
        statusLabels = new JLabel[GameState.seatCount];

        for (int i = 0; i < GameState.seatCount; i++) {
            Typist t = GameState.typists[i];

            JPanel row = new JPanel(new BorderLayout());
            row.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));

            JLabel nameLabel = new JLabel(t.getSymbol() + " " + t.getName());
            nameLabel.setFont(new Font("Arial", Font.BOLD, 13));
            nameLabel.setPreferredSize(new Dimension(160, 30));
            row.add(nameLabel, BorderLayout.WEST);

            JTextPane pane = new JTextPane();
            pane.setEditable(false);
            pane.setText(GameState.passage);
            pane.setFont(new Font("Monospaced", Font.PLAIN, 13));
            passagePanes[i] = pane;
            row.add(new JScrollPane(pane), BorderLayout.CENTER);

            JLabel status = new JLabel("Ready");
            status.setPreferredSize(new Dimension(150, 30));
            statusLabels[i] = status;
            row.add(status, BorderLayout.EAST);

            lanesPanel.add(row);
            lanesPanel.add(Box.createVerticalStrut(5));
        }

        add(new JScrollPane(lanesPanel), BorderLayout.CENTER);

        startTime = System.currentTimeMillis();

        timer = new Timer(TURN_DELAY_MS, e -> simulateTurn());
        timer.start();

        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void simulateTurn() {
        turnCount++;

        for (int i = 0; i < GameState.seatCount; i++) {
            Typist t = GameState.typists[i];

            // burnout handling
            if (t.isBurntOut()) {
                t.recoverFromBurnout();
                int remaining = t.getBurnoutTurnsRemaining();
                statusLabels[i].setText("BURNT OUT (" + remaining + ")");
                statusLabels[i].setForeground(Color.RED);
                continue;
            }

            double effectiveAccuracy = t.getAccuracy();
            
            if (t.hasEnergyDrink()) {
                if (t.getProgress() < GameState.passage.length() / 2) {
                    effectiveAccuracy += 0.05;
                } else {
                    effectiveAccuracy -= 0.05;
                }
            }
            // caffeine
            if (GameState.caffeineModeOn) {
                if (turnCount <= 10) {
                    effectiveAccuracy += 0.1; // early boost
                } else {
                    effectiveAccuracy -= 0.05; // later fatigue
                }
            }

            // headphones
            if (t.hasHeadphones()) {
                effectiveAccuracy += 0.03;
            }

            effectiveAccuracy = Math.max(0.0, Math.min(1.0, effectiveAccuracy));

            // decision
            if (Math.random() < effectiveAccuracy) {
                t.typeCharacter();
                statusLabels[i].setText("Typing...");
                statusLabels[i].setForeground(new Color(0,150,0));
            } else {
                int slideAmount = (int)(Math.random() * 3) + 1;

                if (GameState.autocorrectOn) {
                    slideAmount = Math.max(1, slideAmount / 2);
                }

                t.slideBack(slideAmount);
                statusLabels[i].setText("Mistype!");
                statusLabels[i].setForeground(Color.ORANGE);

                // burnout chance (higher after caffeine wears off)
                double burnoutChance = 0.2;
                if (GameState.caffeineModeOn && turnCount > 10) {
                    burnoutChance = 0.35;
                }

                if (Math.random() < burnoutChance) {
                    t.burnOut(BURNOUT_TURNS);
                    GameState.burnoutCounts[i]++;
                }
            }

            // update colour progress
            updatePane(passagePanes[i], t.getProgress(), t.getColor());
        }

        updateDisplay();
        checkForWinner();
    }

    private void updatePane(JTextPane pane, int progress, Color color) {
        StyledDocument doc = pane.getStyledDocument();

        Style typed = pane.addStyle("typed", null);
        StyleConstants.setForeground(typed, color);

        doc.setCharacterAttributes(0, Math.min(progress, doc.getLength()), typed, true);
    }

    private void updateDisplay() {
        for (int i = 0; i < GameState.seatCount; i++) {
            int progress = GameState.typists[i].getProgress();
            JTextPane pane = passagePanes[i];
            StyledDocument doc = pane.getStyledDocument();

            SimpleAttributeSet done = new SimpleAttributeSet();
            StyleConstants.setBackground(done, new Color(180, 255, 180));

            SimpleAttributeSet notDone = new SimpleAttributeSet();
            StyleConstants.setBackground(notDone, Color.WHITE);

            int len = GameState.passage.length();

            doc.setCharacterAttributes(0, Math.min(progress, len), done, false);

            if (progress < len) {
                doc.setCharacterAttributes(progress, len - progress, notDone, false);
            }
        }
    }

    private void checkForWinner() {
        for (int i = 0; i < GameState.seatCount; i++) {
            if (GameState.typists[i].getProgress() >= GameState.passage.length()) {

                timer.stop();
                winnerIndex = i;

                long timeMs = System.currentTimeMillis() - startTime;

                awardPointsAndEarnings();

                dispose();
                new StatsScreen(winnerIndex, timeMs);
                return;
            }
        }
    }

    private void awardPointsAndEarnings() {
        int n = GameState.seatCount;

        int[] order = new int[n];
        for (int i = 0; i < n; i++) order[i] = i;

        // sort by progress
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                int p1 = GameState.typists[order[j]].getProgress();
                int p2 = GameState.typists[order[j + 1]].getProgress();

                if (p1 < p2) {
                    int temp = order[j];
                    order[j] = order[j + 1];
                    order[j + 1] = temp;
                }
            }
        }

        long raceTime = System.currentTimeMillis() - startTime;

        for (int pos = 0; pos < n; pos++) {
            int i = order[pos];
            int place = pos + 1;

            int pts = 0;
            if (place == 1) pts = 3;
            else if (place == 2) pts = 2;
            else if (place == 3) pts = 1;

            GameState.points[i] += pts;

            double money = 100 - (place * 20);

            // burnout penalty
            money -= GameState.burnoutCounts[i] * 10;

            // WPM bonus
            double wpm = GameState.typists[i].calculateWPM(
                    GameState.passage.length(),
                    raceTime
            );

            if (wpm > 80) money += 20;

            if (money < 0) money = 0;

            String sponsor = GameState.typists[i].getSponsor();
            if (sponsor.equals("KeyCorp") && GameState.burnoutCounts[i] == 0) {
                money += 50;
            }
            if (sponsor.equals("SpeedyKeys") && place == 1) {
                money += 30;
            }
            if (sponsor.equals("FocusFuel") && GameState.burnoutCounts[i] <= 1) {
                money += 20;
            }

            GameState.earnings[i] += money;
        }
    }
}