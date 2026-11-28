class Solution {
    public int longestConsecutive(int[] nums) {
        if(nums ==null || nums.length ==0) return 0;

        int c=0, max=0;
        Set<Integer> set = new HashSet<>();
        for(int i=0; i<nums.length; i++){
            set.add(nums[i]);
        }

        for(int i=0;i<nums.length; i++){
            if(!set.contains(nums[i]-1)){
                int newNum=nums[i];
                c=0;
                while(set.contains(newNum)){
                    newNum++;
                    c++;
                }
                max=Math.max(c, max);
            }
        }
        return max;
    }
}
