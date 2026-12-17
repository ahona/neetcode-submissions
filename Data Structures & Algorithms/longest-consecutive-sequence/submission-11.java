class Solution {
    public int longestConsecutive(int[] nums) {
        if(nums == null || nums.length == 0) return 0;

        if(nums.length==1) return 1;

        int max=1;
        Set<Integer> set = new HashSet<>();
        for(int i=0; i<nums.length; i++){
            set.add(nums[i]);
        }

        for(int i=0; i<nums.length; i++){
            if(!set.contains(nums[i]-1) && set.contains(nums[i]+1)){
              int curr = nums[i];
              int c=0;
              while(set.contains(curr)){
                c++;
                curr++;
              }
              max = Math.max(max, c);
            }
        }

        return max;
    }
}
