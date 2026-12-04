package Lote3;

public class ExcelSheetColumnNumber {
	
	
	public static int titleToNumber(String columnTitle) {
		boolean f= false;
		int num=0;
        while(f==false) {
        	if(columnTitle.equals(convertToTitle(num))) {
        		f=true;
        	}
        	num++;
        }
        return num-1;
    }
	
	public static String convertToTitle(int columnNumber) {
	    int resin;
	    String res="";
	    String re="";
	    while(columnNumber>0) {
	    	columnNumber--;
	    	resin=columnNumber%26;
	    	if(resin==0) re+="A";
	    	if(resin==1) re+="B";
	    	if(resin==2) re+="C";
	    	if(resin==3) re+="D";
	    	if(resin==4) re+="E";
	    	if(resin==5) re+="F";
	    	if(resin==6) re+="G";
	    	if(resin==7) re+="H";
	    	if(resin==8) re+="I";
	    	if(resin==9) re+="J";
	    	if(resin==10) re+="K";
	    	if(resin==11) re+="L";
	    	if(resin==12) re+="M";
	    	if(resin==13) re+="N";
	    	if(resin==14) re+="O";
	    	if(resin==15) re+="P";
	    	if(resin==16) re+="Q";
	    	if(resin==17) re+="R";
	    	if(resin==18) re+="S";
	    	if(resin==19) re+="T";
	    	if(resin==20) re+="U";
	    	if(resin==21) re+="V";
	    	if(resin==22) re+="W";
	    	if(resin==23) re+="X";
	    	if(resin==24) re+="Y";
	    	if(resin==25) re+="Z";
	    	columnNumber/=26;
	    }
	    for(int i=re.length()-1;i>=0;i--) res+=re.charAt(i);
	    return res;
    }
}
