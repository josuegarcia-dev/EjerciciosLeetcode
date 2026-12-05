package Lote4;

public class FirstUniqueCharacterInAString {
	public int firstUniqChar(String s) {
	       s=s.trim();
	       s=s.toLowerCase();
	       String est="";
	       for(int i=0;i<s.length();i++) {
	    	   for(int j=0;j<s.length();j++) {
	    		   if(s.charAt(i)==s.charAt(j)&&i!=j&&!est.contains(Character.toString(s.charAt(i)))) est+=s.charAt(i);
	    	   }
	       }
	       int i=0;
	       if(est.length()*2==s.length()) return -1;
	       while(est.contains(Character.toString(s.charAt(i)))) {
	    	   i++;
	       }
	       return i;
	    }
}
