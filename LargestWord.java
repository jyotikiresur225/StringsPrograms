package strings;

public class LargestWord {
 public static void main(String[] args) {
	String s1="He is a software developer";
	
	String[] str=s1.split(" ");
	
	String large=""; //large variable storing empty variable
	
	for(int i=0;i<str.length;i++)
	{
		if(str[i].length()>large.length())
		{
			large=str[i];
		}
	
	}
	System.out.println("laegest word is:"+large);
}
}

//String s1="He is a software developer asdfghjkl";
//if(str[i].length()>=large.length())
//laegest word is:asdfghjkl
