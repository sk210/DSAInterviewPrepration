package String.SlidingWindow;

import java.util.Arrays;

public class LongestSubStringWithoutRepeatingCharacters2 {

	public static int lengthOfLongestSubstring(String s) {
		if(s.isEmpty()) {
			return 0;
		}
		
		int[] arr = new int[128];
		Arrays.fill(arr, -1);
		
		int left = 0;
		int max = 0;
		
		for(int right = 0; right < s.length(); right++) {
			char ch = s.charAt(right);
			
			if(arr[ch] >= left) {
				left = arr[ch] + 1;
			}
			
			arr[ch] = right;
			max = Math.max(max, right - left + 1);
		}
		
		return max;
	}

	public static void main(String[] args) {
		System.out.println(lengthOfLongestSubstring("abcabcbb"));
	}

}
