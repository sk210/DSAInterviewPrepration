package Array.SlidingWindow;

public class MaxConsecutiveOnes_III {

	public static int longestOnes(int[] nums, int k) {
		int i = 0;
		int j = 0;
		int zeros = 0;
		int max = 0;

		while (j < nums.length) {
			if (nums[j] == 1) {
				max = Math.max(max, j - i + 1);
				j++;
				continue;
			} else {
				zeros++;
				
				while(zeros > k) {
					if(nums[i] == 0) {
						zeros--;
					}
					
					i++;
					
				}
				
				max = Math.max(max, j - i + 1);
				j++;
			}
		}

		return max;
	}

	public static void main(String[] args) {
		System.out.println(longestOnes(new int[] { 1, 1, 1, 0, 0, 0, 1, 1, 1, 1, 0 }, 2));
	}

}
