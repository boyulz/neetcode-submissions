class Solution {
    public int[][] merge(int[][] intervals) {
        List<int[]> res = new ArrayList<>();
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> (a[0] - b[0]));
        for (int[] interval: intervals) {
            pq.add(interval);
        }
        int[] interval = pq.poll();
        while (!pq.isEmpty()) {
            int[] top = pq.peek();
            if (top[0] <= interval[1]) {
                interval[1] = Math.max(top[1], interval[1]);
                pq.poll();
            } else {
                res.add(interval);
                interval = pq.poll();
            }
        }
        res.add(interval);
        return res.toArray(new int[res.size()][]);
    }
}
