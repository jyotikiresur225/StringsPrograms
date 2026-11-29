package strings;

public class FrequencyOfUpperAndLowerCaseOnly {
 public static void main(String[] args) {
	String str="AABBCDDeFggH123@#";
	int[] count=isFrequency(str);
	
	for(int i=0;i<count.length;i++)
	{
		if(count[i]!=0)
		{
			if(i<26)
				System.out.println((char)(i+65)+"--->"+count[i]);
			else
				System.out.println((char)(i+71)+"--->"+count[i]);
		}
	}
}
 
 public static int[] isFrequency(String str)
 {
	 int[] count=new int[52];
	 for(int i=0;i<str.length();i++)
	 {
		 char ch=str.charAt(i);
		 
		 if(ch>='A'&& ch<='Z')
			 count[ch-65]++;
		 else if(ch>='a'&& ch<='z')
			 count[ch-71]++;
	 }
	 return count;
 }
 
	 
}

