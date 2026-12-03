package strings;

public class ToLowerCase {
	public static void main(String[] args) {
		String str="ABCDE";    //abcde,ABCDE&*@=abcde
		isToLower(str);
	}
	 public static void isToLower(String str)
	 {
		 char[] ch=str.toCharArray(); //converting string to character array
		 for(int i=0;i<ch.length;i++)
			 if(ch[i]>='A'&& ch[i]<='Z')
			 
		 {
			 ch[i]=(char)(ch[i]+32);    //converting to upper case
		 }
			 
		 String s=new String(ch);   //converting array back to string
		 System.out.println(s);
	 }
	
	}


