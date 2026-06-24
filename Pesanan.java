package KohiSop;
import java.util.ArrayList;
import java.util.List;

public class Pesanan {
    private List<PesananItem> daftarItem;
    
    public Pesanan() {
        daftarItem = new ArrayList<>();
    }
    
    public void tambahItem(Menu menu, int jumlah) {
        daftarItem.add(new PesananItem(menu, jumlah));
    }
    
    public List<PesananItem> getDaftarItem() {
        return daftarItem;
    }
    
    public double hitungTotalSebelumPajak() {
        double total = 0;
        for (PesananItem item : daftarItem) {
            total += item.getSubtotal();
        }
        return total;
    }
    
    public double hitungTotalPajak() {
        double totalPajak = 0;
        for (PesananItem item : daftarItem) {
            totalPajak += item.getPajak();
        }
        return totalPajak;
    }
    
    public double hitungTotalAkhir() {
        return hitungTotalSebelumPajak() + hitungTotalPajak();
    }
}