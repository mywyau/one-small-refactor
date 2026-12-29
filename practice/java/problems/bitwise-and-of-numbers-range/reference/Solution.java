class Solution {
    public int rangeBitwiseAnd(int left, int right) {
        int low = left;
        int high = right;
        int shifted = 0;
        while (low != high) {
            low = low >> 1;
            high = high >> 1;
            shifted += 1;
        }
        return low << shifted;
    }
}
