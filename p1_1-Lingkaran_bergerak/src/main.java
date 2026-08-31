import javax.swing.JFrame;

class Main {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Animasi Lingkaran Bergerak");
        PergerakanLingkaran panel = new PergerakanLingkaran();

        frame.add(panel);
        frame.setSize(600, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null); // Membuka jendela di tengah layar
        frame.setVisible(true);
    }
}
