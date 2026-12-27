class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int width = s1.length();
        if (width > s2.length()) {
            return false;
        }
        if (width == 0) {
            return true;
        }
        int[] difference = new int[26];
        for (int i = 0; i < width; i++) {
            int index = (int) s1.charAt(i) - (int) 'a';
            difference[index] += 1;
        }
        for (int right = 0; right < s2.length(); right++) {
            int incoming = (int) s2.charAt(right) - (int) 'a';
            difference[incoming] -= 1;
            if (right >= width) {
                int outgoing = (int) s2.charAt(right - width) - (int) 'a';
                difference[outgoing] += 1;
            }
            if (right + 1 >= width && allZero(difference)) {
                return true;
            }
        }
        return false;
    }

    private boolean allZero(int[] counts) {
        for (int count : counts) {
            if (count != 0) {
                return false;
            }
        }
        return true;
    }
}
