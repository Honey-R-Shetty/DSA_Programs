package dsa_problems;

public class PostfixEvaluator {
	public static int evaluatePostfix(String expression) {
		Stack<Integer> stack = new Stack<>();
		String[] tokens = expression.split(" ");

		for (String token : tokens) {
			if (token.equals("+") || token.equals("-") || token.equals("*") || token.equals("/")) {
				int b = stack.pop();
				int a = stack.pop();
				switch (token) {
				case "+":
					stack.push(a + b);
					break;
				case "-":
					stack.push(a - b);
					break;
				case "*":
					stack.push(a * b);
					break;
				case "/":
					stack.push(a / b);
					break;
				}
			} else {
				stack.push(Integer.parseInt(token));
			}
		}
		return stack.pop();
	}

	public static void main(String[] args) {
		String expr = "2 3 1 * + 9 -";
		int result = evaluatePostfix(expr);
		System.out.println(result);
	}
}
