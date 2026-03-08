package Array.PrefixSumAndHashing;

import java.util.HashMap;
import java.util.Map;

public class FindPivotIndex {

	public static int pivotIndex(int[] nums) {
		Map<Integer, Integer> map = new HashMap<Integer, Integer>();
		int sum = 0;

		for (int i = 0; i < nums.length; i++) {
			sum += nums[i];
			map.put(i, sum);
		}

		for (int i = 0; i < nums.length; i++) {
			if (map.get(i) - nums[i] == sum - map.get(i)) {
				return i;
			}
		}

		return -1;
	}

	public static void main(String[] args) {
		System.out.println(pivotIndex(new int[] { 1, 7, 3, 6, 5, 6 }));
	}

}
