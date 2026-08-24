class Lingkaran {
    
    // STATE CASE 2
    
    public double x;
    public double y;

    // STATE CASE 1
    
    public double radius;

    // ------- CONSTRUCTOR CASE 1 -------

    public Lingkaran() {
        this.x = 0;
        this.y = 0;
        this.radius = 1.0;
    }

    public Lingkaran(double radius) {
        this.x = 0;
        this.y = 0;
        this.radius = radius;
    }


    // ------- CONSTRUCTOR CASE 2 -------
   
    public Lingkaran(double x, double y, double radius) {
        this.x = x;
        this.y = y;
        this.radius = radius;
    }


    // ------- METHODE CASE 1 -------
   
    public double getLuas() {
        return Math.PI * radius * radius;
    }


    public double getDiameter() {
        return 2 * radius;
    }
    
    public double getKeliling() {
        return 2 * Math.PI * radius;
    }

    
    // ------- METHODE CASE 2 -------

    public double hitungJarak(Lingkaran l2) {
        double dx = l2.x - this.x;
        double dy = l2.y - this.y;
        return Math.sqrt(dx * dx + dy * dy);
    }

    
    
    public boolean isBersinggungan(Lingkaran l2) {
        double d = hitungJarak(l2);
        double totalRadius = this.radius + l2.radius;
        
        return d <= totalRadius;
    }

    
    
    public static boolean isBersinggungan(Lingkaran l1, Lingkaran l2) {
        double dx = l2.x - l1.x;
        double dy = l2.y - l1.y;
        double d = Math.sqrt(dx * dx + dy * dy);
        double totalRadius = l1.radius + l2.radius;
        return d <= totalRadius;
    }

    
    public String cekKondisiRelasi(Lingkaran l2) {
        double d = hitungJarak(l2);
        double r1 = this.radius;
        double r2 = l2.radius;
        double eps = 1e-9; 

        if (Math.abs(d - (r1 + r2)) < eps) {
            return "Bersinggungan Luar (d == r1 + r2)";
        } else if (d > (r1 + r2)) {
            return "Tidak beririsan, terpisah (d > r1 + r2)";
        } else if (d < Math.abs(r1 - r2)) {
            return "Tidak beririsan, satu di dalam lingkaran lain (d < |r1 - r2|)";
        } else {
            return "Beririsan pada dua titik (d < r1 + r2)";
        }
    }

    // ------- MISC METHODE -------

    public String toString() {
        return String.format("[Default src] Lingkaran Pusat (%.1f, %.1f), Radius: %.1f", x, y, radius);
    }
}