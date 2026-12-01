package strings;

import java.util.Scanner;

public class AnagramString {
  public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter the first string");
	String str1=sc.nextLine();
	System.out.println("Enter the second string");
	String str2=sc.nextLine();
	
	if(isAnagram(str1,str2)==true)
		System.out.println("Strings are anagram");
	else
		System.out.println("strings are not anagram");
	sc.close();
}
  public static boolean isAnagram(String str1,String str2)
  {
	  if(str1.length()==str2.length())
	  {
		  int[] count1=FrequencyIrrespectiveOfCase.isFrequency(str1);
		  int[] count2=FrequencyIrrespectiveOfCase.isFrequency(str2);
		  
		 for(int i=0;i<count1.length;i++)
		 {
			 if(count1[i]!=count2[i])
				 return false;
			  
		  
	  }
	  return true;
  }
  else
	  return false;
  
}
}

