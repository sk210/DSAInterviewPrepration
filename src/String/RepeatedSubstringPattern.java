package String;

public class RepeatedSubstringPattern {

	public static int[] buildLPS(String pattern) {
		int[] lps = new int[pattern.length()];

		int i = 1;
		int len = 0;

		while (i < pattern.length()) {
			if (pattern.charAt(i) == pattern.charAt(len)) {
				len++;
				lps[i] = len;
				i++;
			} else {
				if (len != 0) {
					len = lps[len - 1];
				} else {
					lps[i] = 0;
					i++;
				}
			}
		}

		return lps;
	}

	public static boolean repeatedSubstringPattern(String s) {
		int length = s.length();
		int[] lps = buildLPS(s);

		int longestPrefixSuffix = lps[length - 1];

		if (longestPrefixSuffix == 0) {
			return false;
		}

		int subStringLength = length - longestPrefixSuffix;

		return length % subStringLength == 0;
	}

	public static void main(String[] args) {
		System.out.println(repeatedSubstringPattern("abcabcabc"));

	}

}
