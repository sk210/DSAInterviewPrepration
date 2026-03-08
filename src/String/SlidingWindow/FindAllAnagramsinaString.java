package String.SlidingWindow;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class FindAllAnagramsinaString {

	public static List<Integer> findAnagrams(String s, String p) {
		List<Integer> list = new ArrayList<Integer>();

		if (p.length() > s.length()) {
			return list;
		}

		Map<Character, Integer> map = new HashMap<Character, Integer>();

		for (char ch : p.toCharArray()) {
			map.put(ch, map.getOrDefault(ch, 0) + 1);
		}

		int i = 0;
		int j = 0;
		int targetCharRemaining = p.length();

		while (j < s.length()) {
			char ch = s.charAt(j);

			if (map.containsKey(ch)) {
				if (map.get(ch) > 0) {
					targetCharRemaining--;
				}
				map.put(ch, map.get(ch) - 1);
			}

			while (j - i + 1 > p.length()) {
				char leftChar = s.charAt(i);

				if (map.containsKey(leftChar)) {
					if (map.get(leftChar) >= 0) {
						targetCharRemaining++;
					}

					map.put(leftChar, map.get(leftChar) + 1);
				}

				i++;
			}

			if (targetCharRemaining == 0) {
				list.add(i);
			}

			j++;
		}

		return list;
	}

	public static void main(String[] args) {
		System.out.println(findAnagrams("cbaebabacd", "abc"));

	}

}
