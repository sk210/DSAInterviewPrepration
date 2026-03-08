package Array.PrefixSumAndHashing;

public class MaximumSubarray {

	public static int maxSubArray(int[] nums) {
		int maxValue = Integer.MIN_VALUE;
		int currentSum = 0;

		for (int num : nums) {
			currentSum += num;

			if (currentSum > maxValue) {
				maxValue = currentSum;
			}

			if (currentSum < 0) {
				currentSum = 0;
			}
		}

		return maxValue;
	}

	public static void main(String[] args) {
		System.out.println(maxSubArray(new int[] { -2, 1, -3, 4, -1, 2, 1, -5, 4 }));

	}

}
