class Solution {
    public int hIndex(int[] citations) {
        int papers = citations.length;
        int[] counts = new int[papers + 1];
        for (int value : citations) {
            counts[Math.min(value, papers)] += 1;
        }
        int atLeast = 0;
        for (int h = papers; h > -1; h--) {
            atLeast += counts[h];
            if (atLeast >= h) {
                return h;
            }
        }
        return 0;
    }
}
