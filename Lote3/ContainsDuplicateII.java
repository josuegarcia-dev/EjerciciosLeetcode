package Lote3;

public class ContainsDuplicateII {
	public boolean containsNearbyDuplicate(int[] nums, int k) {
		boolean com= false;
		for(int i=0; i<nums.length; i++) for(int j=i+1;j<nums.length;j++) if(nums[i]==nums[j]&&Math.abs(i-j)<=k) com = true;
		return com;
    }
}
