import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

// draws a line graph showing a typist's wpm history over multiple races
public class WPMGraphPanel extends JPanel {

    private ArrayList<Double> data;

    public WPMGraphPanel(ArrayList<Double> data) {
        this.data = data;
        setPreferredSize(new Dimension(600, 300));
    }

    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        int width = getWidth();
        int height = getHeight();
        int margin = 40;

        if (data == null || data.size() < 2) {
            g.setFont(new Font("Arial", Font.BOLD, 14));
            g.drawString("Complete 2 or more races to view WPM graph", 100, height / 2);
            return;
        }

        double max = 0;
        for (double v : data) {
            if (v > max) max = v;
        }

        g.setFont(new Font("Arial", Font.BOLD, 14));
        g.drawString("WPM Progress", margin, 20);

        int prevX = margin;
        int prevY = height - margin - (int)((data.get(0) / max) * (height - 2 * margin));

        for (int i = 1; i < data.size(); i++) {
            int x = margin + i * (width - 2 * margin) / (data.size() - 1);
            int y = height - margin - (int)((data.get(i) / max) * (height - 2 * margin));

            g.drawLine(prevX, prevY, x, y);

            prevX = x;
            prevY = y;
        }
    }
}