import javax.swing.*;
import java.awt.*;

public class PegButton extends JButton {

    private int value;              // Board.INVALID / EMPTY / PEG
    private boolean selected = false;

    public PegButton(int value) {
        this.value = value;

        setFocusPainted(false);
        setBorderPainted(false);
        setContentAreaFilled(false);
        setOpaque(false);
    }

    public void setValue(int value) {
        this.value = value;
        repaint();
    }

    public void setSelectedPeg(boolean selected) {
        this.selected = selected;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {

        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);

        // Board background color
        g2.setColor(new Color(40, 40, 60));
        g2.fillRect(0, 0, getWidth(), getHeight());

        if (value == Board.INVALID) return;

        int padding = 12;

        // Draw peg or empty slot
        if (value == Board.EMPTY) {
            g2.setColor(new Color(70, 70, 90));
        } else {
            g2.setColor(new Color(76, 175, 80)); // green peg
        }

        g2.fillOval(
                padding,
                padding,
                getWidth() - 2 * padding,
                getHeight() - 2 * padding
        );

        // Selection highlight (orange ring)
        if (selected) {
            g2.setColor(new Color(255, 140, 0));
            g2.setStroke(new BasicStroke(3));
            g2.drawOval(
                    padding,
                    padding,
                    getWidth() - 2 * padding,
                    getHeight() - 2 * padding
            );
        }
    }
}