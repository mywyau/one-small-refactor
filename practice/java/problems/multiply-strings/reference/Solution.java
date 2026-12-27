class Solution {
    public String multiply(String num1, String num2) {
        int[] digits = new int[num1.length() + num2.length()];
        int zero = (int) '0';
        for (int i = num1.length() - 1; i > -1; i--) {
            for (int j = num2.length() - 1; j > -1; j--) {
                int product = ((int) num1.charAt(i) - zero) * ((int) num2.charAt(j) - zero);
                int index = i + j + 1;
                int total = digits[index] + product;
                digits[index] = total % 10;
                digits[index - 1] += total / 10;
            }
        }
        int start = 0;
        while (start + 1 < digits.length && digits[start] == 0) {
            start += 1;
        }
        char[] output = new char[digits.length - start];
        for (int i = start; i < digits.length; i++) {
            output[i - start] = (char) (digits[i] + zero);
        }
        return new String(output, 0, output.length - 0);
    }
}
