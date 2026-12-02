package strings;

public class SumOfTwoStrings {
public static void main(String[] args) {
	
	String s1="123";
	String s2="456";
	
	StringBuffer sf1=new StringBuffer(s1);
	String sfb1=new String(sf1.reverse());
	System.out.println(sfb1);
	
	StringBuffer sf2=new StringBuffer(s2);
	String sbf2=new String(sf2.reverse());
	System.out.println(sbf2);
	
	int a=Integer.parseInt(sfb1);
	int b=Integer.parseInt(sbf2);
	
	int c= a+b; //c is in integer type
	System.out.println(c);
	String s4=""+c;  //converting integer to string by concatenating
	
	
	StringBuffer sf3=new StringBuffer(s4);
	System.out.println(sf3.reverse());
	
	
	
	
//	String sbf3=new String( sf3.reverse());
//	System.out.println(sbf3);
//	
}
}
