package ex6;

public enum Move {
	X, O, EMPTY;

	public static Move fromChar(char c) {
        return switch (c) {
            case 'X' -> X;
            case 'O' -> O;
			case '-' -> EMPTY;
            default -> throw new IllegalArgumentException();
        };
	}

	public char toChar() {
		return switch (this) {
			case X -> 'X';
			case O -> 'O';
			case EMPTY -> '-';
		};
	}
}
