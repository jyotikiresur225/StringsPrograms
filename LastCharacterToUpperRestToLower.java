package strings;

public class LastCharacterToUpperRestToLower {
public static void main(String[] args) 
{


	
		String str="APPLe BAt CAt";    //APPLe BAt CAt=applE baT caT,applE baT caT=applE baT caT
		String s=isToLower(str);     //storing the returned method inside s
		LastWordToUpperCase.isLastCharToUpperCase(s); //passing s to convert LasttWordToUpperCase by calling the method
		
	}
	 public static String isToLower(String str)
	 {
		 char[] ch=str.toCharArray(); //converting string to character array
		 for(int i=0;i<ch.length;i++)
			 if(ch[i]>='A'&& ch[i]<='Z')
			 
		 {
			 ch[i]=(char)(ch[i]+32);    //converting to lower case
		 }
			 
		 String s=new String(ch);   //converting array back to string
		return s; // 	isTOLower method must be returned to main method 
	 }
	
}

