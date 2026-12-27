class Solution {
    public int evalRPN(String[] tokens) {
        int[] stack = new int[tokens.length];
        int size = 0;
        for (String token : tokens) {
            if (token.equals("+") || token.equals("-") || token.equals("*") || token.equals("/")) {
                int right = stack[size - 1];
                int left = stack[size - 2];
                size -= 1;
                if (token.equals("+")) {
                    stack[size - 1] = left + right;
                } else if (token.equals("-")) {
                    stack[size - 1] = left - right;
                } else if (token.equals("*")) {
                    stack[size - 1] = left * right;
                } else {
                    stack[size - 1] = left / right;
                }
            } else {
                int number = Integer.parseInt(token);
                stack[size] = number;
                size += 1;
            }
        }
        return stack[0];
    }
}
