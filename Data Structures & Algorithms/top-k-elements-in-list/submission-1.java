class Solution {
    public int[] topKFrequent(int[] nums, int k) {

        Map<Integer, Integer> map = new HashMap<>();
        for(int i=0; i< nums.length; i++){
            map.put(nums[i], map.getOrDefault(nums[i], 0)+1);
        }

        List<Integer> [] buckets = new List[nums.length+1];
        int index=0;

        map.entrySet().forEach(e -> {
            if(buckets[e.getValue()]==null){
                buckets[e.getValue()] = new ArrayList<>();
            }
            buckets[e.getValue()].add(e.getKey());
        });

        List<Integer> resList = new LinkedList<>();

        for(int i = buckets.length-1; i>=0 && index<k; i--){
            if(buckets[i] !=null){
                for(Integer r : buckets[i]){
                    if(index == k) break;
                    resList.add(r);
                    index++;

                }
            }
        }

        int[] result = new int[resList.size()];
        for(int i=0; i< resList.size(); i++){
            result[i] = resList.get(i);
        }
        return result;
    }
}
