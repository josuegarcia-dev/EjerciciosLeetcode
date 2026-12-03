package Lote2;

public class ValidPalindrome {
	public boolean isPalindrome(String s) {
        s=s.toLowerCase();
        s=s.trim();
        s=s.replace(" ","" );
		int k=s.length()-1;
        boolean pal=true;
        int i=0;
        while(i<k) {
        	if(!Character.isLetterOrDigit(s.charAt(i))) i++;
        	if(!Character.isLetterOrDigit(s.charAt(k))) k--;
        	if(s.charAt(i)!=s.charAt(k)) pal=false;
        	k--;
            i++;
        }
        return pal;
    }
}
