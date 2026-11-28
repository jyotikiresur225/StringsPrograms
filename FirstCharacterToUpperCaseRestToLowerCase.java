package strings;

public class FirstCharacterToUpperCaseRestToLowerCase {

	public static void main(String[] args) 
	{
		String str="apPLE bAT cAT";    //abcde,ABCDE&*@=abcde
		String s=isToLower(str);     //storing the returned method inside s
		FirstWordToUpperCase.isFirstCharToUpperCase(s); //passing s to convert FirstWordToUpperCase
		
	}
	 public static String isToLower(String str)
	 {
		 char[] ch=str.toCharArray(); //converting string to character array
		 for(int i=0;i<ch.length;i++)
			 if(ch[i]>='A'&& ch[i]<='Z')
			 
		 {
			 ch[i]=(char)(ch[i]+32);    //converting to upper case
		 }
			 
		 String s=new String(ch);   //converting array back to string
		return s; // 	isTOLowe method must be returned to main method 
	 }
		
		
	}
	
	

