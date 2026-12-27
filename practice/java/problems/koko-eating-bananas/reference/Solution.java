class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int low = 1;
        int high = 1;
        for (int pile : piles) {
            high = Math.max(high, pile);
        }
        while (low < high) {
            int speed = low + (high - low) / 2;
            long hours = 0;
            for (int pile : piles) {
                hours += (long) ((pile - 1) / speed + 1);
            }
            if (hours > (long) h) {
                low = speed + 1;
            } else {
                high = speed;
            }
        }
        return low;
    }
}
