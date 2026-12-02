class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> cnt = new HashMap<>();
        for (int n: nums) {
            cnt.put(n, cnt.getOrDefault(n, 0) + 1);
        }
        List<int[]> order = new ArrayList<>();
        for (Map.Entry<Integer, Integer> entry: cnt.entrySet()) {
            order.add(new int[]{entry.getKey(), entry.getValue()});
        }
        order.sort((a, b) -> b[1] - a[1]);
        int[] res = new int[k];
        for (int i = 0; i < k; i ++) {
            res[i] = order.get(i)[0];
        }
        return res;
    }
}
