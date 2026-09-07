public class Main {
    public static void main(String[] args) {
        Tabungan t1 = new Tabungan("001", 500000);
        Tabungan t2 = new Tabungan("002", 1000000);
        System.out.println(t1.toString());
        t1.setor(1000000);
        System.out.println(t1.toString());
        t1.tarik(250000);
        System.out.println(t1.toString());
        t1.transfer(t2, 400000);
        System.out.println(t1.toString());
        System.out.println(t2.toString());
    }
}
