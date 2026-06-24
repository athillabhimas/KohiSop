package KohiSop;

public class Transaksi {
    private Pesanan pesanan;
    private MetodePembayaran metode;
    private MataUang mataUang;

    public Transaksi(Pesanan pesanan, MetodePembayaran metode, MataUang mataUang) {
        this.pesanan = pesanan;
        this.metode = metode;
        this.mataUang = mataUang;
    }

    public double hitungTotalAkhir() {
        double totalKotor = pesanan.hitungTotalAkhir(); 
        
        double diskon = metode.hitungDiskon(totalKotor);
        double admin = metode.biayaAdmin();
        
        return totalKotor - diskon + admin;
    }

    public void displayStruk(double saldoUser, Membership member) {
        double tagihanIDR = hitungTotalAkhir();

        int poinDigunakan = 0;
        double potonganPoin = 0;
        if (member != null && member.getPoin() > 0) {
            double nilaiPoin = member.getPoin() * 2.0;
            if (nilaiPoin >= tagihanIDR) {
                poinDigunakan = (int) Math.ceil(tagihanIDR / 2.0);
                potonganPoin = tagihanIDR;
                tagihanIDR = 0;
            } else {
                poinDigunakan = member.getPoin();
                potonganPoin = nilaiPoin;
                tagihanIDR -= potonganPoin;
            }
        }

        if (!metode.prosesPembayaran(tagihanIDR, saldoUser)) {
            System.out.println("\n[ TRANSAKSI GAGAL ]");
            System.out.println("Saldo " + metode.getNama() + " Anda tidak mencukupi untuk tagihan sebesar " + tagihanIDR + " IDR");
            return;
        }

        if (member != null) {
            member.kurangiPoin(poinDigunakan);
            int poinBaru = (int) (pesanan.hitungTotalSebelumPajak() / 10);
            member.tambahPoin(poinBaru);
        }

        double totalSebelumPajak = pesanan.hitungTotalSebelumPajak();
        double totalDenganPajak = pesanan.hitungTotalAkhir();
        double diskon = metode.hitungDiskon(totalDenganPajak);
        double admin = metode.biayaAdmin();

        System.out.println("\n=======================================================");
        System.out.println("                  KUITANSI KOHISOP                     ");
        System.out.println("=======================================================");
        
        for(PesananItem item : pesanan.getDaftarItem()){
            System.out.printf("%s - %s (x%d) @ %.2f IDR\n", 
                item.getMenu().getKode(), item.getMenu().getNama(), item.getJumlah(), item.getMenu().getHarga());
            System.out.printf("  Subtotal: %.2f IDR | Pajak: %.2f IDR\n", 
                item.getSubtotal(), item.getPajak());
        }

        System.out.println("-------------------------------------------------------");
        System.out.printf("Total Harga (Tanpa Pajak) : %.2f IDR\n", totalSebelumPajak);
        System.out.printf("Total Harga (Dengan Pajak): %.2f IDR\n", totalDenganPajak);
        System.out.printf("Diskon (%s)             : -%.2f IDR\n", metode.getNama(), diskon);
        if(admin > 0) {
            System.out.printf("Biaya Admin               : +%.2f IDR\n", admin);
        } else if (poinDigunakan > 0) {
            System.out.printf("Potongan Poin (%d poin)   : -%.2f IDR\n", poinDigunakan, potonganPoin);
        }
        
        System.out.println("-------------------------------------------------------");
        System.out.printf("TOTAL TAGIHAN (IDR)       : %.2f IDR\n", tagihanIDR);
        
        double totalKonversi = mataUang.konversiDariIDR(tagihanIDR);
        System.out.printf("TOTAL BAYAR (%s)          : %.2f %s\n", 
            mataUang.getNamaUang(), totalKonversi, mataUang.getNamaUang());

        if (member != null) {
            System.out.println("-------------------------------------------------------");
            System.out.printf("Member                    : %s (%s)%n", member.getNama(), member.getKodeMember());
            System.out.printf("Poin digunakan            : %d poin%n", poinDigunakan);
            System.out.printf("Poin sisa                 : %d poin%n", member.getPoin());
        }

        System.out.println("=======================================================");
        System.out.println("        Terima kasih dan silakan datang kembali        ");
        System.out.println("=======================================================");
    }
}