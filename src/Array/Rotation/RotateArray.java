package Array.Rotation;

public class RotateArray {

	public static void rotate(int[] nums, int k) {
		int length = nums.length;

		if (length <= 1) {
			return;
		}

		k = k % length;
		reverse(nums, 0, length - 1);
		reverse(nums, 0, k - 1);
		reverse(nums, k, length - 1);
	}

	public static void reverse(int[] nums, int left, int right) {
		while (left < right) {
			int temp = nums[left];
			nums[left++] = nums[right];
			nums[right--] = temp;
		}
	}

	public static void main(String[] args) {
		rotate(new int[] { 1, 2, 3, 4, 5, 6, 7 }, 2);
	}

}
