class Solution {
    public String intToRoman(int num) {
        int[] values = new int[]{1000, 900, 500, 400, 100, 90, 50, 40, 10, 9, 5, 4, 1};
        String[] symbols = new String[]{"M", "CM", "D", "CD", "C", "XC", "L", "XL", "X", "IX", "V", "IV", "I"};
        int remaining = num;
        String result = "";
        for (int index = 0; index < values.length; index++) {
            while (remaining >= values[index]) {
                result = result + symbols[index];
                remaining -= values[index];
            }
        }
        return result;
    }
}
