package simulasi.engine;
import java.util.ArrayList;
import java.util.List;

import simulasi.model.BoundaryArea;
import simulasi.model.Lingkaran;
import simulasi.model.Blueprint.PhysicsObject;

public class PhysicsEngine {
    private final List<PhysicsObject> objects;
    private final BoundaryArea boundary;

    public PhysicsEngine(BoundaryArea boundary) {
        this.boundary = boundary;
        this.objects = new ArrayList<>();
    }

    public void addObject(PhysicsObject obj) {
        this.objects.add(obj);
    }

    public void addObjects(List<PhysicsObject> newObjects) {
        this.objects.addAll(newObjects);
    }

    public List<PhysicsObject> getObjects() {
        return objects;
    }

    // Satu siklus pembaruan hukum fisika
    public void update() {
        // 1. Pergerakan dan batas area bidang
        for (PhysicsObject obj : objects) {
            obj.move();
            boundary.constrain(obj);
        }

        // 2. Deteksi tabrakan antar pasangan objek
        for (int i = 0; i < objects.size(); i++) {
            for (int j = i + 1; j < objects.size(); j++) {
                PhysicsObject a = objects.get(i);
                PhysicsObject b = objects.get(j);

                if (a.isColliding(b)) {
                    if (a instanceof Lingkaran && b instanceof Lingkaran) {
                        separateOverlap((Lingkaran) a, (Lingkaran) b);
                    }
                    
                    // Balikkan arah gerak
                    a.onCollide(b);
                    b.onCollide(a);
                }
            }
        }
    }
    // Memisahkan dua bola yang saling tembus agar tidak stuck
    private void separateOverlap(Lingkaran c1, Lingkaran c2) {
        double deltaX = c2.getX() - c1.getX();
        double deltaY = c2.getY() - c1.getY();
        double distance = Math.sqrt((deltaX * deltaX) + (deltaY * deltaY));

        if (distance == 0.0) return; // Mencegah pembagian dengan nol

        double targetDist = c1.getRadius() + c2.getRadius();
        double overlap = targetDist - distance;

        if (overlap > 0) {
            // Geser kedua lingkaran saling menjauh sepanjang garis hubung pusatnya
            double offsetX = (deltaX / distance) * (overlap / 2.0);
            double offsetY = (deltaY / distance) * (overlap / 2.0);

            c1.setX(c1.getX() - offsetX);
            c1.setY(c1.getY() - offsetY);
            c2.setX(c2.getX() + offsetX);
            c2.setY(c2.getY() + offsetY);
        }
    }
}