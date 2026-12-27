class Solution {
    public int[] findRedundantConnection(int[][] edges) {
        int[] parents = new int[edges.length + 1];
        int[] sizes = new int[parents.length];
        for (int nodeIndex = 0; nodeIndex < parents.length; nodeIndex++) {
            parents[nodeIndex] = nodeIndex;
            sizes[nodeIndex] = 1;
        }
        for (int[] edge : edges) {
            int left = find(parents, edge[0]);
            int right = find(parents, edge[1]);
            if (left == right) {
                return edge;
            }
            if (sizes[left] < sizes[right]) {
                parents[left] = right;
                sizes[right] += sizes[left];
            } else {
                parents[right] = left;
                sizes[left] += sizes[right];
            }
        }
        return new int[]{};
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
