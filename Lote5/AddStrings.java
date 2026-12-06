package Lote5;

public class AddStrings {
	public String addStrings(String num1, String num2) {
        int num1i=Integer.parseInt(num1);
        int num2i=Integer.parseInt(num2);
        int res=num1i+num2i;
        String resu=Integer.toString(res);
        return resu;
    }
}
