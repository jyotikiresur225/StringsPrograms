package strings;

public class SmallestWord {
	public static void main(String[] args) {
		String s1="He is a software developer";
		
		String[] str=s1.split(" ");
		
		String small=""; //large variable storing empty variable
		
		for(int i=0;i<str.length;i++)
		{
			if(str[i].length()<small.length())
			{
				small=str[i];
			}
		
		}
		System.out.println("laegest word is:"+small);
	}

}
