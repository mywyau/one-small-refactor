class Checks extends PracticeChecks {
    public static void main(String[] args) {
        Solution solution = new Solution();
        expect("stop", solution.trafficAction("red"));
        expect("wait", solution.trafficAction("yellow"));
        expect("go", solution.trafficAction("green"));
        expect("unknown", solution.trafficAction("GREEN"));
        expect("unknown", solution.trafficAction(""));
    }
}
