package Lote1;

public class TwoSum {
	
	 public static int[] twoSum(int[] nums, int target) {
	    	
	    	int [] res = new int[2];
	    	
	    	boolean gg=false;
	    	
	        for(int i=0; i<nums.length;i++) {
	        	
	        	for(int j=i+1; j<nums.length;j++) {
	        		
	        		if(nums[i]+nums[j]==target) {
	        			
	        			res[0]=i;
	        			
	        			res[1]=j;
	        			
	        			gg=true;
	        			
	        			break;
	        		}
	        			
	        	}
	        	
	        	if(gg) break;
	        	
	        }
	        
	        return res;
	        
	    }


}