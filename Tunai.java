package KohiSop;
public class Tunai implements MetodePembayaran {

    @Override
    public double hitungDiskon(double total) {
        return 0;
    }

    @Override
    public double biayaAdmin() {
        return 0;
    }

    @Override
    public boolean prosesPembayaran(double tagihan, double saldoUser) {
        return true;
    }

    @Override
    public String getNama() {
        return "Tunai";
    }
}
