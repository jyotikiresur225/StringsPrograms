package strings;

public class ReverseEachWordWithoutChangingPosition {
 public static void main(String[] args) {
	 
	String str="Tom and Jerry";
	 isReverseEachWordWithoutChangingPosition(str);
}
 
 public static void isReverseEachWordWithoutChangingPosition(String str)
 {
	 char[] ch=str.toCharArray();
		
		StringBuffer s=new StringBuffer();
		for(int i=0;i<ch.length-1;i++ )
		{
			int l=i;
			
			while(i<ch.length&&ch[i]!=' ')
			{
				
				
				i++;
			}
			int f=i-1;
			while(f>=l)
			{
				s=s.append(ch[f]);
				f--;
			}
			if(i<ch.length)
				s=s.append(' ');
		}
		String s1=new String(s);  //converting stringbuffer object back to string since we want the output in string format
		System.out.println(s1);
 }
}
