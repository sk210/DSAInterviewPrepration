package String;

public class RotateString2 {

	// Here we will do s + s and check goal is substring of s + s or not
	// Because in rotation string rotate string will be substring of main string
	public static boolean rotateString(String s, String goal) {
		if (s.length() != goal.length()) {
			return false;
		}

		return (s + s).contains(goal);
	}

	public static void main(String[] args) {
		System.out.println(rotateString("abcde", "cdeab"));
	}

}
