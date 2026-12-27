class Solution {
    public int leastInterval(char[] tasks, int n) {
        int[] counts = new int[26];
        for (char task : tasks) {
            counts[(int) task - (int) 'A'] += 1;
        }
        int mostFrequent = 0;
        int tied = 0;
        for (int count : counts) {
            if (count > mostFrequent) {
                mostFrequent = count;
                tied = 1;
            } else if (count == mostFrequent) {
                tied += 1;
            }
        }
        if (mostFrequent == 0) {
            return 0;
        }
        return Math.max(tasks.length, (mostFrequent - 1) * (n + 1) + tied);
    }
}
