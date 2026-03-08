package Array.TwoPointers;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ThreeSum {

	public static List<List<Integer>> threeSum(int[] nums) {
		List<List<Integer>> result = new ArrayList<List<Integer>>();
		Arrays.sort(nums);

		for (int i = 0; i < nums.length; i++) {
			if (i > 0 && nums[i] == nums[i - 1]) {
				continue;
			}

			int start = i + 1;
			int end = nums.length - 1;

			while (start < end) {
				int total = nums[i] + nums[start] + nums[end];

				if (total == 0) {
					result.add(Arrays.asList(nums[i], nums[start], nums[end]));
					start++;
					end--;

					while (nums[start] == nums[start - 1] && start < end) {
						start++;
					}
					while(nums[end] == nums[end + 1] && start < end) {
						end--;
					}
				} else if (total < 0) {
					start++;
				} else {
					end--;
				}
			}
		}

		return result;

	}

	public static void main(String[] args) {
		System.out.println(threeSum(new int[] { -1, 0, 1, 2, -1, -4 }));

	}

}
