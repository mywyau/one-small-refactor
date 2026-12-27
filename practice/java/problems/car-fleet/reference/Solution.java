import java.util.Arrays;
import java.util.Comparator;

class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        int[][] cars = new int[position.length][2];
        for (int index = 0; index < position.length; index++) {
            cars[index][0] = position[index];
            cars[index][1] = speed[index];
        }
        Arrays.sort(cars, Comparator.<int[]>comparingInt(row -> row[0]).reversed());
        int fleets = 0;
        double slowestArrival = -1.0;
        for (int[] car : cars) {
            double duration = (double) (target - car[0]) / (double) car[1];
            if (duration > slowestArrival) {
                slowestArrival = duration;
                fleets += 1;
            }
        }
        return fleets;
    }
}
