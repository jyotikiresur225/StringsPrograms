package strings;

public class StringToInteger {
	public static void main(String[] args) {
		String str="1234";
		
		char[] ch=str.toCharArray();
		int num=0;
		for(int i=0;i<ch.length;i++)
			
		{
			if(str.charAt(i)>='0'&& str.charAt(i)<='9') {
			
			num=num*10+(str.charAt(i)-48);
			}
			
			
		}
		System.out.print((num));
		
	}

}
