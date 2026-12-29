class Solution {
    public String addBinary(String a, String b) {
        char[] result = new char[Math.max(a.length(), b.length()) + 1];
        int write = result.length;
        int i = a.length() - 1;
        int j = b.length() - 1;
        int carry = 0;
        while (i >= 0 || j >= 0 || carry > 0) {
            int total = carry;
            if (i >= 0) {
                total += (int) a.charAt(i) - (int) '0';
                i -= 1;
            }
            if (j >= 0) {
                total += (int) b.charAt(j) - (int) '0';
                j -= 1;
            }
            write -= 1;
            result[write] = (char) ((int) '0' + total % 2);
            carry = total / 2;
        }
        return new String(result, write, result.length - write);
    }
}
