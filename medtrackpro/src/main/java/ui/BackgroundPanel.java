package ui;

import javax.swing.*;
import java.awt.*;
import java.net.URL;

public class BackgroundPanel extends JPanel {

    private Image bg;

    public BackgroundPanel() {

        setLayout(new GridBagLayout());
        setOpaque(false);

        try {
            // 🔴 IMPORTANT: exact path
            URL url = BackgroundPanel.class.getResource("/images/hospital_bg.png");

            if (url == null) {
                System.out.println("❌ Background image NOT FOUND");
            } else {
                bg = new ImageIcon(url).getImage();
                System.out.println("✅ Background image LOADED");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        if (bg != null) {
            g.drawImage(bg, 0, 0, getWidth(), getHeight(), this);
        } else {
            // fallback color (so we KNOW paintComponent runs)
            g.setColor(new Color(18, 24, 32));
            g.fillRect(0, 0, getWidth(), getHeight());
        }
    }
}
