class Solution {
    public int minMutation(String startGene, String endGene, String[] bank) {
        if (startGene.equals(endGene)) {
            return 0;
        }
        String[] queue = new String[bank.length + 1];
        int[] distances = new int[bank.length + 1];
        boolean[] used = new boolean[bank.length];
        queue[0] = startGene;
        int read = 0;
        int end = 1;
        while (read < end) {
            String gene = queue[read];
            int distance = distances[read];
            read += 1;
            for (int index = 0; index < bank.length; index++) {
                if (!used[index] && adjacent(gene, bank[index])) {
                    if (bank[index].equals(endGene)) {
                        return distance + 1;
                    }
                    used[index] = true;
                    queue[end] = bank[index];
                    distances[end] = distance + 1;
                    end += 1;
                }
            }
        }
        return -1;
    }

    private boolean adjacent(String a, String b) {
        int changes = 0;
        for (int index = 0; index < a.length(); index++) {
            if (a.charAt(index) != b.charAt(index)) {
                changes += 1;
            }
        }
        return changes == 1;
    }
}
