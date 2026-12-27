class Solution {
    public int characterReplacement(String s, int k) {
        int[] counts = new int[26];
        int left = 0;
        int mostFrequent = 0;
        int best = 0;
        for (int right = 0; right < s.length(); right++) {
            int incoming = (int) s.charAt(right) - (int) 'A';
            counts[incoming] += 1;
            mostFrequent = Math.max(mostFrequent, counts[incoming]);
            while (right - left + 1 - mostFrequent > k) {
                int outgoing = (int) s.charAt(left) - (int) 'A';
                counts[outgoing] -= 1;
                left += 1;
            }
            best = Math.max(best, right - left + 1);
        }
        return best;
    }
}
