package Lote4;

public class IntersectionOfTwoArrays {
	public int[] intersection(int[] nums1, int[] nums2) {
		String nums1s="";
		String nums2s="";
		String alm="";
		for(int i=0; i<nums1.length;i++) nums1s+=Integer.toString(nums1[i]);
		for(int i=0; i<nums2.length;i++) nums2s+=Integer.toString(nums2[i]);
		for(int i=0; i<nums1s.length();i++) for(int j=0; j<nums2s.length(); j++) if(nums1s.charAt(i)==nums2s.charAt(j)&&!alm.contains(Character.toString(nums1s.charAt(i)))) alm+=nums1s.charAt(i);
		int[] res=new int[alm.length()];
		for(int i=0; i<res.length;i++) res[i]=alm.charAt(i)-48;
		return res;
    }
}
