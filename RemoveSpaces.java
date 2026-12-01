package strings;

public class RemoveSpaces {
  public static void main(String[] args) {
	String s1="  Hello  world  how are  you  ";
	
	System.out.println(s1);
	
	//trim() method removes spaces at begining and at the end of the string
	s1=s1.trim();
	System.out.println(s1);
	
	
	//replaceAll(old char,new char)--> this method removes spaces inbetween the string
	s1=s1.replaceAll(" ", "");
	System.out.println(s1);
	
	//after using all these methods we need to store back to the same reference 
	
}
}
