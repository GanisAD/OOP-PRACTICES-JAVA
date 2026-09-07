package singleton;

public class Tabungan {
    private String nomorRekening;
    private  int saldo;

    public Tabungan (String nomorRekening, int saldo)
    {
        this.nomorRekening = nomorRekening;
        this.saldo = saldo;
    }

    public int getSaldo ()
    {
        return saldo;
    }

    public void setor (int jumlah)
    {
        this.saldo = this.saldo + jumlah;
    }

    public boolean tarik (int jumlah)
    {
        if (this.saldo >= jumlah) {
            this.saldo = this.saldo - jumlah;
            return true;
        } else {
            return false;
        }
    }

    public boolean transfer (Tabungan tabungan2, int jumlah)
    {
        if (this.saldo >= jumlah) {
            this.saldo = this.saldo - jumlah;
            tabungan2.setor(jumlah); 
            return true;
        } else {
            return false;
        }
    }

    @Override 
    public String toString ()
    {
        return nomorRekening + " " + saldo + "\n";
    }
}
