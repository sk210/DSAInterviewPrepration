package String;

public class ValidAnagram {

	public static boolean isAnagram(String s, String t) {

		if (s.length() != t.length()) {
			return false;
		}

		int[] arr = new int[26];

		for (char ch : s.toCharArray()) {
			arr[ch - 'a']++;
		}

		for (char ch : t.toCharArray()) {
			arr[ch - 'a']--;
		}

		for (int i = 0; i < arr.length; i++) {
			if (arr[i] != 0) {
				return false;
			}
		}

		return true;
	}

	public static void main(String[] args) {
		System.out.println(isAnagram("anagram", "nagaram"));

	}

}
