class Solution {
    public List<List<Integer>> threeSum(int[] nums) {

        if(nums == null || nums.length ==0) return null;

        Set<List<Integer>> set = new HashSet<>();
        int target =0;
        
        Arrays.sort(nums);
        for(int i=0; i<nums.length; i++){
            int currTarget = target - nums[i];
            int j=0, k=nums.length-1;
            while(j<k && i!=j && i!=k){
                    if(nums[j]+nums[k] == currTarget){
                        set.add(List.of(nums[i],nums[j],nums[k]));
                        j++;
                        k--;
                    }else if(nums[j]+nums[k] < currTarget){
                        j++;
                    }else{
                        k--;
                    }
            }
        }
        return set.stream().collect(Collectors.toList());
    }
}
