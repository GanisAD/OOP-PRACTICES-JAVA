package simulasi.model.Interfaces;
import java.awt.Graphics2D;

public interface Drawable {
    // Setiap objek grafik harus tahu bagaimana cara draw dirinya sendiri
    void draw(Graphics2D g2d, double scaleX, double scaleY, int panelHeight);
}
