package KohiSop;
public class JPY implements MataUang {

    @Override
    public double konversiDariIDR(double nominalIDR) {
        return nominalIDR * 10.0;
    }

    @Override
    public String getNamaUang() {
        return "JPY";
    }
}