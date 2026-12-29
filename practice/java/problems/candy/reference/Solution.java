class Solution {
    public int candy(int[] ratings) {
        int[] minimums = new int[ratings.length];
        for (int index = 0; index < ratings.length; index++) {
            minimums[index] = 1;
            if (index > 0 && ratings[index] > ratings[index - 1]) {
                minimums[index] = minimums[index - 1] + 1;
            }
        }
        int total = 0;
        for (int index = ratings.length - 1; index > -1; index--) {
            if (index + 1 < ratings.length && ratings[index] > ratings[index + 1]) {
                minimums[index] = Math.max(minimums[index], 1 + minimums[index + 1]);
            }
            total += minimums[index];
        }
        return total;
    }
}
