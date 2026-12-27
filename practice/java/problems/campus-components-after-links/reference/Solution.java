class Solution {
    public int[] componentsAfterLinks(int buildings, int[][] links) {
        int[] parents = new int[buildings];
        int[] sizes = new int[buildings];
        for (int building = 0; building < buildings; building++) {
            parents[building] = building;
            sizes[building] = 1;
        }
        int groups = buildings;
        int[] history = new int[links.length];
        for (int index = 0; index < links.length; index++) {
            int left = find(parents, links[index][0]);
            int right = find(parents, links[index][1]);
            if (left != right) {
                groups -= 1;
                if (sizes[left] < sizes[right]) {
                    parents[left] = right;
                    sizes[right] += sizes[left];
                } else {
                    parents[right] = left;
                    sizes[left] += sizes[right];
                }
            }
            history[index] = groups;
        }
        return history;
    }

    private int find(int[] parents, int building) {
        int root = building;
        while (parents[root] != root) {
            parents[root] = parents[parents[root]];
            root = parents[root];
        }
        return root;
    }
}
