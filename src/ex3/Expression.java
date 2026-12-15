package ex3;

// Code smell: primitive obsession
// Refactored: created an enum for operations
enum Op {
	Const, Add, Sub, Mul, Div;

	public static Op fromChar(char op) {
		return switch (op) {
			case 'c' -> Const;
			case '+' -> Add;
			case '-' -> Sub;
			case '*' -> Mul;
			case '/' -> Div;
			default -> throw new IllegalArgumentException();
		};
	}
}

public class Expression {
	private Op op;

	private Expression left;

	private Expression right;

	private int constant;

	public Expression(int constant) {
		this.op = Op.Const;
		this.constant = constant;
	}

	public Expression(char op, Expression left, Expression right) {
		this.op = Op.fromChar(op);
		this.left = left;
		this.right = right;
	}

	// Refactored: use switch expression
	public int evaluate() {
        return switch (op) {
            case Const -> constant;
            case Add -> left.evaluate() + right.evaluate();
            case Sub -> left.evaluate() - right.evaluate();
            case Mul -> left.evaluate() * right.evaluate();
            case Div -> left.evaluate() / right.evaluate();
        };
	}
}
