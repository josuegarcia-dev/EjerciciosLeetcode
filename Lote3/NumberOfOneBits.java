package Lote3;

public class NumberOfOneBits {
	public int hammingWeight(int n) {
        String numsb=Integer.toBinaryString(n);
        int con=0;
        for(int i=0;i<numsb.length();i++) if(numsb.charAt(i)=='1') con++;
        return con;
    }
}
