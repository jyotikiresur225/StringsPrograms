package strings;

public class CompareTwoStringsWithoutUsingEqualsMethod {

	public static void main(String[] args) {
        String s1 = "jyotiiiii";
        String s2 = new String("jyotiiiii");
        boolean flag = true;

        if (s1.length() == s2.length()) {
            char ch1[] = s1.toCharArray();
            char ch2[] = s2.toCharArray();

            for (int i = 0; i < ch1.length; i++) {
                if (ch1[i] != ch2[i]) {
                    flag = false;
                    break;
                }
            }
        } else {
        	flag=false;
        }

        if (flag==true)
            System.out.println("Strings are equal");
        else
            System.out.println("Strings are not equal");
    }
}