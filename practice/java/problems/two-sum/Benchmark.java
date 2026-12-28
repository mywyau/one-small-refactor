class Benchmark {
    private static long measure(int size) {
        int first = size - 2;
        int second = size - 1;
        int[] nums = new int[size];
        for (int i = 0; i < first; i++) {
            nums[i] = first - 1 - i;
        }
        nums[first] = first;
        nums[second] = second;
        int target = nums[first] + nums[second];
        Solution solution = new Solution();

        long start = System.nanoTime();
        int[] answer = solution.twoSum(nums, target);
        long elapsed = System.nanoTime() - start;

        if (answer == null || answer.length != 2
                || !((answer[0] == first && answer[1] == second) || (answer[0] == second && answer[1] == first))) {
            throw new AssertionError("Incorrect result at input size " + size);
        }
        return elapsed;
    }

    public static void main(String[] args) throws Exception {
        BenchmarkSupport.run(Benchmark::measure);
    }
}
