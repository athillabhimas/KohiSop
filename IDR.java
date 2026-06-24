package KohiSop;
public class IDR implements MataUang {

    @Override
    public double konversiDariIDR(double nominalIDR) {
        return nominalIDR;
    }

    @Override
    public String getNamaUang() {
        return "IDR";
    }
}