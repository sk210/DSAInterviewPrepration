package Array.SlidingWindow;

public class LongestSubstringWithoutRepeatingCharacters {

	public static int lengthOfLongestSubstring(String s) {
		int i = 0;
		int j = 0;
		int[] arr = new int[128];
		int result = 0;

		while (j < s.length()) {
			char ch = s.charAt(j);

			if (arr[ch] == 0) {
				result = Math.max(result, j - i + 1);
				arr[ch]++;
				j++;
				continue;
			} else {
				arr[s.charAt(i)]--;
				i++;
			}
		}

		return result;
	}

	public static void main(String[] args) {
		System.out.println(lengthOfLongestSubstring("abcabcabc"));

	}

}
