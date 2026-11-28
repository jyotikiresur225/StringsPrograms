package strings;

public class LengthOfTheStringWithoutUsingLengthMethod {

	public static void main(String[] args) {
		String str="hello";
		char[] ch=str.toCharArray();
		// here we are converted the string to array using toCharArray method and the String got converted to array then using length variable we got number of characters
		System.out.println(ch.length); //length it is variable of array 
	}
}

//strings---> length is method
//array-----> length is variable
