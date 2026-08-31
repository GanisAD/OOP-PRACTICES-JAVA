package simulasi.factory;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;

import simulasi.model.BoundaryArea;
import simulasi.model.Blueprint.PhysicsObject;

public abstract class PhysicsObjectFactory {

    /**
     * Template Method: Intinya dipake ngebikin PhysicsObject kayak lingkaran, harus di inherit ke Factory yang sesuai PhysicsObjectnya
     */
    public List<PhysicsObject> createRandomObjects(int count, BoundaryArea boundary) {
        List<PhysicsObject> results = new ArrayList<>();

        for (int i = 1; i <= count; i++) {
            String name = getPrefixName() + i;
            PhysicsObject newObj = generateValidObject(name, results, boundary);
            results.add(newObj);
        }

        return results;
    }

    // Proses perulangan pengacakan sampai tidak ada tabrakan awal
    private PhysicsObject generateValidObject(String name, List<PhysicsObject> existing, BoundaryArea boundary) {
        PhysicsObject candidate;
        boolean overlap;

        do {
            overlap = false;
            // Panggil Factory Method abstrak yang diimplementasikan oleh kelas anak
            candidate = createCandidate(name, boundary);

            // Cek terhadap objek yang sudah dibuat sebelumnya
            for (PhysicsObject other : existing) {
                if (candidate.isColliding(other)) {
                    overlap = true;
                    break;
                }
            }
        } while (overlap);

        return candidate;
    }

    // ==========================================
    // ABSTRACT METHODS (Wajib diisi oleh Subclass)
    // ==========================================
    
    /** Prefix nama objek, misal: "c" untuk circle -> "c1", "c2" */
    protected abstract String getPrefixName();

    /** Membuat 1 instansiasi objek spesifik dengan ukuran dan posisi acak */
    protected abstract PhysicsObject createCandidate(String name, BoundaryArea boundary);


    // ==========================================
    // HELPER METHODS (Dapat digunakan oleh Subclass)
    // ==========================================

    protected double randomRange(double min, double max) {
        return min + (Math.random() * (max - min));
    }

    protected double randomVelocity(double min, double max, double minSpeed) {
        double v = randomRange(min, max);
        if (Math.abs(v) < minSpeed) {
            v = (v < 0) ? -minSpeed : minSpeed;
        }
        return v;
    }

    protected Color randomPastelColor() {
        return Color.getHSBColor((float) Math.random(), 0.65f, 0.95f);
    }
}