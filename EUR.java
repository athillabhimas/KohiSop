package KohiSop;
public class EUR implements MataUang {

    @Override
    public double konversiDariIDR(double nominalIDR) {
        return nominalIDR / 14.0;
    }

    @Override
    public String getNamaUang() {
        return "EUR";
    }
}