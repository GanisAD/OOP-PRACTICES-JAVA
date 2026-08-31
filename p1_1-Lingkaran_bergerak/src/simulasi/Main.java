package simulasi;

import simulasi.model.BoundaryArea;
import simulasi.engine.PhysicsEngine;
import simulasi.factory.LingkaranFactory;
import simulasi.factory.PhysicsObjectFactory;
import simulasi.view.SimulationFrame;
import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
    
        BoundaryArea boundary = new BoundaryArea(0, 0, 100, 100);
        PhysicsEngine engine = new PhysicsEngine(boundary);

        PhysicsObjectFactory factory = new LingkaranFactory();

        engine.addObjects(factory.createRandomObjects(10, boundary));

        // 3. Jalankan GUI di Thread EDT Swing
        SwingUtilities.invokeLater(() -> {
            SimulationFrame frame = new SimulationFrame(engine);
            frame.setVisible(true);
        });
    }
}