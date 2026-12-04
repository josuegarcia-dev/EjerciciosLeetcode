package Lote3;

public class ReverseBits {
	public class Solution {
	    public int reverseBits(int n) {
	        String numb=Integer.toBinaryString(n);
	        String numv="";
	        while(numb.length()<32) numb='0'+numb;
	        for(int i=numb.length()-1;i>=0;i--) numv+=numb.charAt(i);
	        long num=Long.parseLong(numv,2);
	        return (int)num;
	    }
	}
}
