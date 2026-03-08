package Array.SlidingWindow;

public class LongestRepeatingCharacterReplacement {

	public static int characterReplacement(String s, int k) {
		int ans = 0;
		char[] arr = s.toCharArray();
		int length = arr.length;

		for (char ch = 'A'; ch <= 'Z'; ch++) {
			int i = 0;
			int j = 0;
			int replace = 0;

			while (j < length) {
				if (arr[j] != ch) {
					replace++;
				}

				while (replace > k) {
					if (arr[i] != ch) {
						replace--;
					}

					i++;
				}

				ans = Math.max(ans, j - i + 1);
				j++;
			}
		}

		return ans;
	}

	public static void main(String[] args) {
		System.out.println(characterReplacement("ABAB", 2));

	}

}
