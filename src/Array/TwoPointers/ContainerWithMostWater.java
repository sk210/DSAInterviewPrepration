package Array.TwoPointers;

public class ContainerWithMostWater {

	public static int maxArea(int[] height) {
		int start = 0;
		int end = height.length - 1;
		int result = 0;

		while (start < end) {
			int value = (end - start) * Math.min(height[start], height[end]);

			if (value > result) {
				result = value;
			}

			if (height[start] < height[end]) {
				start++;
			} else {
				end--;
			}
		}

		return result;
	}

	public static void main(String[] args) {
		System.out.println(maxArea(new int[] {1,8,6,2,5,4,8,3,7}));

	}

}
