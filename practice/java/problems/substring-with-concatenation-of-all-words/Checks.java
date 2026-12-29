class Checks extends PracticeChecks {
    public static void main(String[] args) {
        Solution solution = new Solution();
        anyOrder(list(0, 9), solution.findSubstring("barfoofoofoobar", new String[]{"foo", "bar"}));
        anyOrder(list(0, 1, 2), solution.findSubstring("aaaaaa", new String[]{"aa", "aa"}));
        anyOrder(list(), solution.findSubstring("bluegreenred", new String[]{"blue", "blue"}));
        anyOrder(list(0, 3), solution.findSubstring("catdogcat", new String[]{"cat", "dog"}));
    }
}
