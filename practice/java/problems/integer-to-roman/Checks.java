class Checks extends PracticeChecks {
    public static void main(String[] args) {
        Solution solution = new Solution();
        expect("LVIII", solution.intToRoman(58));
        expect("CMXLIV", solution.intToRoman(944));
        expect("MMMCMXCIX", solution.intToRoman(3999));
        expect("IV", solution.intToRoman(4));
    }
}
