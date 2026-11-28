package strings;

public class FirstWordToUpperCase {
 public static void main(String[] args) {
	String str="apple bat cat";
	
	isFirstCharToUpperCase(str);
}
 public static void isFirstCharToUpperCase(String str)
 {
	 char[] ch=str.toCharArray();
	 for(int i=0;i<ch.length;i++)
	 {
		 if((i==0 && ch[i]!=' ')||(ch[i]!=' ' && ch[i-1 ]==' '))
{
	if(ch[i]>='a'&&ch[i]<='z')
		ch[i]=(char)(ch[i]-32);
}
	 }
	 String s= new String(ch);
	 System.out.println(s);
 }
 
}
