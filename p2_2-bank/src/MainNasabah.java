public class MainNasabah {
    public static void main(String[] args) {
        Tabungan t1 = new Tabungan("001", 500000);
        Tabungan t2 = new Tabungan("002", 1000000);
        
        Nasabah n1 = new Nasabah("N001", "Candra", t1);
        Nasabah n2 = new Nasabah("N002", "Budi", t2);

        System.out.println(n1.toString());
        System.out.println(n2.toString());

        System.out.println("========= Nasabah 1 Setor 750000 ========");

        n1.getTabungan().setor(750000);
        System.out.println(n1.toString());
        
        System.out.println("========= Nasabah 2 transfer 250000 ========");

        n2.getTabungan().transfer(n1.getTabungan(), 250000);
        System.out.println(n1.toString());
        System.out.println(n2.toString());
    }
}
