package String.TwoPointers;

public class ReverseOnlyLetters {

	public static String reverseOnlyLetters(String s) {
		char[] arr = s.toCharArray();
		int start = 0;
		int end = s.length() - 1;

		while (start < end) {
			while (start < end && !((arr[start] >= 'a' && arr[start] <= 'z') || (arr[start] >= 'A' && arr[start] <= 'Z'))) {
				start++;
			}

			while (start < end && !((arr[end] >= 'a' && arr[end] <= 'z') || (arr[end] >= 'A' && arr[end] <= 'Z'))) {
				end--;
			}

			char temp = arr[start];
			arr[start] = arr[end];
			arr[end] = temp;

			start++;
			end--;
		}

		return new String(arr);
	}

	public static void main(String[] args) {
		System.out.println(reverseOnlyLetters("ab-cd"));

	}

}
