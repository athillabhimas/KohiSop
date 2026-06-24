package KohiSop;
public class Minuman extends Menu {
    public Minuman(String kode, String nama, double harga) {
        super(kode, nama, harga);
    }

    @Override
    public double hitungPajak() {
        if (harga < 50) {
            return 0;
        } else if (harga >= 50 && harga <= 55) {
            return harga * 0.08; 
        } else { 
            return harga * 0.11; 
        }
    }
}