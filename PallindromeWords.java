package strings;

public class PallindromeWords {
 public static void main(String[] args) {
	
	 String s1="madam arora teaches malayalam";
	 
	 String[] str=s1.split(" ");
	 for(int i=0;i<str.length;i++)   //to traverse the string array ti take out each string in the array
	 {
		 if(isPallindrome(str[i])==true)
		 {
			 System.out.println(str[i]);
		 }
	 }
}
 
 public static boolean isPallindrome(String s)
 {
	 char[] ch=s.toCharArray();
	 int i=0;
	 int j=ch.length-1;
	while(i<j)
	 {
		if(ch[i]!=ch[j])
			return false;
		i++;
		j--;
	 }
	return true ;
 }
}
