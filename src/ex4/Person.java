package ex4;

// Code smell: inappropriate intimacy
// Refactored: created methods for returning formatted strings
public class Person {
	private String last;

	private String first;

	private String middle;

	public Person(String last, String first, String middle) {
		this.last = last;
		this.first = first;
		this.middle = middle;
	}

	public String getFML() {
		var out = new StringBuilder();
		out.append(first);
		out.append(" ");
		if (middle != null) {
			out.append(middle);
			out.append(" ");
		}
		out.append(last);
		return out.toString();
	}

	public String getLFM() {
		var out = new StringBuilder();
		out.append(last);
		out.append(", ");
		out.append(first);
		if (middle != null) {
			out.append(" ");
			out.append(middle);
		}
		return out.toString();
	}
}