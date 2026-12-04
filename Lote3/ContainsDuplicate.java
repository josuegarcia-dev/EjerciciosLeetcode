package Lote3;

public class ContainsDuplicate {
	public boolean containsDuplicate(int[] nums) {
		boolean com= false;
		for(int i=0; i<nums.length; i++) for(int j=i+1;j<nums.length;j++) if(nums[i]==nums[j]) com = true;
		return com;
	}
}
