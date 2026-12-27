class Solution {
    public int minCostConnectPoints(int[][] points) {
        if (points.length == 0) {
            return 0;
        }
        boolean[] added = new boolean[points.length];
        int[] cheapest = new int[points.length];
        for (int index = 1; index < points.length; index++) {
            cheapest[index] = 2147483647;
        }
        int total = 0;
        for (int step = 0; step < points.length; step++) {
            int nearest = -1;
            for (int index = 0; index < points.length; index++) {
                if (!added[index] && (nearest < 0 || cheapest[index] < cheapest[nearest])) {
                    nearest = index;
                }
            }
            added[nearest] = true;
            total += cheapest[nearest];
            for (int index = 0; index < points.length; index++) {
                if (!added[index]) {
                    int distance = Math.abs(points[nearest][0] - points[index][0]) + Math.abs(points[nearest][1] - points[index][1]);
                    cheapest[index] = Math.min(cheapest[index], distance);
                }
            }
        }
        return total;
    }
}
