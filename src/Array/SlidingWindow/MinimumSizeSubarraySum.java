package Array.SlidingWindow;

public class MinimumSizeSubarraySum {

	public static int minSubArrayLen(int target, int[] nums) {
		int i = 0;
		int j = 0;
		int result = Integer.MAX_VALUE;
		int sum = 0;

		while (j < nums.length) {
			sum += nums[j];

			if (sum < target) {
				j++;
				continue;
			} else {
				while (sum >= target) {
					result = Math.min(result, j - i + 1);
					sum -= nums[i];
					i++;
				}
				j++;
			}
		}

		return result == Integer.MAX_VALUE ? 0 : result;
	}

	public static void main(String[] args) {
		System.out.println(minSubArrayLen(7, new int[] { 2, 3, 1, 2, 4, 3 }));

	}

}
