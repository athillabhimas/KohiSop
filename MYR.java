package KohiSop;
public class MYR implements MataUang {

    @Override
    public double konversiDariIDR(double nominalIDR) {
        return nominalIDR / 4.0;
    }

    @Override
    public String getNamaUang() {
        return "MYR";
    }
}