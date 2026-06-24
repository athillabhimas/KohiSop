package KohiSop;
public interface MetodePembayaran {
    double hitungDiskon(double total);
    double biayaAdmin();
    boolean prosesPembayaran(double tagihan, double saldoUser);
    
    String getNama(); 
}