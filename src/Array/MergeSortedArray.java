package Array;

import java.util.Arrays;

public class MergeSortedArray {

	public static void conqure(int[] arr, int si, int mid, int ei) {
		int[] merge = new int[ei - si + 1];
		int index1 = si;
		int index2 = mid + 1;
		int index = 0;

		while (index1 <= mid && index2 <= ei) {
			if (arr[index1] <= arr[index2]) {
				merge[index++] = arr[index1++];
			} else {
				merge[index++] = arr[index2++];
			}
		}

		while (index1 <= mid) {
			merge[index++] = arr[index1++];
		}

		while (index2 <= ei) {
			merge[index++] = arr[index2++];
		}

		for (int i = 0, j = si; i < merge.length; i++, j++) {
			arr[j] = merge[i];
		}
	}

	public static void merge(int[] nums1, int m, int[] nums2, int n) {
		int i = m;
		int j = 0;

		while (j < n) {
			nums1[i++] = nums2[j++];
		}

		int mid = m - 1;
		conqure(nums1, 0, mid, m + n - 1);

		System.out.println(Arrays.toString(nums1));
	}

	public static void main(String[] args) {
		merge(new int[] { 1, 2, 3, 0, 0, 0 }, 3, new int[] { 2, 5, 6 }, 3);

	}

}
