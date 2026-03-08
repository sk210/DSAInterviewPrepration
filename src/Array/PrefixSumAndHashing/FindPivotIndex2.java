package Array.PrefixSumAndHashing;

public class FindPivotIndex2 {

	public static int pivotIndex(int[] nums) {
		int sum = 0;
		int leftSum = 0;

		for (int num : nums) {
			sum += num;
		}

		for (int i = 0; i < nums.length; i++) {
			int rightSum = sum - leftSum - nums[i];

			if (rightSum == leftSum) {
				return i;
			}

			leftSum += nums[i];
		}

		return -1;
	}

	public static void main(String[] args) {
		System.out.println(pivotIndex(new int[] { 1, 7, 3, 6, 5, 6 }));

	}

}
