package strings;

public class CheckPallindromeString {
  public static void main(String[] args) {
	String str="LEVEL";
	
	isPallindrome(str);
	if(isPallindrome(str)==true)
		System.out.println("it is a pallindrome string");
	else
		System.out.println("it is not a pallindrome string");
}
  public static boolean isPallindrome(String str)
  {
	  char[] ch=str.toCharArray();
	  int i=0;
	  int j=ch.length-1;
	  
	  while(i<j)
	  {
		  if(ch[i]!=ch[j])
			  return false;
		  
		  i++;
		  j--;
	  }
	  return true;
  }
}
