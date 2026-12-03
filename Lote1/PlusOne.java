package Lote1;

public class PlusOne {
    public int[] plusOne(int[] digits) {
    	StringBuilder numS = new StringBuilder("");
    	for(int e : digits) numS.append(e);
    	int num=Integer.parseInt(numS.toString())+1;
    	String numSe=Integer.toString(num);
    	int[] res =new int[numSe.length()];
    	for(int i=0; i<res.length; i++) res[i]=numSe.charAt(i);
    	for(int i=0; i<res.length;i++) res[i]-=48;
    	return res;
    }
}
