class Main {
    public static void main(String[] args) {
        Lingkaran c1 = new Lingkaran();

        System.out.println(c1);
        System.out.println("Luas c1 : " + c1.getKeliling());
        System.out.println("Luas c1 : " + c1.getLuas());

        pens.Lingkaran c2 = new pens.Lingkaran();
        c2.radius = 7.5;

        System.out.println(c2.toString());
        System.out.println("Luas c2 : " + c2.getKeliling());
        System.out.println("Luas c2 : " + c2.getLuas());

        pens.IT.Lingkaran c3 = new pens.IT.Lingkaran(10.0);
        System.out.println(c3.toString());
        System.out.println("Luas c3 : " + c3.getKeliling());
        System.out.println("Luas c3 : " + c3.getLuas());

    }
}