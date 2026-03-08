package Array.TwoPointers;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class ThreeSum2 {

	public static List<List<Integer>> threeSum(int[] nums) {
		Set<List<Integer>> result = new HashSet<List<Integer>>();
		Arrays.sort(nums);

		for (int i = 0; i < nums.length; i++) {
			int start = i + 1;
			int end = nums.length - 1;

			while (start < end) {
				int sum = nums[i] + nums[start] + nums[end];

				if (sum == 0) {
					result.add(Arrays.asList(nums[i], nums[start], nums[end]));
					start++;
					end--;
				} else if (sum < 0) {
					start++;
				} else {
					end--;
				}
			}
		}

		return new ArrayList<List<Integer>>(result);
	}

	public static void main(String[] args) {
		System.out.println(threeSum(new int[] { -1, 0, 1, 2, -1, -4 }));

	}

}
