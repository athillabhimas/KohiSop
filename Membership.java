package KohiSop;
import java.util.Random;

public class Membership {
    protected String kodeMember;
    protected String nama;
    protected int poin;

    public Membership(String nama) {
        this.kodeMember = setKodeMember();
        this.nama = nama;
        this.poin = 0;
    }

    private String setKodeMember() {
        String chars = "ABCDEF0123456789";
        Random kode = new Random();
        StringBuilder kodeMember = new StringBuilder();
        for (int i = 0; i < 6; i++) {
            kodeMember.append(chars.charAt(kode.nextInt(chars.length())));
        }
        return kodeMember.toString();
    }

    public String getKodeMember() {
        return kodeMember;
    }

    public String getNama() {
        return nama;
    }

    public int getPoin() {
        return poin;
    }

    public void tambahPoin(int jumlah) {
        this.poin += jumlah;
    }

    public void kurangiPoin(int jumlah) {
        this.poin = Math.max(0, this.poin - jumlah);
    }


}
