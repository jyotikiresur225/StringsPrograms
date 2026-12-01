package strings;

public class LastWordToUpperCase {
 public static void main(String[] args) 
 {
		String str="apple bat cat"; //applE baT caT=applE baT caT, apple bat cat=applE baT caT
		
		isLastCharToUpperCase(str);
	}
	 public static void isLastCharToUpperCase(String str)
	 {
		 char[] ch=str.toCharArray();
		 for(int i=0;i<ch.length;i++)
		 {
			 if((i==ch.length-1&& ch[i]!=' ')||(ch[i]!=' ' && ch[i+1 ]==' '))
	{
		if(ch[i]>='a'&&ch[i]<='z')
			ch[i]=(char)(ch[i]-32);
	}
		 }
		 String s= new String(ch);
		 System.out.println(s);
	 }
	
}

