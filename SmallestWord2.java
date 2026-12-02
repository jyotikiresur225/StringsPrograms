package strings;

public class SmallestWord2 {
 public static void main(String[] args) {
	 String s1="He is a software developer";
		
		String[] str=s1.split(" ");
		
		String small=str[0]; //small variable storing value at 0th index and comparing with other elements of the string		
		for(int i=0;i<str.length;i++)
		{
			if(str[i].length()<small.length())
			{
				small=str[i];
			}
		
		}
		System.out.println("smallest word is:"+small);
}
}
