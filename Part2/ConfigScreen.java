import javax.swing.*;
import java.awt.*;

// this screen lets the user choose race settings like passage length, number of typists and game modes
public class ConfigScreen extends JFrame {

    private static final String[] PASSAGE_OPTIONS = {
        "This is the short one",
        "This this is is the the medium medium one one",
        "This may or may not be the super duper super duper long one but we will never know"
    };

    private static final String[] PASSAGE_LABELS = { "Short - 'This is the short one'", "Medium - 'This this is is the the medium medium one one'", "Long - 'This may or may not be the super duper super duper long one but we will never know'" };

    public ConfigScreen() {
        setTitle("Typing Race - Setup");
        setSize(600, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JLabel title = new JLabel("TYPING RACE SETUP", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 24));
        title.setBorder(BorderFactory.createEmptyBorder(20, 0, 10, 0));
        add(title, BorderLayout.NORTH);

        JPanel form = new JPanel();
        form.setLayout(new BoxLayout(form, BoxLayout.Y_AXIS));
        form.setBorder(BorderFactory.createEmptyBorder(10, 40, 10, 40));

        // passage select
        form.add(new JLabel("Select Passage:"));
        JComboBox<String> passageBox = new JComboBox<>(PASSAGE_LABELS);
        form.add(passageBox);
        form.add(Box.createVerticalStrut(15));

        // seat count
        form.add(new JLabel("Number of Typists:"));
        SpinnerNumberModel model = new SpinnerNumberModel(2, 2, 6, 1);
        JSpinner seatSpinner = new JSpinner(model);
        form.add(seatSpinner);
        form.add(Box.createVerticalStrut(15));

        // modifiers
        JCheckBox autocorrectBox = new JCheckBox("Autocorrect (easier)");
        JCheckBox caffeineBox = new JCheckBox("Caffeine Mode");
        JCheckBox nightBox = new JCheckBox("Night Shift");

        form.add(autocorrectBox);
        form.add(caffeineBox);
        form.add(nightBox);
        form.add(Box.createVerticalStrut(20));

        // custom passage
        form.add(new JLabel("Or type a custom passage:"));
        JTextField customPassage = new JTextField();
        customPassage.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));
        form.add(customPassage);

        add(new JScrollPane(form), BorderLayout.CENTER);

        // start button
        JButton startBtn = new JButton("Start Race");

        startBtn.addActionListener(e -> {

            GameState.seatCount = (int) seatSpinner.getValue();

            String custom = customPassage.getText().trim();

            GameState.passage = custom.isEmpty()
                    ? PASSAGE_OPTIONS[passageBox.getSelectedIndex()]
                    : custom;

            GameState.autocorrectOn = autocorrectBox.isSelected();
            GameState.caffeineModeOn = caffeineBox.isSelected();
            GameState.nightShiftOn = nightBox.isSelected();

            GameState.initRaceArrays();

            dispose();
            new TypistSetupScreen().setVisible(true);
        });

        JPanel bottom = new JPanel();
        bottom.add(startBtn);
        add(bottom, BorderLayout.SOUTH);

        setLocationRelativeTo(null);
        setVisible(true);
    }
}