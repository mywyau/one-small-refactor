class Solution {
    public boolean mergeTriplets(int[][] triplets, int[] target) {
        boolean first = false;
        boolean second = false;
        boolean third = false;
        for (int[] triple : triplets) {
            if (triple[0] <= target[0] && triple[1] <= target[1] && triple[2] <= target[2]) {
                first = first || triple[0] == target[0];
                second = second || triple[1] == target[1];
                third = third || triple[2] == target[2];
            }
        }
        return first && second && third;
    }
}
