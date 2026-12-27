class Solution {
    public int countDistinctNeighbours(int limit) {
        String digits = Integer.toString(limit);
        int[][] memo = new int[digits.length()][11];
        for (int index = 0; index < digits.length(); index++) {
            for (int previous = 0; previous < 11; previous++) {
                memo[index][previous] = -1;
            }
        }
        return countWays(digits, 0, 10, true, memo);
    }

    private int countWays(String digits, int index, int previous, boolean tight, int[][] memo) {
        if (index == digits.length()) {
            if (previous == 10) {
                return 0;
            }
            return 1;
        }
        if (!tight && memo[index][previous] != -1) {
            return memo[index][previous];
        }
        int limitDigit = (int) digits.charAt(index) - (int) '0';
        int top = 9;
        if (tight) {
            top = limitDigit;
        }
        int result = 0;
        for (int digit = 0; digit < top + 1; digit++) {
            if (digit != previous) {
                int nextPrevious = digit;
                if (previous == 10 && digit == 0) {
                    nextPrevious = 10;
                }
                result += countWays(digits, index + 1, nextPrevious, tight && digit == limitDigit, memo);
            }
        }
        if (!tight) {
            memo[index][previous] = result;
        }
        return result;
    }
}
