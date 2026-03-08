package Array.SlidingWindow;

public class LongestRepeatingCharacterReplacement2 {

	public static int characterReplacement(String s, int k) {
		int i = 0, j = 0, ans = 0, maxFreq = 0;
		int[] arr = new int[26];
		char[] charArray = s.toCharArray();

		while (j < charArray.length) {
			int index = charArray[j] - 'A';
			arr[index]++;
			maxFreq = Math.max(maxFreq, arr[index]);

			while (j - i + 1 - maxFreq > k) {
				arr[charArray[i] - 'A']--;
				i++;
			}

			ans = Math.max(ans, j - i + 1);
			j++;
		}

		return ans;
	}

	public static void main(String[] args) {
		System.out.println(characterReplacement("ABAB", 2));
	}

}
