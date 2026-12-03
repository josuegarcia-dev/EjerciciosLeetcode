package Lote2;

import java.util.Arrays;

public class MergeSortedArray {
	public void merge(int[] nums1, int m, int[] nums2, int n) {	
		int[] nums11=new int[m];
		int[] nums12=new int[n];
		for(int i=0; i<m;i++) nums11[i]=nums1[i];
		for(int i=0; i<n;i++) nums12[i]=nums2[i];
		int[] res=new int[nums11.length+nums12.length];
		System.arraycopy(nums11, 0, res, 0, nums11.length);
		System.arraycopy(nums12, 0, res, nums11.length, nums12.length);
		Arrays.sort(res);
		for(int i=0; i<nums1.length;i++) {
			nums1[i]=res[i];
		}
    }
}
