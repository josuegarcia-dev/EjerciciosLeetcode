package Lote1;

public class LongestCommonPrefix {
	public String longestCommonPrefix(String[] strs) {
		int num=strs.length-1;
		String res="";
		String res2="";
		String var;
		if(num==0) return strs[0];
		for(int i=0;i<strs.length;i++) {
			var=strs[i];
			res2=res;
			res="";
			if(i==0) {
				for(int j=0;j<var.length()&&j<strs[1].length();j++) {
					if(var.charAt(j)==strs[1].charAt(j)) {
						res+=var.charAt(j);
					} else {
						break;
					}
				}
			} else {
				for(int j=0;j<res2.length()&&j<var.length();j++) {
					if(var.charAt(j)==res2.charAt(j)) res+=var.charAt(j);
					else break;
				}
			}
		}
		return res;
    }	
}
