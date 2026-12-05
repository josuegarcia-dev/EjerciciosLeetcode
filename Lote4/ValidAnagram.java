package Lote4;

public class ValidAnagram {
	public boolean isAnagram(String s, String t) {
        if(s.length()!=t.length()) return false;
        String com;
        for(int i=0;i<s.length();i++) {
        	com=Character.toString(s.charAt(i));
        	if(!t.contains(com)) return false;
        }
        return true;
    }
}
