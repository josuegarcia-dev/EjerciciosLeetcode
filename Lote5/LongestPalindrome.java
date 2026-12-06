package Lote5;

public class LongestPalindrome {
	 public int longestPalindrome(String s) {
	        StringBuilder sm1=new StringBuilder(s);
	        while(posiblePalindromo(sm1.toString())==false) {
	            for(int i=0;i<sm1.length();i++) {
	                int cont=0;
	                for(int j=0;j<sm1.length();j++) {
	                    if(sm1.charAt(i)==sm1.charAt(j)) cont++;
	                }
	                if(cont%2!=0) {
	                    sm1.deleteCharAt(i);
	                    break;
	                }
	            }
	        }
	        return sm1.length();
	    }

	    public static boolean posiblePalindromo(String s) {
	        StringBuilder s2=new StringBuilder(s);
	        for(int i=0;i<s2.length();i++) {
	            if(s2.charAt(i)==' ') continue;
	            for(int j=i+1;j<s2.length();j++) {
	                if(s2.charAt(i)==s2.charAt(j)&&i!=j) {
	                    s2.setCharAt(i,' ');
	                    s2.setCharAt(j,' ');
	                    break;
	                }
	            }
	        }
	        int sob=0;
	        for(int i=0;i<s2.length();i++) {
	            if(s2.charAt(i)!=' ') sob++;
	        }
	        if(sob==0 || sob==1) return true;
	        else return false;
	    }
}

