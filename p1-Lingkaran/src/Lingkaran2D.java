public class Lingkaran2D 
{
    // STATE CASE 2
    
    public double x;
    public double y;
    public double radius;


    public Lingkaran2D() {
        this.x = 0;
        this.y = 0;
        this.radius = 1.0;
    }

    public Lingkaran2D(double radius) {
        this.x = 0;
        this.y = 0;
        this.radius = radius;
    }


    // ------- CONSTRUCTOR CASE 2 -------
   
    public Lingkaran2D(double x, double y, double radius) {
        this.x = x;
        this.y = y;
        this.radius = radius;
    }

    // ------- METHODE CASE 2 -------

    public double hitungJarak(Lingkaran2D l2) {
        double dx = l2.x - this.x;
        double dy = l2.y - this.y;
        return Math.sqrt(dx * dx + dy * dy);
    }

    public static boolean isBersinggungan(Lingkaran2D l1, Lingkaran2D l2) {
        double d = l1.hitungJarak(l2);
        double r1 = l1.radius;
        double r2 = l2.radius;
        double eps = 1e-9; // toleransi presisi floating-point

        boolean bersinggunganLuar = Math.abs(d - (r1 + r2)) < eps;
        boolean bersinggunganDalam = Math.abs(d - Math.abs(r1 - r2)) < eps;

        return bersinggunganLuar || bersinggunganDalam;
    }

    // --- NON-STATIC METHOD 
    public boolean isBersinggungan(Lingkaran2D l2) {
        return Lingkaran2D.isBersinggungan(this, l2);
    }

    
    public String cekKondisiRelasi(Lingkaran2D l2) {
        double d = this.hitungJarak(l2);
        double r1 = this.radius;
        double r2 = l2.radius;
        double eps = 1e-9;

        if (this.isBersinggungan(l2)) {
            if (Math.abs(d - (r1 + r2)) < eps) {
                return "Bersinggungan Luar (d == r1 + r2)";
            } else {
                return "Bersinggungan Dalam (d == |r1 - r2|)";
            }
        }

        if (d > (r1 + r2)) {
            return "Tidak beririsan, terpisah (d > r1 + r2)";
        } else if (d < Math.abs(r1 - r2)) {
            return "Tidak beririsan, satu di dalam lingkaran lain (d < |r1 - r2|)";
        } else {
            return "Beririsan pada dua titik (d < r1 + r2)";
        }
    }

    public String toString() {
        return String.format("[Default src] Lingkaran Pusat (%.1f, %.1f), Radius: %.1f", x, y, radius);
    }

}
