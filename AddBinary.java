package Lote1;

public class AddBinary {
    public String addBinary(String a, String b) {
    	int ad=Integer.parseInt(a,2);
    	int bd=Integer.parseInt(b,2);
    	int sumd=ad+bd;
    	String sums=Integer.toBinaryString(sumd);
    	return sums;
    }
}
