package dsa_problems;

public class StackMain {
    public static void main(String[] args) {
        Stack<Integer> stack = new Stack<>();
        stack.push(5);
        stack.push(2);
        stack.push(8);
        stack.push(1);
        
        stack.printStack();
        System.out.println("Current Min: " + stack.getMin());
        System.out.println(stack.pop());
        System.out.println("After pop, Min: " + stack.getMin()); 
        System.out.println(stack.pop());
        System.out.println("Top: " + stack.peek()); 
        System.out.println("Min: " + stack.getMin()); 
    }
}

