package Array.PrefixSumAndHashing;

import java.util.HashMap;
import java.util.Map;

public class ContiguousArray {

	public static int findMaxLength(int[] nums) {
		Map<Integer, Integer> map = new HashMap<Integer, Integer>();
		map.put(0, -1);

		int sum = 0;
		int maxLen = 0;

		for (int i = 0; i < nums.length; i++) {
			if (nums[i] == 0) {
				sum -= 1;
			} else {
				sum += 1;
			}

			if (map.containsKey(sum)) {
				maxLen = Math.max(maxLen, i - map.get(sum));
			} else {
				map.put(sum, i);
			}
		}

		return maxLen;
	}

	public static void main(String[] args) {
		System.out.println(findMaxLength(new int[] { 0, 1 }));

	}

}
