class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        int[] incoming = new int[numCourses];
        int[] outgoing = new int[numCourses];
        for (int[] pair : prerequisites) {
            incoming[pair[0]] += 1;
            outgoing[pair[1]] += 1;
        }
        int[][] dependents = new int[numCourses][0];
        for (int course = 0; course < numCourses; course++) {
            dependents[course] = new int[outgoing[course]];
            outgoing[course] = 0;
        }
        for (int[] pair : prerequisites) {
            dependents[pair[1]][outgoing[pair[1]]] = pair[0];
            outgoing[pair[1]] += 1;
        }
        int[] order = new int[numCourses];
        int next = 0;
        for (int course = 0; course < numCourses; course++) {
            if (incoming[course] == 0) {
                order[next] = course;
                next += 1;
            }
        }
        int read = 0;
        while (read < next) {
            int course = order[read];
            read += 1;
            for (int dependent : dependents[course]) {
                incoming[dependent] -= 1;
                if (incoming[dependent] == 0) {
                    order[next] = dependent;
                    next += 1;
                }
            }
        }
        if (next != numCourses) {
            return new int[]{};
        }
        return order;
    }
}
