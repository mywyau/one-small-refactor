class Solution {
    public int[] nextLargerWait(int[] seats) {
        int[] result = new int[seats.length];
        int[] waiting = new int[seats.length];
        int count = 0;
        for (int i = 0; i < seats.length; i++) {
            while (count > 0 && seats[waiting[count - 1]] < seats[i]) {
                count -= 1;
                int bus = waiting[count];
                result[bus] = i - bus;
            }
            waiting[count] = i;
            count += 1;
        }
        return result;
    }
}
