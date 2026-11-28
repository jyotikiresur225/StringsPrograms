package strings;

import java.util.Scanner;

public class CountOfVowelsConsonantsSpecialCharacter {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the string");
		String str = sc.nextLine();

		int vc = 0;
		int cc = 0;
		int spc = 0;
		int digit = 0;
		for (int i = 0; i < str.length(); i++) {
			char ch = str.charAt(i);
			if (ch >= 'A' && ch <= 'z' || ch >= 'a' && ch <= 'z') {
				if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u' || ch == 'A' || ch == 'E' || ch == 'I'
						|| ch == 'O' || ch == 'U')
					vc++;
				else
					cc++;
			} else if (ch >= '0' && ch <= '9')
				digit++;
			else
				spc++;

		}

		System.out.println("count of vowels=" + vc);
		System.out.println("count of consonats:" + cc);
		System.out.println("count of digit:" + digit);
		System.out.println("count of special character:" + spc);
		sc.close();
	}
}
