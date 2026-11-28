class Solution {
    public int[] topKFrequent(int[] nums, int k) {

        if(nums == null || nums.length ==0 || k ==0 ) return null;
        Map<Integer, Integer> freqMap = new HashMap<>();

        for(int i=0; i<nums.length; i++){
            freqMap.put(nums[i], freqMap.getOrDefault(nums[i],0)+1);
        }

        PriorityQueue<Map.Entry<Integer, Integer>> p = new PriorityQueue<>((x,y) -> x.getValue() - y.getValue());

        freqMap.entrySet().forEach(e -> {
            p.offer(e);

            if(p.size()>k){
                p.poll();
            }
        });

        int[] res = new int[k];
        int c =0;

        while(!p.isEmpty()){
            res[c] = p.poll().getKey();
            c++;
        }

        return res;
    }

}
