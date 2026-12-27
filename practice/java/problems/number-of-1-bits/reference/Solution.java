class Solution {
    public int hammingWeight(int n) {
        int bits = n;
        int count = 0;
        while (bits != 0) {
            bits &= bits - 1;
            count += 1;
        }
        return count;
    }
}
