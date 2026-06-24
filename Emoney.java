package KohiSop;
public class Emoney implements MetodePembayaran {

    @Override
    public double hitungDiskon(double total) {
        return total * 0.07; 
    }

    @Override
    public double biayaAdmin() {
        return 20; 
    }

    @Override
    public boolean prosesPembayaran(double tagihan, double saldoUser) {
        return saldoUser >= tagihan;
    }

    @Override
    public String getNama() {
        return "eMoney";
    }
}