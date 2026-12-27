class Solution {
    public int countSharedReadings(int[] first, int[] second) {
        int firstIndex = 0;
        int secondIndex = 0;
        int matches = 0;
        while (firstIndex < first.length && secondIndex < second.length) {
            if (first[firstIndex] < second[secondIndex]) {
                firstIndex++;
            } else if (first[firstIndex] > second[secondIndex]) {
                secondIndex++;
            } else {
                matches++;
                firstIndex++;
                secondIndex++;
            }
        }
        return matches;
    }
}
