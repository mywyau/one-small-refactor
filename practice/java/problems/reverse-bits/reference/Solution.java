class Solution {
    public int reverseBits(int n) {
        int bits = n;
        int reversed = 0;
        for (int index = 0; index < 32; index++) {
            reversed = reversed << 1 | bits & 1;
            bits = (bits >>> 1);
        }
        return reversed;
    }
}
