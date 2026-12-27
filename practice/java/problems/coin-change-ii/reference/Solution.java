class Solution {
    public int change(int amount, int[] coins) {
        int[] combinations = new int[amount + 1];
        combinations[0] = 1;
        for (int coin : coins) {
            for (int subtotal = coin; subtotal < amount + 1; subtotal++) {
                combinations[subtotal] += combinations[subtotal - coin];
            }
        }
        return combinations[amount];
    }
}
