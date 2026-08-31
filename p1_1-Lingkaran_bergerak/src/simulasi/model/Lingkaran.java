package simulasi.model;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;

import simulasi.model.Blueprint.PhysicsObject;

public class Lingkaran extends PhysicsObject {
    private double radius;
    private Color fillColor;

    public Lingkaran(String name, double x, double y, double radius, double dx, double dy, Color color) {
        super(name, x, y, dx, dy);
        this.radius = radius;
        this.fillColor = color;
    }

    public double getRadius() {
        return radius;
    }

    // Cek apakah tepi lingkaran berada valid di Kuadran I
    public boolean isInQuadrant1() {
        return (x - radius >= 0) && (y - radius >= 0);
    }

    public void setX(double x) { this.x = x; }
    public void setY(double y) { this.y = y; }

    @Override
    public void checkBoundary(double minX, double minY, double maxX, double maxY) {
        // Pantul kiri dan kanan
        if ((x - radius <= minX && dx < 0) || (x + radius >= maxX && dx > 0)) {
            dx = -dx;
        }
        // Pantul bawah dan atas
        if ((y - radius <= minY && dy < 0) || (y + radius >= maxY && dy > 0)) {
            dy = -dy;
        }
    }

    @Override
    public boolean isColliding(PhysicsObject other) {
        // lawan tabrakan sesama Lingkaran 
        if (other instanceof Lingkaran) {
            Lingkaran c = (Lingkaran) other;
            double dxDist = this.x - c.x;
            double dyDist = this.y - c.y;
            double distanceSq = (dxDist * dxDist) + (dyDist * dyDist);
            double radiusSum = this.radius + c.radius;

            return distanceSq <= (radiusSum * radiusSum);
        }
        return false;
    }

    @Override
    public void onCollide(PhysicsObject other) {
        // Balikkan arah saat terjadi benturan
        this.dx = -this.dx;
        this.dy = -this.dy;
    }


    @Override
    public void draw(Graphics2D g2d, double scaleX, double scaleY, int panelHeight) {
        // Konversi koordinat logika (0..100) ke piksel layar
        int screenX = (int) ((x - radius) * scaleX);
        int screenY = (int) (panelHeight - ((y + radius) * scaleY));
        int diameterW = (int) (radius * 2 * scaleX);
        int diameterH = (int) (radius * 2 * scaleY);

        // Isi warna tubuh lingkaran
        g2d.setColor(fillColor);
        g2d.fillOval(screenX, screenY, diameterW, diameterH);

        // Garis tepi (outline) tebal
        g2d.setColor(Color.BLACK);
        g2d.drawOval(screenX, screenY, diameterW, diameterH);

        // Tampilkan label nama lingkaran (misal: "c1", "c2") tepat di tengah
        g2d.setFont(new Font("SansSerif", Font.BOLD, 12));
        int textX = (int) (x * scaleX) - 8;
        int textY = (int) (panelHeight - (y * scaleY)) + 5;
        g2d.drawString(name, textX, textY);
    }

    @Override
    public String toString() {
        return String.format("%s [Pusat=(%.2f, %.2f), r=%.1f, v=(%.1f, %.1f)]", 
                name, x, y, radius, dx, dy);
    }
}
