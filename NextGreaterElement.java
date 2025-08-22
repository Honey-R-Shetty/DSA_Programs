package dsa_problems;

public class NextGreaterElement {

	public static Integer[] nextGreater(Integer[] arr) {
		int n = arr.length;
		Integer[] result = new Integer[n];
		Stack<Integer> stack = new Stack<>(); 

		for (int i = n - 1; i >= 0; i--) {
			while (!stack.isEmpty() && stack.peek() <= arr[i]) {
				stack.pop();
			}

			result[i] = stack.isEmpty() ? -1 : stack.peek();
			stack.push(arr[i]);
		}

		return result;
	}

	public static void main(String[] args) {
		Integer[] arr = { 4, 5, 2, 25 };
		Integer[] res = nextGreater(arr);

		System.out.print("Next Greater Elements: ");
		for (Integer val : res) {
			System.out.print(val + " ");
		}
	}
}
