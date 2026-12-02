package strings;

public class Test {
	public static void main(String[] args) {
		String s1 = "hello";
		String s2 = new String("hello");

		System.out.println("-------hashCode() method-------");
		System.out.println(s1.hashCode());
		System.out.println(s2.hashCode());
		System.out.println(s1.hashCode() == s2.hashCode());

		System.out.println("hello".hashCode());

		System.out.println("---------- toString() method--------");
		System.out.println(s1);
		System.out.println(s2);

		System.out.println("------equals() method----------");
		System.out.println(s1.equals(s2));
	}
}
