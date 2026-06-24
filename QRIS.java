package KohiSop;
public class QRIS implements MetodePembayaran {

    @Override
    public double hitungDiskon(double total) {
        return total * 0.05; 
    }

    @Override
    public double biayaAdmin() {
        return 0;
    }

    @Override
    public boolean prosesPembayaran(double tagihan, double saldoUser) {
        return saldoUser >= tagihan;
    }

    @Override
    public String getNama() {
        return "QRIS";
    }
}