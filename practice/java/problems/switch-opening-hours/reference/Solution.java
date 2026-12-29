class Solution {
    public int openingHour(String day) {
        return switch (day) {
            case "mon", "tue", "wed", "thu", "fri" -> 9;
            case "sat", "sun" -> 10;
            default -> -1;
        };
    }
}
