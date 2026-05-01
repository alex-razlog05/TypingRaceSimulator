// main entry point that starts the game by showing the configuration screen
public class TypingRaceGUI {

    public static void startRaceGUI() {
        showConfigScreen();
    }

    public static void showConfigScreen() {
        new ConfigScreen();
    }

    public static void main(String[] args) {
        startRaceGUI();
    }
}