package Lote6;

public class ReverseInteger {
    public int reverse(int x) {
    String x1=Integer.toString(x);
    StringBuilder x2=new StringBuilder(x1);
    StringBuilder sgn=new StringBuilder("-");
    StringBuilder res=new StringBuilder("");
    boolean est=false;
    if(x1.charAt(0)=='-') {
    	est=true;
    	x2=x2.delete(0, 1);
    }
    for(int i=x2.length()-1;i>=0;i--) res.append(x2.charAt(i));
    if(est) res=sgn.append(res);
    int fin=Integer.parseInt(res.toString());
    return fin;
    }
}
