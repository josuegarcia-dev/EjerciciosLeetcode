package Lote1;

public class PalindromeNumber {
	public boolean isPalindrome(int x) {
        boolean simn=true;
        String sx=Integer.toString(x);
        int j=sx.length()-1;
        for(int i=0; i<sx.length();i++) {
        	if(sx.charAt(i)!=sx.charAt(j)) simn=false;
        	j--;
        }
        return simn;
    }
}
