class Solution {
    public int lengthOfLastWord(String s) {
        int index = s.length() - 1;
        while (index >= 0 && (s.charAt(index) == ' ')) {
            index -= 1;
        }
        int end = index;
        while (index >= 0 && !(s.charAt(index) == ' ')) {
            index -= 1;
        }
        return end - index;
    }
}
