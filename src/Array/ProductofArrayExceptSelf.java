package Array;

import java.util.Arrays;

public class ProductofArrayExceptSelf {

	public static int[] productExceptSelf(int[] nums) {
		int zeroCount = 0;
		int multipication = 1;

		for (int i : nums) {
			if (i == 0) {
				zeroCount++;
			} else {
				multipication *= i;
			}
		}

		for (int i = 0; i < nums.length; i++) {
			if (zeroCount > 0) {
				if (zeroCount == 1) {
					if (nums[i] == 0) {
						nums[i] = multipication;
					} else {
						nums[i] = 0;
					}
				} else {
					nums[i] = 0;
				}
			} else {
				nums[i] = multipication / nums[i];
			}
		}

		return nums;
	}

	public static void main(String[] args) {
		System.out.println(Arrays.toString(productExceptSelf(new int[] { 1, 2, 3, 4 })));

	}

}
