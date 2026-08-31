package simulasi.view;

import simulasi.engine.PhysicsEngine;
import javax.swing.JFrame;

public class SimulationFrame extends JFrame {

    // Konstruktor sekarang menerima PhysicsEngine yang sudah dirakit dari luar
    public SimulationFrame(PhysicsEngine engine) {
        // 1. Konfigurasi dasar jendela
        setTitle("Simulasi Pergerakan Lingkaran Kuadran I");
        setSize(600, 635);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Jendela muncul di tengah layar

        // 2. Pasang panel kanvas menggunakan engine yang diterima
        SimulationPanel panel = new SimulationPanel(engine);
        add(panel);
    }
    
    // TIDAK PERLU ADA method main() LAGI DI SINI
}