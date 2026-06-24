package KohiSop;

import java.util.*;

public class TimDapur {

    private PriorityQueue<PesananItem> antrianMakanan;

    private Stack<PesananItem> stackMinuman;

    public TimDapur() {
        antrianMakanan = new PriorityQueue<>(
            (a, b) -> Double.compare(b.getMenu().getHarga(), a.getMenu().getHarga())
        );
        stackMinuman = new Stack<>();
    }

    public void tambahPesanan(Pesanan pesanan) {
        for (PesananItem item : pesanan.getDaftarItem()) {
            if (item.getMenu() instanceof Makanan) {
                antrianMakanan.offer(item);
            } else if (item.getMenu() instanceof Minuman) {
                stackMinuman.push(item);
            }
        }
    }

    // Tampilkan urutan proses dapur setelah 3 pelanggan
    public void tampilkanProsesDapur() {
        System.out.println("\n=======================================================");
        System.out.println("           PROSES PESANAN TIM DAPUR                    ");
        System.out.println("=======================================================");

        // --- TIM MAKANAN: Priority Queue (harga tertinggi duluan) ---
        System.out.println("\n=== DAFTAR PROSES MAKANAN ===");
        if (antrianMakanan.isEmpty()) {
            System.out.println("  (Tidak ada pesanan makanan)");
        } else {
            // Poll langsung dari queue asli (sudah selesai dipakai setelah ini)
            int no = 1;
            while (!antrianMakanan.isEmpty()) {
                PesananItem item = antrianMakanan.poll();
                System.out.printf("  %d. %s - Rp%.0f (x%d)%n",
                    no++,
                    item.getMenu().getNama(),
                    item.getMenu().getHarga(),
                    item.getJumlah());
            }
        }

        // --- TIM MINUMAN: Stack (LIFO = Last-Ordered-First-Served) ---
        System.out.println("\n=== DAFTAR PROSES MINUMAN ===");
        if (stackMinuman.isEmpty()) {
            System.out.println("  (Tidak ada pesanan minuman)");
        } else {
            // Pop dari stack: yang paling akhir masuk = keluar duluan
            int no = 1;
            while (!stackMinuman.isEmpty()) {
                PesananItem item = stackMinuman.pop();
                System.out.printf("  %d. %s - Rp%.0f (x%d)%n",
                    no++,
                    item.getMenu().getNama(),
                    item.getMenu().getHarga(),
                    item.getJumlah());
            }
        }

        System.out.println("=======================================================");
    }
}