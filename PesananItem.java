package KohiSop;
public class PesananItem {
    private Menu menu;
    private int jumlah;
    
    public PesananItem(Menu menu, int jumlah) {
        this.menu = menu;
        this.jumlah = jumlah;
    }
    
    public Menu getMenu() {
        return menu;
    }
    
    public int getJumlah() {
        return jumlah;
    }

    public void setJumlah(int jumlah) {
        this.jumlah = jumlah;
    }
    
    public double getSubtotal() {
        return menu.getHarga() * jumlah;
    }
    
    public double getPajak() {
        return menu.hitungPajak() * jumlah;
    }
    
    public double getTotal() {
        return getSubtotal() + getPajak();
    }
}