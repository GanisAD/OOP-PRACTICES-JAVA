package simulasi.view;
import javax.swing.JPanel;
import javax.swing.Timer;

import simulasi.engine.PhysicsEngine;
import simulasi.model.Blueprint.PhysicsObject;

import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class SimulationPanel extends JPanel implements ActionListener {
    private final PhysicsEngine engine;
    private final Timer timer;

    public SimulationPanel(PhysicsEngine engine) {
        this.engine = engine;
        setBackground(Color.WHITE);

        // Loop animasi setiap 16 ms (~60 FPS)
        this.timer = new Timer(16, this);
        this.timer.start();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        engine.update();
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        double scaleX = getWidth() / 100.0;
        double scaleY = getHeight() / 100.0;

        // Render setiap objek secara polimorfik
        for (PhysicsObject obj : engine.getObjects()) {
            obj.draw(g2d, scaleX, scaleY, getHeight());
        }
    }
}