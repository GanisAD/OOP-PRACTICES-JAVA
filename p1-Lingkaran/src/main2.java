public static void main(String[] args) {
                
    Lingkaran c1 = new Lingkaran();
    System.out.println(c1);
    
    Lingkaran c2 = new Lingkaran();
    c2.radius = 10.0;
    System.out.println(c2);

    Lingkaran c3 = new Lingkaran(5.0);
    System.out.println(c3);        
    
    Lingkaran lA = new Lingkaran(0, 0, 5);
    
    
    Lingkaran lB = new Lingkaran(10, 0, 5);

    
    Lingkaran lC = new Lingkaran(3, 0, 10);

    System.out.printf("Lingkaran A: Pusat (%.1f, %.1f), r = %.1f%n", lA.x, lA.y, lA.radius);
    System.out.printf("Lingkaran B: Pusat (%.1f, %.1f), r = %.1f%n", lB.x, lB.y, lB.radius);
    System.out.printf("Lingkaran C: Pusat (%.1f, %.1f), r = %.1f%n%n", lC.x, lC.y, lC.radius);

    
    System.out.printf("Jarak Pusat (lA ke lB): %.2f%n", lA.hitungJarak(lB));
    System.out.printf("Jarak Pusat (lA ke lC): %.2f%n%n", lA.hitungJarak(lC));

    
    System.out.println("--- Menggunakan Method Non-Static: lA.isBersinggungan(lB) ---");
    boolean hasilInstance = lA.isBersinggungan(lB);
    System.out.println("Apakah lA & lB bersinggungan/beririsan? " + hasilInstance);
    System.out.println("Kondisi Relasi lA & lB : " + lA.cekKondisiRelasi(lB));

    System.out.println();

    
    System.out.println("--- Menggunakan Method Static: Lingkaran.isBersinggungan(lA, lC) ---");
    boolean hasilStatic = Lingkaran.isBersinggungan(lA, lC);
    System.out.println("Apakah lA & lC bersinggungan/beririsan? " + hasilStatic);
    System.out.println("Kondisi Relasi lA & lC : " + lA.cekKondisiRelasi(lC));
}