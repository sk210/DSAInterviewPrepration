package String;

public class LengthofLastWord {

	public static int lengthOfLastWord(String s) {
		if (s.length() == 0) {
			return 0;
		}

		int length = 0;

		for (int i = s.length() - 1; i >= 0; i--) {
			if (s.charAt(i) != ' ') {
				length++;
			} else if (length != 0) {
				break;
			}
		}

		return length;
	}

	public static void main(String[] args) {
		System.out.println(lengthOfLastWord("Hello World"));
	}

}
