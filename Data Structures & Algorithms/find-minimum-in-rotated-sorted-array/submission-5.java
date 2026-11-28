class Solution {
    public int findMin(int[] nums) {

        int low =0;
        int high = nums.length-1;
        int currSmallest =10000000;

         while (low <= high) {
            // If the current portion is already sorted
            if (nums[low] <= nums[high]) {
                currSmallest = Math.min(currSmallest, nums[low]);
                break;
            }

            int mid = (low + high) / 2;

            // Left half is sorted
            if (nums[low] <= nums[mid]) {
                currSmallest = Math.min(currSmallest, nums[low]);
                low = mid + 1;
            } else {
                // Right half is sorted
                currSmallest = Math.min(currSmallest, nums[mid]);
                high = mid - 1;
            }
        }

        return currSmallest;
    }
}
