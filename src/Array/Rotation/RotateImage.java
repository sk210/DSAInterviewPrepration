package Array.Rotation;

import java.util.Arrays;

public class RotateImage {

	public static void rotate(int[][] matrix) {
		int matrixLength = matrix.length;

		for (int i = 0; i < matrixLength; i++) {
			for (int j = i; j < matrixLength; j++) {
				int temp = matrix[i][j];
				matrix[i][j] = matrix[j][i];
				matrix[j][i] = temp;
			}
		}

		for (int i = 0; i < matrixLength; i++) {
			int left = 0;
			int right = matrixLength - 1;

			while (left < right) {
				int temp = matrix[i][left];
				matrix[i][left] = matrix[i][right];
				matrix[i][right] = temp;
				left++;
				right--;
			}
		}
		
		System.out.println(Arrays.deepToString(matrix));
	}

	public static void main(String[] args) {
		int[][] arr = { { 5, 1, 9, 11 }, { 2, 4, 8, 10 }, { 13, 3, 6, 7 }, { 15, 14, 12, 16 } };
		rotate(arr);

	}

}
