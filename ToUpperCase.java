package strings;

public class ToUpperCase {
 public static void main(String[] args) {
	String str="abcde";    //ABCDE,abcde&*@=ABCDE
	isToUpper(str);
}
 public static void isToUpper(String str)
 {
	 char[] ch=str.toCharArray(); //converting string to character array
	 for(int i=0;i<ch.length;i++)
		 if(ch[i]>='a'&& ch[i]<='z')
		 {
	 
		 ch[i]=(char)(ch[i]-32);    //converting to upper case
	 
		 }
	 String s=new String(ch);   //converting array back to string
	 System.out.println(s);
 }
}
