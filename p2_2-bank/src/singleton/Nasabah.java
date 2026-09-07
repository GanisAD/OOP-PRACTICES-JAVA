package singleton;

public class Nasabah {
    private String noIdentitas;
    private String nama;
    private Tabungan tabungan;

    public Nasabah (String noId, String nama, Tabungan tabungan)
    {
        this.noIdentitas = noId;
        this.nama = nama;
        this.tabungan = tabungan;
    }

    public String getNoIdentitas() {
        return noIdentitas;
    }

    public String getNama() {
        return nama;
    }

    public Tabungan getTabungan() {
        return tabungan;
    }

    @Override
    public String toString() {
        return noIdentitas + " " + nama + "\n" + tabungan + "\n";
    }
}
