package fitmate.ui.components;

import javax.swing.*;
import java.awt.*;

public class CircularProgressBar extends JPanel {
    
    
    public CircularProgressBar() {
    setOpaque(false);
}


    private int progress = 0; // 0 - 100

    public void setProgress(int progress) {
        this.progress = progress;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);

        int width = getWidth();
        int height = getHeight();
        int size = Math.min(width, height) - 40;


        int x = (width - size) / 2;
        int y = (height - size) / 2;

        // Background circle
        g2.setStroke(new BasicStroke(15));
        g2.setColor(new Color(45, 55, 80)); // dark muted background ring

        g2.drawOval(x, y, size, size);

        // Progress arc
        g2.setColor(new Color(0, 210, 118)); // FitMate green
        int angle = (int) (360 * progress / 100.0);
        g2.drawArc(x, y, size, size, 90, -angle);

        // Percentage text
        g2.setFont(new Font("Segoe UI", Font.BOLD, 28));
        String text = progress + "%";
        FontMetrics fm = g2.getFontMetrics();
        int tx = width / 2 - fm.stringWidth(text) / 2;
        int ty = height / 2 + fm.getAscent() / 2 - 5;

        g2.setColor(Color.WHITE);
        g2.drawString(text, tx, ty);
    }
}
