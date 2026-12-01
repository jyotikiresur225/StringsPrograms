package strings;

import java.util.Scanner;

public class PanagramString {
  public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("enter the string");
	String str=sc.nextLine();
	
	if(isPanagram(str)==true)
		System.out.println("it is a panagram string");
	else
		System.out.println("not a panagram string");
	sc.close();
}
  public static boolean isPanagram(String str)
  {
	  int[] count = FrequencyIrrespectiveOfCase.isFrequency(str);
	  for(int i=0;i<count.length;i++)
	  {
		  if(count[i]==0)
			  return false;
		  
	  }
	  return true;
	  
  }
}
