package strings;

public class ReverseGivenString {
 public static void main(String[] args) {
	String str="Hello";
	
	System.out.println("==============1st Approach============");
	String rev=" ";
	for(int i=str.length()-1;i>=0;i--)
	{
		rev=rev+str.charAt(i);
	}
	System.out.println(rev);
	
	System.out.println("===========2st Approach============");
	StringBuffer sb= new StringBuffer(str);
	sb.reverse();
	String s1=new String(sb);
	System.out.println(s1);
	
	System.out.println("============3rd Approach");
	
	char[] ch=str.toCharArray();
	int i=0;
	int j=ch.length-1;
	while(i<j)
	{
		char temp=ch[i];
		ch[i]=ch[j];
		ch[j]=temp;
		i++;
		j--;
	}
	System.out.println(new String(ch));
	
}
}
