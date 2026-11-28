class Solution {
    public int longestConsecutive(int[] nums) {

        Set<Integer> set = new HashSet<>();
        int max = 0;
        for(int i =0; i<nums.length; i++){
            set.add(nums[i]);
        }

        int count =0;
        for(int i=0; i<nums.length; i++){
            if(!set.contains(nums[i]-1)){
                count =0;
                 int curr = nums[i];
                while(set.contains(curr)){
                    count++;
                    curr +=1;
                    max = Math.max(max,count);
                }
            }
            
        }
        return max;
        
    }
}
