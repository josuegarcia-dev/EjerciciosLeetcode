package Lote5;

public class MaxConsecutivesOnes {
	public int findMaxConsecutiveOnes(int[] nums) {
        int con=0;
        int conme=0;
        for(int i=0;i<nums.length;i++) {
        	if(nums[i]==1) con++;
        	if (nums[i]==0||i==nums.length-1) {
        		if(con>conme) {
        			conme=con;
        			con=0;
        		}
        		if(con==conme) {
        			conme=con;
        			con=0;
        		}
        		if(con<conme) con=0;
        	}
        }
        return conme;
    }
}
