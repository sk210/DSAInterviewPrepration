package Array.Rotation;

import java.util.Arrays;

public class NextPermutation {

	public static void nextPermutation(int[] nums) {
		int i = nums.length - 1;

		while (i > 0 && nums[i - 1] >= nums[i]) {
			i--;
		}

		if (i == 0) {
			reverse(nums, i, nums.length - 1);
			return;
		}

		int j = nums.length - 1;

		while (j >= i && nums[j] <= nums[i - 1]) {
			j--;
		}

		swap(nums, i - 1, j);
		reverse(nums, i, nums.length - 1);

		System.out.println(Arrays.toString(nums));
	}

	public static void swap(int[] nums, int i, int j) {
		int temp = nums[i];
		nums[i] = nums[j];
		nums[j] = temp;
	}

	public static void reverse(int[] nums, int start, int end) {
		while (start < end) {
			int temp = nums[start];
			nums[start] = nums[end];
			nums[end] = temp;
			start++;
			end--;
		}
	}

	public static void main(String[] args) {
		nextPermutation(new int[] { 1, 2, 3 });

	}

}
