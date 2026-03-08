package Array;

import java.util.Arrays;

public class MergeShort {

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

	public static void divied(int[] arr, int si, int ei) {
		if (si >= ei) {
			return;
		}

		int mid = si + (ei - si) / 2;

		divied(arr, si, mid);
		divied(arr, mid + 1, ei);
		conqure(arr, si, mid, ei);
	}

	public static void main(String[] args) {
		int[] arr = { 4, 3, 7, 2, 9, 5, 6, 4 };
		divied(arr, 0, arr.length - 1);
		System.out.println(Arrays.toString(arr));

	}

}
