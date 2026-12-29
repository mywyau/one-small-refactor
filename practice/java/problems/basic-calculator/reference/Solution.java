class Solution {
    public int calculate(String s) {
        int[] totals = new int[s.length()];
        int[] signs = new int[s.length()];
        int depth = 0;
        int total = 0;
        int sign = 1;
        int index = 0;
        while (index < s.length()) {
            char token = s.charAt(index);
            if (Character.isDigit(token)) {
                int number = 0;
                while (index < s.length() && Character.isDigit(s.charAt(index))) {
                    number = number * 10 + (int) s.charAt(index) - (int) '0';
                    index += 1;
                }
                total += sign * number;
            } else {
                if (token == '+') {
                    sign = 1;
                } else if (token == '-') {
                    sign = -1;
                } else if (token == '(') {
                    totals[depth] = total;
                    signs[depth] = sign;
                    depth += 1;
                    total = 0;
                    sign = 1;
                } else if (token == ')') {
                    depth -= 1;
                    total = totals[depth] + signs[depth] * total;
                }
                index += 1;
            }
        }
        return total;
    }
}
