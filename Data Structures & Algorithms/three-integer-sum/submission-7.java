class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        if(nums ==null || nums.length ==0) return null;


        Arrays.sort(nums);
        Set<List<Integer>> set = new HashSet<>();

        for(int i=0;i<nums.length; i++){
            int j=i+1;
            int k=nums.length-1;

            while(j<k){
                int sum = nums[i]+nums[j]+nums[k];
                if(sum==0){
                    set.add(Arrays.asList(nums[i],nums[j],nums[k]));
                    j++;
                    k--;
                }else if(sum<0){
                    j++;
                }else{
                    k--;
                }
            }
        }
        return set.stream().collect(Collectors.toList());
        
    }
}
