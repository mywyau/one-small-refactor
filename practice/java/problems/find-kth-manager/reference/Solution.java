class Solution {
    public int[] kthManagers(int[] parents, int[][] queries) {
        int[][] jumps = new int[30][parents.length];
        for (int employee = 0; employee < parents.length; employee++) {
            jumps[0][employee] = parents[employee];
        }
        for (int bit = 1; bit < jumps.length; bit++) {
            for (int employee = 0; employee < parents.length; employee++) {
                int middle = jumps[bit - 1][employee];
                jumps[bit][employee] = -1;
                if (middle != -1) {
                    jumps[bit][employee] = jumps[bit - 1][middle];
                }
            }
        }
        int[] results = new int[queries.length];
        for (int index = 0; index < queries.length; index++) {
            int employee = queries[index][0];
            int levels = queries[index][1];
            int bit = 0;
            while (levels > 0 && employee != -1) {
                if ((levels & 1) != 0) {
                    employee = jumps[bit][employee];
                }
                levels = levels >> 1;
                bit += 1;
            }
            results[index] = employee;
        }
        return results;
    }
}
