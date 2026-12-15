package ex6;

public class TicTacToe {
	public Move[][] board;

	private static Move[][] boardFromString(String s) {
		Move[][] board = new Move[3][3];
		for (int i = 0; i < 9; ++i) {
			board[i / 3][i % 3] = Move.fromChar(s.charAt(i));
		}
		return board;
	}

	private static Move[][] copyBoard(Move[][] board) {
		Move[][] copy = new Move[3][3];
		for (int row = 0; row < 3; row++) {
            System.arraycopy(board[row], 0, copy[row], 0, 3);
		}
		return copy;
	}

	public TicTacToe(String s) {
		board = boardFromString(s);
	}

	public TicTacToe(Move[][] board, int position, Move player) {
		this.board = copyBoard(board);
		this.board[position / 3][position % 3] = player;
	}

	private Move moveAt(int index) {
		return board[index / 3][index % 3];
	}

	private boolean isEmpty(int index) {
		return moveAt(index) == Move.EMPTY;
	}

	public int suggestMove(Move player) {
		for (int i = 0; i < 9; i++) {
			if (isEmpty(i)) {
				TicTacToe game = makeMove(i, player);
				if (game.winner() == player.toChar())
					return i;
			}
		}

		for (int i = 0; i < 9; i++) {
			if (isEmpty(i))
				return i;
		}

		return -1;
	}

	public int suggestMove(char c) {
		return suggestMove(Move.fromChar(c));
	}

	public TicTacToe makeMove(int i, Move player) {
		return new TicTacToe(board, i, player);
	}

	private boolean checkHorizontal(int i) {
		return !isEmpty(i)
				&& moveAt(i + 1) == moveAt(i)
				&& moveAt(i + 2) == moveAt(i);
	}

	private boolean checkVertical(int i) {
		return !isEmpty(i)
				&& moveAt(i + 3) == moveAt(i)
				&& moveAt(i + 6) == moveAt(i);
	}

	private boolean checkLeftDiagonal() {
		return !isEmpty(0) && moveAt(4) == moveAt(0)
				&& moveAt(8) == moveAt(0);
	}

	private boolean checkRightDiagonal() {
		return !isEmpty(2) && moveAt(4) == moveAt(2)
				&& moveAt(6) == moveAt(2);
	}

	// Code smell: long method
	// Refactored: factored out horizontal/vertical/diagonal checks into methods
	public Move winnerMove() {
		// check for horizontal winner
		for (int i = 0; i < 9; i += 3) {
			if (checkHorizontal(i))
				return moveAt(i);
		}

		// check for vertical winner
		for (int i = 0; i < 3; ++i) {
			if (checkVertical(i))
				return moveAt(i);
		}

		// check for diagonal winner
		if (checkLeftDiagonal())
			return moveAt(0);
		if (checkRightDiagonal())
			return moveAt(2);

		// no winner yet
		return Move.EMPTY;
	}

	public char winner() {
		return winnerMove().toChar();
	}
}