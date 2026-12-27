import java.util.PriorityQueue;

class KthLargest {
    private final int k;
    private final PriorityQueue<Integer> largest = new PriorityQueue<>();

    public KthLargest(int k, int[] nums) {
        this.k = k;
        for (int value : nums) {
            add(value);
        }
    }

    public int add(int val) {
        largest.add(val);
        if (largest.size() > k) {
            largest.remove();
        }
        return largest.element();
    }
}
