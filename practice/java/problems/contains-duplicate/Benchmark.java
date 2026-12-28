class Benchmark {
    private static long measure(int size) {
        int[] nums = new int[size];
        for (int i = 0; i < size; i++) nums[i] = i * 7919 % size;
        Solution solution = new Solution();

        long start = System.nanoTime();
        boolean answer = solution.containsDuplicate(nums);
        long elapsed = System.nanoTime() - start;
        if (answer) throw new AssertionError("Incorrect result at input size " + size);
        return elapsed;
    }

    public static void main(String[] args) throws Exception {
        BenchmarkSupport.run(Benchmark::measure);
    }
}
