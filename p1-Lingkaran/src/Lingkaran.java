class Lingkaran {
    
    
    // STATE CASE 1
    
    public double radius;

    // ------- CONSTRUCTOR CASE 1 -------

    public Lingkaran() {
        this.radius = 1.0;
    }

    public Lingkaran(double radius) {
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

    
    // ------- MISC METHODE -------

    public String toString() {
        return String.format("[Default src] Lingkaran Pusat, Radius: %.1f", radius);
    }
}