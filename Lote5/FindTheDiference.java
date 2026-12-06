package Lote5;

public class FindTheDiference {
	public char findTheDifference(String s, String t) {
    	char res=' ';
    	for (int i=0; i<t.length();i++) {
			if(!s.contains(Character.toString(t.charAt(i)))) res=t.charAt(i);
		}
    	return res;
    }
}
