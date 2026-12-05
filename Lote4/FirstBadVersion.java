package Lote4;

public class FirstBadVersion {
	 public int firstBadVersion(int n) {
	        while(isBadVersion(n)) n--;
	        return n+1;
	    }
}
