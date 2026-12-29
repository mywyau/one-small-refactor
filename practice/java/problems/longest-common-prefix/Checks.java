class Checks extends PracticeChecks {
    public static void main(String[] args) {
        Solution solution = new Solution();
        expect("inter", solution.longestCommonPrefix(new String[]{"interview", "internet", "internal"}));
        expect("", solution.longestCommonPrefix(new String[]{"abc", "xyz"}));
        expect("same", solution.longestCommonPrefix(new String[]{"same", "same"}));
        expect("", solution.longestCommonPrefix(new String[]{"", "empty"}));
    }
}
