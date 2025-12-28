package ui;

import javax.swing.*;
import java.awt.*;

public class DashboardBackgroundPanel extends JPanel {

    public DashboardBackgroundPanel() {
        setLayout(new BorderLayout());
        setOpaque(true);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);

        Color top = new Color(18, 45, 78);
        Color bottom = new Color(10, 25, 45);

        GradientPaint gp = new GradientPaint(
                0, 0, top,
                0, getHeight(), bottom
        );

        g2.setPaint(gp);
        g2.fillRect(0, 0, getWidth(), getHeight());
    }
}

