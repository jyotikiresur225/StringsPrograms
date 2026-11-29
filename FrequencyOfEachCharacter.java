package strings;

public class FrequencyOfEachCharacter {
   public static void main(String[] args) {
	String str="ABBCCAaaabbbcd";
	isFrequency(str);
	
}
   public static void isFrequency(String str)
   {
	   int[] count=new int[128];         
	   for(int i=0;i<str.length();i++)
	   {
		 char ch=str.charAt(i);
		 count[ch]++;               //character will be converted to ascii value and count will be increased
	   }
	   for(int i=0;i<count.length;i++)
	   {
		   if(count[i]!=0)
			   System.out.println((char)(i)+"--->"+count[i]);   //converting back to character to print 
	   }
   }
}
