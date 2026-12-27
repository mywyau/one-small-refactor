class Solution {
    public int maximumCoverageScore(int[] scores, int[][] links) {
        if (scores.length == 0) {
            return 0;
        }
        int[] degrees = new int[scores.length];
        for (int[] link : links) {
            degrees[link[0]] += 1;
            degrees[link[1]] += 1;
        }
        int[][] neighbours = new int[scores.length][0];
        for (int building = 0; building < scores.length; building++) {
            neighbours[building] = new int[degrees[building]];
            degrees[building] = 0;
        }
        for (int[] link : links) {
            int left = link[0];
            int right = link[1];
            neighbours[left][degrees[left]] = right;
            neighbours[right][degrees[right]] = left;
            degrees[left] += 1;
            degrees[right] += 1;
        }
        int[] use = new int[scores.length];
        int[] skip = new int[scores.length];
        visit(0, -1, scores, neighbours, use, skip);
        return Math.max(use[0], skip[0]);
    }

    private void visit(int building, int parent, int[] scores, int[][] neighbours, int[] use, int[] skip) {
        use[building] = scores[building];
        for (int child : neighbours[building]) {
            if (child != parent) {
                visit(child, building, scores, neighbours, use, skip);
                use[building] += skip[child];
                skip[building] += Math.max(use[child], skip[child]);
            }
        }
    }
}
