class Solution {
    public int countEntries(String[] events) {
        boolean unlocked = false;
        int entries = 0;
        for (String event : events) {
            switch (event) {
                case "coin" -> unlocked = true;
                case "push" -> {
                    if (unlocked) {
                        entries++;
                        unlocked = false;
                    }
                }
                case "reset" -> unlocked = false;
                default -> { }
            }
        }
        return entries;
    }
}
