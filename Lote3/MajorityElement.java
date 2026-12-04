package Lote3;

import java.util.Arrays;

public class MajorityElement {
	public int majorityElement(int[] nums) {
        Arrays.sort(nums);
        int der=nums.length-1;
        int res=0;
        for(int i=0; i<nums.length;i++) {
        	if(nums[i]==nums[der]) res=nums[i];
        	der--;
        }
        return res;
    }
}
