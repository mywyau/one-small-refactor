class Solution {
    public int romanToInt(String s) {
        int total = 0;
        int nextValue = 0;
        for (int index = s.length() - 1; index > -1; index--) {
            int value = romanValue(s.charAt(index));
            if (value < nextValue) {
                total -= value;
            } else {
                total += value;
            }
            nextValue = value;
        }
        return total;
    }

    private int romanValue(char symbol) {
        if (symbol == 'I') {
            return 1;
        }
        if (symbol == 'V') {
            return 5;
        }
        if (symbol == 'X') {
            return 10;
        }
        if (symbol == 'L') {
            return 50;
        }
        if (symbol == 'C') {
            return 100;
        }
        if (symbol == 'D') {
            return 500;
        }
        return 1000;
    }
}
