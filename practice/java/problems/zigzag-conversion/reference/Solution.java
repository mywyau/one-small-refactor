class Solution {
    public String convert(String s, int numRows) {
        if (numRows == 1 || numRows >= s.length()) {
            return s;
        }
        char[] output = new char[s.length()];
        int written = 0;
        int period = 2 * (numRows - 1);
        for (int row = 0; row < numRows; row++) {
            int index = row;
            while (index < s.length()) {
                output[written] = s.charAt(index);
                written += 1;
                int diagonal = index + period - 2 * row;
                if (row > 0 && row < numRows - 1 && diagonal < s.length()) {
                    output[written] = s.charAt(diagonal);
                    written += 1;
                }
                index += period;
            }
        }
        return new String(output, 0, output.length - 0);
    }
}
