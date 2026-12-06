package Lote5;

public class RunningSumOf1dArray {
	public int[] runningSum(int[] nums) {	
		int[] nuevo=new int[nums.length];
		for(int i=0; i<nums.length;i++) {
			if(i==0)nuevo[i]=nums[i];
			else nuevo[i]=nums[i]+nuevo[i-1];
		}
		return nuevo;
    }
}
