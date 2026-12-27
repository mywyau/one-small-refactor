class Solution {
    public int[] countCompatibleProfiles(int[] profiles, int[] availableMasks) {
        int[] counts = new int[1 << 16];
        for (int profile : profiles) {
            counts[profile] += 1;
        }
        for (int bit = 0; bit < 16; bit++) {
            int flag = 1 << bit;
            for (int mask = 0; mask < counts.length; mask++) {
                if ((mask & flag) != 0) {
                    counts[mask] += counts[mask ^ flag];
                }
            }
        }
        int[] results = new int[availableMasks.length];
        for (int index = 0; index < results.length; index++) {
            results[index] = counts[availableMasks[index]];
        }
        return results;
    }
}
