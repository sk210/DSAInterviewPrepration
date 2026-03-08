package Array.SlidingWindow;

import java.util.HashMap;
import java.util.Map;

public class MinimumWindowSubstring {

	public static String minWindow(String s, String t) {
		if (s.length() < t.length()) {
			return "";
		}

		Map<Character, Integer> charCount = new HashMap<Character, Integer>();

		for (char ch : t.toCharArray()) {
			charCount.put(ch, charCount.getOrDefault(ch, 0) + 1);
		}

		int i = 0;
		int j = 0;
		int targetCharRemaining = t.length();
		int minLen = Integer.MAX_VALUE;
		int startIndex = 0;

		while (j < s.length()) {
			char ch = s.charAt(j);

			if (charCount.containsKey(ch)) {

				if (charCount.get(ch) > 0) {
					targetCharRemaining--;
				}
				charCount.put(ch, charCount.get(ch) - 1);
			}

			while (targetCharRemaining == 0) {
				if (j - i + 1 < minLen) {
					minLen = j - i + 1;
					startIndex = i;
				}

				char startChar = s.charAt(i);
				if (charCount.containsKey(startChar)) {
					charCount.put(startChar, charCount.getOrDefault(startChar, 0) + 1);
					if (charCount.get(startChar) > 0) {
						targetCharRemaining++;
					}
				}
				i++;
			}
			j++;
		}

		return minLen == Integer.MAX_VALUE ? "" : s.substring(startIndex, startIndex + minLen);
	}

	public static void main(String[] args) {
		System.out.println(minWindow("ADOBECODEBANC", "ABC"));

	}

}
