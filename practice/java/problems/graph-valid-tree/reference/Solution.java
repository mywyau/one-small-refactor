class Solution {
    public boolean validTree(int n, int[][] edges) {
        if (edges.length != n - 1) {
            return false;
        }
        int[] parents = new int[n];
        int[] sizes = new int[n];
        for (int nodeIndex = 0; nodeIndex < n; nodeIndex++) {
            parents[nodeIndex] = nodeIndex;
            sizes[nodeIndex] = 1;
        }
        for (int[] edge : edges) {
            int left = find(parents, edge[0]);
            int right = find(parents, edge[1]);
            if (left == right) {
                return false;
            }
            if (sizes[left] < sizes[right]) {
                parents[left] = right;
                sizes[right] += sizes[left];
            } else {
                parents[right] = left;
                sizes[left] += sizes[right];
            }
        }
        return true;
    }

    private int find(int[] parents, int nodeIndex) {
        int root = nodeIndex;
        while (parents[root] != root) {
            parents[root] = parents[parents[root]];
            root = parents[root];
        }
        return root;
    }
}
