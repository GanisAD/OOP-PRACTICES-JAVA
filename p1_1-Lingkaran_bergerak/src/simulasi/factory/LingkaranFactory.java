package simulasi.factory;

import java.awt.Color;

import simulasi.model.BoundaryArea;
import simulasi.model.Lingkaran;
import simulasi.model.Blueprint.PhysicsObject;

public class LingkaranFactory extends PhysicsObjectFactory {

    @Override
    protected String getPrefixName() { // Alias atau singkatan nama object
        return "c"; 
    }

    @Override
    protected PhysicsObject createCandidate(String name, BoundaryArea boundary) {
        // 1. Tentukan ukuran radius lingkaran (4.0 s.d 8.0)
        double r = randomRange(4.0, 8.0);

        // 2. Tentukan posisi pusat agar seluruh tepi lingkaran di dalam Kuadran I [r, 100-r]
        double x = randomRange(boundary.getMinX() + r, boundary.getMaxX() - r);
        double y = randomRange(boundary.getMinY() + r, boundary.getMaxY() - r);

        // 3. Tentukan kecepatan arah gerak dx & dy pada rentang [-3.0, 3.0]
        double dx = randomVelocity(-3.0, 3.0, 0.8);
        double dy = randomVelocity(-3.0, 3.0, 0.8);

        Color color = randomPastelColor();

        // 4. Instansiasi objek konkret Circle
        return new Lingkaran(name, x, y, r, dx, dy, color);
    }
}