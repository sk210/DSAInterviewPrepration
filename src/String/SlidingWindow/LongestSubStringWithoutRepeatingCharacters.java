package String.SlidingWindow;

import java.util.HashSet;
import java.util.Set;

public class LongestSubStringWithoutRepeatingCharacters {

	public static int lengthOfLongestSubstring(String s) {
		Set<Character> set = new HashSet<Character>();

		int left = 0;
		int right = 0;
		int max = 0;

		while (right < s.length()) {
			char ch = s.charAt(right);
			if (!set.contains(ch)) {
				max = Math.max(right - left + 1, max);
				set.add(s.charAt(right));
				right++;
			} else {
				set.remove(s.charAt(left++));
			}
		}

		return max;
	}

	public static void main(String[] args) {
		System.out.println(lengthOfLongestSubstring("abcabcbb"));
	}

}
