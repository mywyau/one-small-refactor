class Checks extends PracticeChecks {
    public static void main(String[] args) {
        Solution solution = new Solution();
        expect("/var/run", solution.simplifyPath("/var//logs/../run/./"));
        expect("/", solution.simplifyPath("/../../"));
        expect("/a/.cache", solution.simplifyPath("/a/.../../.cache/"));
        expect("/a/b", solution.simplifyPath("/a//b"));
    }
}
