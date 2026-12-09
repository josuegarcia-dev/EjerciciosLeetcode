package Lote6;

public class LongestSubstringWithoutRepeatingCharacters {
	public int lengthOfLongestSubstring(String s) {
		String snre="";
		int max=0;
        for(int i=0; i<s.length();i++) {
        	if(!snre.contains(Character.toString(s.charAt(i)))) snre=snre.concat(Character.toString(s.charAt(i)));
        	else {
        		if(snre.length()>=max) max=snre.length();
        		snre="";
        		snre=snre.concat(Character.toString(s.charAt(i)));
        	}
        }
        if(snre.length()>max) max=snre.length();
        return max;
    }
}
