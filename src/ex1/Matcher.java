package ex1;

public class Matcher {
	public Matcher() {
	}

	public boolean match(int[] expected, int[] actual, int clipLimit, int delta) {
		// Check for length differences
		// Refactored: check length first
		if (actual.length != expected.length)
			return false;

		// Clip "too-large" values
		// Check that each entry within expected +/- delta
		// Refactored: combine two for-loops
		for (int i = 0; i < actual.length; i++) {
			if (actual[i] > clipLimit)
				actual[i] = clipLimit;
			if (Math.abs(expected[i] - actual[i]) > delta)
				return false;
		}

		return true;
	}
}