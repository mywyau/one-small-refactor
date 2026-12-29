class Checks extends PracticeChecks {
    public static void main(String[] args) {
        Solution solution = new Solution();
        expect(true, solution.isPalindrome(1221));
        expect(true, solution.isPalindrome(12321));
        expect(false, solution.isPalindrome(-121));
        expect(false, solution.isPalindrome(120));
        expect(true, solution.isPalindrome(0));
        expect(false, solution.isPalindrome(2147483647));
    }
}
