package String;

public class RotateString {

	public static boolean rotateString(String s, String goal) {
		if (s.length() != goal.length()) {
			return false;

		}

		char[] charArray = s.toCharArray();

		for (int i = 0; i < charArray.length; i++) {
			charArray = rotateArray(charArray);

			if (new String(charArray).equals(goal)) {
				return true;
			}
		}

		return false;
	}

	public static char[] rotateArray(char[] arr) {
		char firstCharacter = arr[0];
		System.arraycopy(arr, 1, arr, 0, arr.length - 1);
		arr[arr.length - 1] = firstCharacter;
		return arr;
	}

	public static void main(String[] args) {
		System.out.println(rotateString("abcde", "cdeab"));

	}

}
