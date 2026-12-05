package Lote4;

import java.util.Arrays;

public class MissignNumber {
	public int missingNumber(int[] nums) {
        Arrays.sort(nums);
        int res=0;
        int n=nums.length;
        for(int i=0; i<nums.length;i++) {
        	if(n!=nums[n-1])res=n;
        	else if(nums[i]!=i) res=i;
        }
        return res;
    }
}
