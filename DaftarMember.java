package KohiSop;
import java.util.List;
import java.util.ArrayList;

public class DaftarMember {
    private static List<Membership> daftarMembership = new ArrayList<>();

    public DaftarMember() {
        daftarMembership = new ArrayList<>();
    }

    public static void tambahMembership(Membership membership) {
        daftarMembership.add(membership);
    }

    public static Membership cariMember(String nama) {
        for (Membership membership : daftarMembership) {
            if (membership.getNama().equals(nama)) {
                return membership;
            }
        }
        return null; 
    }



}
