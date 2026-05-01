import javax.swing.*;
import java.awt.*;

// wizard-style screen that collects name, symbol, colour, style and accessories for each typist
public class TypistSetupScreen extends JFrame {

    private static final String[] STYLES = {
        "Touch Typist", "Hunt & Peck", "Phone Thumbs", "Voice-to-Text"
    };

    private static final double[] STYLE_ACC = {
        0.92, 0.65, 0.75, 0.55
    };

    private static final String[] KEYBOARDS = {
        "Mechanical", "Membrane", "Touchscreen", "Stenography"
    };

    private static final double[] KB_MODIFIER = {
        0.05, 0.0, -0.05, 0.10
    };

    private static final char[] DEFAULT_SYMBOLS = {
        '①','②','③','④','⑤','⑥'
    };

    public TypistSetupScreen() {
        GameState.typists = new Typist[GameState.seatCount];
        buildFormForSeat(0);
    }

    private void buildFormForSeat(int seat) {

        getContentPane().removeAll();

        setTitle("Configure Typist " + (seat + 1) + " of " + GameState.seatCount);
        setSize(500, 450);
        setLayout(new BorderLayout());

        JLabel heading = new JLabel("Typist " + (seat + 1) + " Setup", SwingConstants.CENTER);
        heading.setFont(new Font("Arial", Font.BOLD, 20));
        heading.setBorder(BorderFactory.createEmptyBorder(15, 0, 10, 0));
        add(heading, BorderLayout.NORTH);

        JPanel form = new JPanel();
        form.setLayout(new BoxLayout(form, BoxLayout.Y_AXIS));
        form.setBorder(BorderFactory.createEmptyBorder(10, 40, 10, 40));

        // name
        form.add(new JLabel("Name:"));
        JTextField nameField = new JTextField("Typist" + (seat + 1));
        nameField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));
        form.add(nameField);
        form.add(Box.createVerticalStrut(10));

        // symbol
        form.add(new JLabel("Symbol:"));
        JTextField symbolField = new JTextField(String.valueOf(DEFAULT_SYMBOLS[seat]));
        symbolField.setMaximumSize(new Dimension(60, 30));
        form.add(symbolField);
        form.add(Box.createVerticalStrut(10));

        // colour
        form.add(new JLabel("Colour:"));
        Color[] chosenColor = { Color.BLUE };
        JButton colorBtn = new JButton("Pick Colour");
        colorBtn.setBackground(chosenColor[0]);
        colorBtn.setOpaque(true);
        colorBtn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));
        colorBtn.addActionListener(ev -> {
            Color picked = JColorChooser.showDialog(this, "Choose typist colour", chosenColor[0]);
            if (picked != null) {
                chosenColor[0] = picked;
                colorBtn.setBackground(picked);
            }
        });
        form.add(colorBtn);
        form.add(Box.createVerticalStrut(10));

        // style
        form.add(new JLabel("Typing Style:"));
        JComboBox<String> styleBox = new JComboBox<>(STYLES);
        form.add(styleBox);
        form.add(Box.createVerticalStrut(10));

        // keyboard
        form.add(new JLabel("Keyboard Type:"));
        JComboBox<String> kbBox = new JComboBox<>(KEYBOARDS);
        form.add(kbBox);
        form.add(Box.createVerticalStrut(10));

        // accessories
        form.add(new JLabel("Accessories:"));
        JCheckBox wristBox = new JCheckBox("Wrist Support");
        JCheckBox energyBox = new JCheckBox("Energy Drink");
        JCheckBox headphonesBox = new JCheckBox("Noise-Cancelling Headphones");

        JLabel styleInfo = new JLabel("Accuracy: " + (int)(STYLE_ACC[0]*100) + "%");
        styleInfo.setForeground(Color.GRAY);
        form.add(styleInfo);

        styleBox.addActionListener(ev -> {
            int idx = styleBox.getSelectedIndex();
            styleInfo.setText("Base accuracy: " + (int)(STYLE_ACC[idx]*100) + "%");});

        form.add(wristBox);
        form.add(energyBox);
        form.add(headphonesBox);

        // sponsor

        form.add(new JLabel("Sponsor:"));
        String[] sponsors = {"None", "KeyCorp", "SpeedyKeys", "FocusFuel"};
        JComboBox<String> sponsorBox = new JComboBox<>(sponsors);
        form.add(sponsorBox);

        add(new JScrollPane(form), BorderLayout.CENTER);

        boolean isLast = (seat == GameState.seatCount - 1);

        JButton nextBtn = new JButton(isLast ? "Start Race!" : "Next Typist →");

        nextBtn.addActionListener(e -> {

            // name
            String name = nameField.getText().trim();
            if (name.isEmpty()) {
                name = "Typist" + (seat + 1);
            }

            // symbol
            String symStr = symbolField.getText().trim();
            char symbol = symStr.isEmpty()
                    ? DEFAULT_SYMBOLS[seat]
                    : symStr.charAt(0);

            // accuracy
            double acc = STYLE_ACC[styleBox.getSelectedIndex()]
                       + KB_MODIFIER[kbBox.getSelectedIndex()];

            // accessories
            if (headphonesBox.isSelected()) {
                acc += 0.03; // reduces mistakes
            }

            if (GameState.nightShiftOn) {
                acc -= 0.05;
            }
            acc = Math.max(0.0, Math.min(1.0, acc));

            // create
            Typist t = new Typist(symbol, name, acc, chosenColor[0]);

            t.setHasWristSupport(wristBox.isSelected());
            t.setHasEnergyDrink(energyBox.isSelected());
            t.setHasHeadphones(headphonesBox.isSelected());
            t.setSponsor((String)sponsorBox.getSelectedItem());

            GameState.typists[seat] = t;

            // next or start
            if (isLast) {
                dispose();
                new RaceScreen();
            } else {
                buildFormForSeat(seat + 1);
                revalidate();
                repaint();
            }
        });

        JPanel bottom = new JPanel();
        bottom.add(nextBtn);
        add(bottom, BorderLayout.SOUTH);

        setLocationRelativeTo(null);
        setVisible(true);
    }
}