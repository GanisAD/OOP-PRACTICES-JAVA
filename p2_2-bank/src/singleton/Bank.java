package singleton;

public class Bank {
    private  String nama;
    private  Nasabah dataNasabah[];
    private  int jumlahNasabah;
    private static Bank instance;

    private  Bank(String nama) {
        dataNasabah = new Nasabah[10];
        jumlahNasabah = 0;
        this.nama = nama;
    }

    public static Bank getInstance() {
        if (instance == null) {
            instance = new Bank("Bank PENS");
        }
        return instance;
    }

    public String getNama() {
        return nama;
    }

    public int getJumlahNasabah() {
        return jumlahNasabah;
    }

    public Nasabah[] getDataNasabah() {
        return dataNasabah;
    }

    public boolean tambahNasabah(Nasabah nasabah)
    {
        if (jumlahNasabah < dataNasabah.length) {
            dataNasabah[jumlahNasabah] = nasabah;
            jumlahNasabah++;
            return true;
        } else {
            return false;
        }
    }

    public Nasabah cariNasabah (String cariNama)
    {
        for (int i = 0; i < jumlahNasabah; i++)
        {
            Nasabah n = dataNasabah[i];
            if (n.getNama().equalsIgnoreCase(cariNama)) {
                return n;
            }
        }

        return null;
    }

    @Override
    public String toString() {
        String str = "";
        str = str + this.nama + "\n";
        for (int i = 0; i < jumlahNasabah; i++)
        {
            str = str + dataNasabah[i];
        }

        return str;
    }
}
