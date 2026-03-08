package Array.PrefixSumAndHashing;

import java.util.HashMap;
import java.util.Map;

public class SubarraySumEqualsK {

	public static int subarraySum(int[] nums, int k) {

		Map<Integer, Integer> map = new HashMap<Integer, Integer>();
		map.put(0, 1);

		int count = 0;
		int sum = 0;

		for (int num : nums) {
			sum += num;

			if (map.containsKey(sum - k)) {
				count += map.get(sum - k);
			}

			map.put(sum, map.getOrDefault(sum, 0) + 1);
		}
		return count;
	}

	public static void main(String[] args) {
		System.out.println(subarraySum(new int[] { 1, 1, 1 }, 2));

	}

}
