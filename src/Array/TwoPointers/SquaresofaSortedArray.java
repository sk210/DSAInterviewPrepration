package Array.TwoPointers;

import java.util.Arrays;

public class SquaresofaSortedArray {

	public static int[] sortedSquares(int[] nums) {
		int start = 0;
		int end = nums.length - 1;
		int index = nums.length - 1;
		int[] result = new int[nums.length];

		while (start <= end) {
			if (Math.abs(nums[start]) > Math.abs(nums[end])) {
				result[index--] = nums[start] * nums[start++];
			} else {
				result[index--] = nums[end] * nums[end--];
			}
		}

		return result;
	}

	public static void main(String[] args) {
		System.out.println(Arrays.toString(sortedSquares(new int[] { -4, -1, 0, 3, 10 })));

	}

}
