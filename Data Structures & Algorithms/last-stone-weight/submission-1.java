class Solution {
    public int lastStoneWeight(int[] stones) {
        Queue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        for (int s : stones) {
            pq.offer(s);
        }

        if (pq.size() == 1) {
            return pq.peek();
        }

        while (!pq.isEmpty()) {
            int x = pq.poll();
            int y = pq.peek();
            
            if (x != y) {
                pq.poll();
                pq.offer(x - y);
            } else {
                pq.poll();
            }

            if (pq.size() == 1) {
                return pq.poll();
            }
        }
        return 0;
    }
}
