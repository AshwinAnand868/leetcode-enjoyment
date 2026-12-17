class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integer> frequencyMap = new HashMap<>();
        int n = nums.length;

        // storing frequency inside the map
        for(int num : nums) {
            frequencyMap.put(num, frequencyMap.getOrDefault(num, 0) + 1);
        }

        // min heap
        PriorityQueue<Integer> pq = new PriorityQueue<>(
            (a,b) -> frequencyMap.get(a) - frequencyMap.get(b)
        );

        for(int num : frequencyMap.keySet()) {
            pq.offer(num);

            if(pq.size() > k) {
                pq.poll();
            }
        }

        int[] result = new int[k];

        for(int i = 0; i < k; ++i) {
            result[i] = pq.poll();
        }

        return result;
    }
}