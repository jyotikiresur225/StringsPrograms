package strings;

public class ReverseWordPositions {
	public static void main(String[] args) {
		String str="tom and jerry";
		isWordPosition(str);
	}
	
	public static void isWordPosition(String str)
	{
		char[] ch=str.toCharArray();
		
		StringBuffer s=new StringBuffer();
		for(int i=ch.length-1;i>=0;i--)
		{
			int l=i;
			
			while(i>=0&&ch[i]!=' ')
			{
				i--;
			}
			int f=i+1;
			while(f<=l)
			{
				s=s.append(ch[f]);
				f++;
			}
			if(i>=0)
				s=s.append(' ');
		}
		String s1=new String(s);  //converting stringbuffer object back to string since we want the output in string format
		System.out.println(s1);
	}

}
