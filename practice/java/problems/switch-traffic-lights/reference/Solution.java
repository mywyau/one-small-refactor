class Solution {
    public String trafficAction(String light) {
        return switch (light) {
            case "red" -> "stop";
            case "yellow" -> "wait";
            case "green" -> "go";
            default -> "unknown";
        };
    }
}
