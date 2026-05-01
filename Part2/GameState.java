import java.util.HashMap;

// holds all the shared data for the current race including typists, scores, and game settings
public class GameState {

    // race setup
    public static int seatCount = 2;
    public static String passage = "";
    public static Typist[] typists;

    public static boolean autocorrectOn = false;
    public static boolean caffeineModeOn = false;
    public static boolean nightShiftOn = false;

    // results
    public static int[] burnoutCounts;
    public static int[] points;
    public static double[] earnings;

    // career stats
    private static HashMap<String, TypistStats> statsMap = new HashMap<>();

    public static TypistStats getOrCreateStats(String name) {
        if (!statsMap.containsKey(name)) {
            statsMap.put(name, new TypistStats(name));
        }
        return statsMap.get(name);
    }

    // initialisation
    public static void initRaceArrays() {

        // always reset burnouts each race
        burnoutCounts = new int[seatCount];

        // initialise points ONLY if first time or seat count changed
        if (points == null || points.length != seatCount) {
            points = new int[seatCount];
        }

        // initialise earnings ONLY if first time or seat count changed
        if (earnings == null || earnings.length != seatCount) {
            earnings = new double[seatCount];
        }
    }
}