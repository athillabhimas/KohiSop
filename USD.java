package KohiSop;
public class USD implements MataUang {

    @Override
    public double konversiDariIDR(double nominalIDR) {
        return nominalIDR / 15.0;
    }

    @Override
    public String getNamaUang() {
        return "USD";
    }
}