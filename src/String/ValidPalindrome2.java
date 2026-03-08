package String;

public class ValidPalindrome2 {

	public static boolean isPalindrome(String s) {
		StringBuilder sb = new StringBuilder();

		for (Character ch : s.toCharArray()) {
			ch = Character.toLowerCase(ch);

			if ((ch >= 'a' && ch <= 'z') || (ch >= '0' && ch <= '9')) {
				sb.append(ch);
			}
		}

		int start = 0;
		int end = sb.length() - 1;

		while (start < end) {
			if (sb.charAt(start++) != sb.charAt(end--)) {
				return false;
			}
		}

		return true;
	}

	public static void main(String[] args) {
		System.out.println(isPalindrome("A man, a plan, a canal: Panama"));

	}

}
