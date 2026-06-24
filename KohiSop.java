package KohiSop;
import java.util.*;

public class KohiSop {

    static List<Minuman> daftarMinuman = new ArrayList<>();
    static List<Makanan> daftarMakanan = new ArrayList<>();

    static List<PesananItem> pilihanMinuman = new ArrayList<>();
    static List<PesananItem> pilihanMakanan = new ArrayList<>();

    static TimDapur timDapur = new TimDapur();
    static int jumlahPelanggan = 0;

    static void initMenu() {
        daftarMinuman.add(new Minuman("A1", "Caffe Latte", 46));
        daftarMinuman.add(new Minuman("A2", "Cappuccino", 46));
        daftarMinuman.add(new Minuman("E1", "Caffe Americano", 37));
        daftarMinuman.add(new Minuman("E2", "Caffe Mocha", 55));
        daftarMinuman.add(new Minuman("E3", "Caramel Macchiato", 59));
        daftarMinuman.add(new Minuman("E4", "Asian Dolce Latte", 55));
        daftarMinuman.add(new Minuman("E5", "Double Shots Iced Shaken Espresso", 50));
        daftarMinuman.add(new Minuman("B1", "Freshly Brewed Coffee", 23));
        daftarMinuman.add(new Minuman("B2", "Vanilla Sweet Cream Cold Brew", 50));
        daftarMinuman.add(new Minuman("B3", "Cold Brew", 44));

        daftarMakanan.add(new Makanan("M1", "Petemania Pizza", 112));
        daftarMakanan.add(new Makanan("M2", "Mie Rebus Super Mario", 35));
        daftarMakanan.add(new Makanan("M3", "Ayam Bakar Goreng Rebus Spesial", 72));
        daftarMakanan.add(new Makanan("M4", "Soto Kambing Iga Guling", 124));
        daftarMakanan.add(new Makanan("S1", "Singkong Bakar A La Carte", 37));
        daftarMakanan.add(new Makanan("S2", "Ubi Cilembu Bakar Arang", 58));
        daftarMakanan.add(new Makanan("S3", "Tempe Mendoan", 18));
        daftarMakanan.add(new Makanan("S4", "Tahu Bakso Extra Telur", 28));
    }

    static void tampilkanMenu() {
        System.out.println("\n=======================================================");
        System.out.println("              SELAMAT DATANG DI KOHISOP               ");
        System.out.println("=======================================================");
        System.out.printf("%-6s %-38s %s%n", "Kode", "Menu Minuman", "Harga (Rp)");
        System.out.println("-------------------------------------------------------");
        for (Minuman m : daftarMinuman)
            System.out.printf("%-6s %-38s %.0f%n", m.getKode(), m.getNama(), m.getHarga());
        System.out.println("-------------------------------------------------------");
        System.out.printf("%-6s %-38s %s%n", "Kode", "Menu Makanan", "Harga (Rp)");
        System.out.println("-------------------------------------------------------");
        for (Makanan m : daftarMakanan)
            System.out.printf("%-6s %-38s %.0f%n", m.getKode(), m.getNama(), m.getHarga());
        System.out.println("=======================================================");
    }

    static Menu cariMenu(String kode) {
        for (Minuman m : daftarMinuman)
            if (m.getKode().equalsIgnoreCase(kode)) return m;
        for (Makanan m : daftarMakanan)
            if (m.getKode().equalsIgnoreCase(kode)) return m;
        return null;
    }

    static void bubbleSort(List<PesananItem> items) {
        int n = items.size();
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (items.get(j).getMenu().getHarga() > items.get(j + 1).getMenu().getHarga()) {
                    PesananItem temp = items.get(j);
                    items.set(j, items.get(j + 1));
                    items.set(j + 1, temp);
                }
            }
        }
    }

    public static void tampilkanPesananSementara(List<PesananItem> pilihanMinuman, List<PesananItem> pilihanMakanan) {
        System.out.println("\nPesanan kamu:");

        bubbleSort(pilihanMinuman);
        bubbleSort(pilihanMakanan);

        if (!pilihanMinuman.isEmpty()) {
            System.out.println("----------------------------------------------------------------");
            System.out.printf("  %-6s %-34s %-12s %s%n", "Kode", "Minuman", "Harga (Rp)", "Kuantitas");
            System.out.println("----------------------------------------------------------------");
            for (PesananItem item : pilihanMinuman) {
                System.out.printf("  %-6s %-34s %-16.0f %d %n", item.getMenu().getKode(), item.getMenu().getNama(), item.getMenu().getHarga(), item.getJumlah());
            }
        }
        if (!pilihanMakanan.isEmpty()) {
            System.out.println("----------------------------------------------------------------");
            System.out.printf("  %-6s %-34s %-12s %s%n", "Kode", "Makanan", "Harga (Rp)", "Kuantitas");
            System.out.println("----------------------------------------------------------------");
            for (PesananItem item : pilihanMakanan) {
                System.out.printf("  %-6s %-34s %-16.0f %d %n", item.getMenu().getKode(), item.getMenu().getNama(), item.getMenu().getHarga(), item.getJumlah());
            }
        }
    }

    static Pesanan inputPesanan(Scanner sc) {

        System.out.println("\nSilakan pilih menu dengan memasukkan kode");
        System.out.println("Ketik 'DONE' kalau sudah selesai, atau 'CC' untuk membatalkan pesanan");

        while (true) {
            boolean minumanPenuh = pilihanMinuman.size() >= 5;
            boolean makananPenuh = pilihanMakanan.size() >= 5;

            if (minumanPenuh && makananPenuh) {
                System.out.println("Pesanan sudah penuh (5 minuman & 5 makanan)");
                break;
            }

            System.out.print("\nKode menu: ");
            String input = sc.nextLine().trim().toUpperCase();

            if (input.equals("CC")) {
                System.out.println("Pesanan dibatalkan. Sampai jumpa!");
                System.exit(0);
            }

            if (input.equals("DONE")) {
                if (pilihanMinuman.isEmpty() && pilihanMakanan.isEmpty()) {
                    System.out.println("Kamu belum memilih menu");
                    continue;
                }
                break;
            }

            Menu menu = cariMenu(input);
            if (menu == null) {
                System.out.println("Kode '" + input + "' tidak ada di menu");
                continue;
            }

            boolean sudahAda = false;
            if (menu instanceof Minuman) {
                for (PesananItem item : pilihanMinuman) if (item.getMenu().getKode().equals(menu.getKode())) { sudahAda = true; break; }
                if (sudahAda) { System.out.println(menu.getNama() + " sudah ada di pesanan"); continue; }
                if (minumanPenuh) { System.out.println("Maksimal 5 jenis minuman"); continue; }
                pilihanMinuman.add(new PesananItem(menu, 1));
            } else {
                for (PesananItem item : pilihanMakanan) if (item.getMenu().getKode().equals(menu.getKode())) { sudahAda = true; break; }
                if (sudahAda) { System.out.println(menu.getNama() + " sudah ada di pesanan"); continue; }
                if (makananPenuh) { System.out.println("Maksimal 5 jenis makanan"); continue; }
                pilihanMakanan.add(new PesananItem(menu, 1));
            }

            System.out.println(menu.getNama() + " ditambahkan!");
        }

        System.out.println("\nmasukkan berapa porsi untuk tiap item");
        System.out.println("(Enter = 1 porsi, '0' atau 'S' untuk skip, 'CC' untuk batalkan semua)");

        Pesanan pesanan = new Pesanan();

        for (PesananItem item : pilihanMinuman) {
            int qty = inputKuantitas(sc, item.getMenu(), 3);
            if (qty > 0) {
                item.setJumlah(qty);
                pesanan.tambahItem(item.getMenu(), qty);
            }
        }

        for (PesananItem item : pilihanMakanan) {
            int qty = inputKuantitas(sc, item.getMenu(), 2);
            if (qty > 0) {
                item.setJumlah(qty);
                pesanan.tambahItem(item.getMenu(), qty);
            }
        }

        if (pesanan.getDaftarItem().isEmpty()) {
            System.out.println("Semua item di-skip. Tidak ada yang dipesan");
            System.exit(0);
        }

        return pesanan;
    }

    static int inputKuantitas(Scanner sc, Menu menu, int maks) {
        while (true) {
            System.out.printf("  %s - %s (1-%d porsi): ", menu.getKode(), menu.getNama(), maks);
            String input = sc.nextLine().trim();

            if (input.equalsIgnoreCase("CC")) {
                System.out.println("Pesanan dibatalkan. Sampai jumpa!");
                System.exit(0);
            }

            if (input.isEmpty()) return 1;

            if (input.equalsIgnoreCase("S") || input.equals("0")) {
                System.out.println("  " + menu.getNama() + " dilewati");
                return 0;
            }

            try {
                int qty = Integer.parseInt(input);
                if (qty < 0) {
                    System.out.println("  Jumlah tidak boleh negatif");
                } else if (qty > maks) {
                    System.out.println("  Maksimal " + maks + " porsi untuk item ini");
                } else {
                    return qty;
                }
            } catch (NumberFormatException e) {
                System.out.println("  Masukkan angka, 'S' untuk skip, atau 'CC' untuk batal");
            }
        }
    }

    static MetodePembayaran pilihMetodePembayaran(Scanner sc) {
        System.out.println("\nMau bayar pakai apa?");
        System.out.println("  1. Tunai");
        System.out.println("  2. QRIS    (diskon 5%)");
        System.out.println("  3. eMoney  (diskon 7%, biaya admin Rp20)");

        while (true) {
            System.out.print("Pilihan (1/2/3): ");
            String input = sc.nextLine().trim();
            switch (input) {
                case "1": return new Tunai();
                case "2": return new QRIS();
                case "3": return new Emoney();
            }
        }
    }

    static MataUang pilihMataUang(Scanner sc) {
        System.out.println("\nIngin membayar dengan mata uang apa?");
        System.out.println("  1. IDR");
        System.out.println("  2. USD  (1 USD = 15 IDR)");
        System.out.println("  3. JPY  (10 JPY = 1 IDR)");
        System.out.println("  4. MYR  (1 MYR = 4 IDR)");
        System.out.println("  5. EUR  (1 EUR = 14 IDR)");

        while (true) {
            System.out.print("Pilihan (1-5): ");
            String input = sc.nextLine().trim();
            switch (input) {
                case "1": return new IDR();
                case "2": return new USD();
                case "3": return new JPY();
                case "4": return new MYR();
                case "5": return new EUR();
            }
        }
    }

    static double inputSaldo(Scanner sc, String namaMetode) {
        while (true) {
            System.out.print("Berapa saldo " + namaMetode + " (IDR)? ");
            String input = sc.nextLine().trim();
            try {
                double saldo = Double.parseDouble(input);
                if (saldo < 0) {
                    System.out.println("Saldo tidak boleh negatif");
                } else {
                    return saldo;
                }
            } catch (NumberFormatException e) {
                System.out.println("Masukkan angka");
            }
        }
    }

    static Membership inputMember(Scanner in) {
        System.out.print("\nMasukkan nama untuk mendapatkan membership (enter untuk skip): ");
        String nama = in.nextLine().trim();
        if (nama.isEmpty()) {
            return null;
        }

        Membership member = DaftarMember.cariMember(nama);
        if (member == null) {
            System.out.println("Nama '" + nama + "' tidak ditemukan di daftar member");
            System.out.print("Apakah ingin mendaftar sebagai member baru? (iya/tidak): ");
            String input = in.nextLine().trim().toLowerCase();
            if (input.equals("iya")) {
                member = new Membership(nama);
                DaftarMember.tambahMembership(member);
                System.out.println("Anda sekarang resmi menjadi member dengan kode: " + member.getKodeMember());
            } else {
                System.out.println("Tidak mendaftar sebagai member, melanjutkan transaksi.");
                return null;
            }
        } else {
            System.out.println("Anda sudah menjadi member, " + member.getNama() + " Anda memiliki " + member.getPoin() + " poin.");
        }
        return member;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        initMenu();

        while (true) {
            pilihanMinuman = new ArrayList<>();
            pilihanMakanan = new ArrayList<>();

            tampilkanMenu();

            Pesanan pesanan = inputPesanan(sc);
            tampilkanPesananSementara(pilihanMinuman, pilihanMakanan);

            MetodePembayaran metode = pilihMetodePembayaran(sc);

            double saldo = Double.MAX_VALUE;
            if (metode instanceof QRIS || metode instanceof Emoney) {
                saldo = inputSaldo(sc, metode.getNama());
            }

            MataUang mataUang = pilihMataUang(sc);

            Transaksi transaksi = new Transaksi(pesanan, metode, mataUang);
            Membership member = inputMember(sc);
            transaksi.displayStruk(saldo, member);

            timDapur.tambahPesanan(pesanan);
            jumlahPelanggan++;

            System.out.printf("%n[Pelanggan ke-%d sudah dilayani]%n", jumlahPelanggan);

            if (jumlahPelanggan % 3 == 0) {
                System.out.println("\n>> Kasir sudah melayani 3 pelanggan, Pesanan dikirim ke tim dapur");
                timDapur.tampilkanProsesDapur();
                timDapur = new TimDapur();
            }

            System.out.print("\nAnda pelanggan berikutnya? (iya/tidak): ");
            String lanjut = sc.nextLine().trim().toLowerCase();
            if (lanjut.equals("iya")) {
                int sisa = jumlahPelanggan % 3;
                if (sisa != 0) {
                    System.out.println("\n>> Kasir tutup. Memproses sisa " + sisa + " pesanan ke tim dapur");
                    timDapur.tampilkanProsesDapur();
                }
                System.out.println("\nKasir tutup. Sampai jumpa!");
                break;
            }
            
        }
        

        sc.close();
    }
}