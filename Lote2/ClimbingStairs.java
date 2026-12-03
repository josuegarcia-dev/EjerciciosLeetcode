package Lote2;

public class ClimbingStairs {
	public static int climbStairs(int n) {
        if(n==1) return 1;
        return 1+climbStairs(n-1);
    }
}
