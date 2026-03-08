package Array;

public class FindtheDuplicateNumber {

	public static int findDuplicate(int[] nums) {
		int[] arr = new int[nums.length];

		for (int i = 0; i < nums.length; i++) {
			int index = nums[i] - 1;
			if (arr[index] > 0) {
				return index + 1;
			} else {
				arr[index] = nums[i];
			}
		}

		return 0;
	}

	public static void main(String[] args) {
		System.out.println(findDuplicate(new int[] { 1, 3, 4, 2, 2 }));

	}

}
