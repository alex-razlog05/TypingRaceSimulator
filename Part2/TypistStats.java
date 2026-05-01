import java.util.ArrayList;

// tracks career statistics for a typist including total races, wins, wpm, accuracy, earnings and badges
public class TypistStats {

    public String name;
    private int totalRaces;
    private int totalWins;
    private double bestWPM;
    private double totalWPM;
    private double totalAccuracy;
    private int totalBurnouts;
    private double totalEarnings;
    private int consecutiveWins;
    private int maxConsecutiveWins;

    private ArrayList<Double> wpmHistory;

    public TypistStats(String name) {
        this.name = name;
        totalRaces = 0;
        totalWins = 0;
        bestWPM = 0;
        totalWPM = 0;
        totalAccuracy = 0;
        totalBurnouts = 0;
        totalEarnings = 0;
        consecutiveWins = 0;
        maxConsecutiveWins = 0;
        wpmHistory = new ArrayList<>();
    }

    public void recordRace(double wpm, double accuracy, int burnouts, boolean won, double earned) {
        totalRaces++;

        if (won) {
            totalWins++;
            consecutiveWins++;
            if (consecutiveWins > maxConsecutiveWins) maxConsecutiveWins = consecutiveWins;
        } else {
            consecutiveWins = 0;
        }

        if (wpm > bestWPM) {
            bestWPM = wpm;
        }

        totalWPM += wpm;
        totalAccuracy += accuracy;
        totalBurnouts += burnouts;
        totalEarnings += earned;

        wpmHistory.add(wpm);
    }

    public double getAverageWPM() {
        if (totalRaces == 0) return 0;
        return totalWPM / totalRaces;
    }

    public double getAverageAccuracy() {
        if (totalRaces == 0) return 0;
        return totalAccuracy / totalRaces;
    }

    public double getWinRate() {
        if (totalRaces == 0) return 0;
        return (double) totalWins / totalRaces;
    }

    public double getTotalEarnings() {
        return totalEarnings;
    }

    public double getBestWPM() {
        return bestWPM;
    }

    public int getMaxConsecutiveWins() {
        return maxConsecutiveWins;
    }

    public ArrayList<Double> getWpmHistory() {
        return wpmHistory;
    }

    public String getCurrentBadge() {
        if (totalRaces == 0) return "Rookie";
        if (totalWins >= 5) return "Champion";
        if (maxConsecutiveWins >= 3) return "Speed Demon";
        if (totalBurnouts == 0 && totalRaces >= 5) return "Iron Fingers";
        return "Competitor";
    }
}