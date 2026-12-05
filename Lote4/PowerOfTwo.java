package Lote4;

public class PowerOfTwo {
	public boolean isPowerOfTwo(int n) {
        boolean est=false;
        for(int i=0; i<31; i++) if(Math.powExact(2, i)==n) est=true;
        return est;
    }
}
