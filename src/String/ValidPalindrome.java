package String;

public class ValidPalindrome {

	public static boolean isPalindrome(String s) {
		s = s.replaceAll("[^A-Za-z0-9]", "");
		s = s.toLowerCase();
		int start = 0;
		int end = s.length() - 1;

		while (start < end) {
			if (s.charAt(start++) != s.charAt(end--)) {
				return false;
			}
		}

		return true;
	}

	public static void main(String[] args) {
		System.out.println(isPalindrome("A man, a plan, a canal: Panama"));
	}
}
