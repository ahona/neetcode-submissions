class Solution {
    public int[] topKFrequent(int[] nums, int k) {

        if (nums == null || nums.length == 0) return new int[]{};
        Map<Integer, Integer> freqMap = new HashMap<>();

        for(int i=0; i<nums.length; i++){
            freqMap.put(nums[i], freqMap.getOrDefault(nums[i],0)+1);
        }

        PriorityQueue<Map.Entry<Integer, Integer>> queue = new PriorityQueue<>((x,y) -> x.getValue() - y.getValue());


        for(Map.Entry<Integer, Integer> e : freqMap.entrySet()){
            queue.offer(e);
            if(queue.size() > k){
                queue.poll();
            }
        }

         

        int[] res = new int[k];
        int c=0;
        while(!queue.isEmpty()){
            res[c] = queue.poll().getKey();
            c++;
        }
        return res;
    }

}
