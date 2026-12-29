class Solution {
    public boolean canConstruct(String ransomNote, String magazine) {
        int[] counts = new int[26];
        int a = (int) 'a';
        for (int index = 0; index < magazine.length(); index++) {
            counts[(int) magazine.charAt(index) - a] += 1;
        }
        for (int index = 0; index < ransomNote.length(); index++) {
            int letter = (int) ransomNote.charAt(index) - a;
            if (counts[letter] == 0) {
                return false;
            }
            counts[letter] -= 1;
        }
        return true;
    }
}
