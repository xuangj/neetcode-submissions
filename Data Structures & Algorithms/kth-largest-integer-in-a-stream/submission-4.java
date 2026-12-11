class KthLargest {
    private Queue<Integer> pq;
    private int k;

    public KthLargest(int k, int[] nums) {
        this.pq = new PriorityQueue<>();
        this.k = k;

        for (int n : nums) {
            add(n);
        }
    }
    
    public int add(int val) {
        pq.offer(val);

        if (pq.size() > k) {
            pq.poll();
        }
        return pq.peek();
    }
}
