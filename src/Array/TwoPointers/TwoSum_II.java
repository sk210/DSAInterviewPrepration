package Array.TwoPointers;

import java.util.Arrays;

public class TwoSum_II {

	public static int[] twoSum(int[] numbers, int target) {
		int start = 0;
		int end = numbers.length - 1;
		int[] result = new int[2];

		while (start < end) {
			int total = numbers[start] + numbers[end];
			if (total == target) {
				result[0] = ++start;
				result[1] = ++end;
				break;
			} else if (total < target) {
				start++;
			} else {
				end--;
			}
		}

		return result;
	}

	public static void main(String[] args) {
		System.out.println(Arrays.toString(twoSum(new int[] { 2, 7, 11, 15 }, 9)));

	}

}
