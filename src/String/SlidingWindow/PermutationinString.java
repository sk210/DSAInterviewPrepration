package String.SlidingWindow;

import java.util.HashMap;
import java.util.Map;

public class PermutationinString {

	public static boolean checkInclusion(String s1, String s2) {
		if (s1.length() <= 0 || s2.length() <= 0) {
			return false;
		}

		Map<Character, Integer> map = new HashMap<Character, Integer>();

		for (char ch : s1.toCharArray()) {
			map.put(ch, map.getOrDefault(ch, 0) + 1);
		}

		int i = 0;
		int j = 0;
		int targetCharRemaining = s1.length();

		while (j < s2.length()) {
			char ch = s2.charAt(j);

			if (map.containsKey(ch)) {
				if (map.get(ch) > 0) {
					targetCharRemaining--;
				}

				map.put(ch, map.get(ch) - 1);
			}

			while (j - i + 1 > s1.length()) {
				char leftChar = s2.charAt(i);

				if (map.containsKey(leftChar)) {
					if (map.get(leftChar) >= 0) {
						targetCharRemaining++;
					}

					map.put(leftChar, map.get(leftChar) + 1);
				}
				i++;
			}

			if (targetCharRemaining == 0) {
				return true;
			}

			j++;
		}

		return false;
	}

	public static void main(String[] args) {
		System.out.println(checkInclusion("adc", "dcda"));

	}

}
