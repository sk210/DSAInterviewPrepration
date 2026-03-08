package Array;

import java.util.HashMap;
import java.util.Map;

public class MajorityElement {

	public static int majorityElement(int[] nums) {
		int max = nums.length / 2;

		Map<Integer, Integer> map = new HashMap<Integer, Integer>();

		for (int num : nums) {
			map.put(num, map.getOrDefault(num, 0) + 1);

			if (map.get(num) > max) {
				return num;
			}
		}

		return 0;
	}

	public static void main(String[] args) {
		System.out.println(majorityElement(new int[] { 3, 2, 3 }));
	}

}
