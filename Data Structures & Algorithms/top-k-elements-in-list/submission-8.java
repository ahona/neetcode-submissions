class Solution {
    public int[] topKFrequent(int[] nums, int k) {

        if(nums == null || nums.length ==0) return null;
        Map<Integer, Integer> freqMap = new HashMap<>();
        for(int i=0; i<nums.length; i++){
            freqMap.put(nums[i], freqMap.getOrDefault(nums[i],0)+1);
        }

        PriorityQueue<Map.Entry<Integer, Integer>> p = new PriorityQueue<>((a,b) -> a.getValue() - b.getValue());

        for(Map.Entry<Integer, Integer> entry: freqMap.entrySet()){
            p.offer(entry);
        }

        while(p.size()>k){
            p.poll();
        }
     
        int[] res = new int[k];
        int c=0;
        while(!p.isEmpty()){
            Map.Entry<Integer, Integer> e = p.poll();
            res[c] = e.getKey();
            c++;
        }

        return res;
    }

}
