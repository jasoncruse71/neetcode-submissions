class Solution {
    public int search(int[] nums, int target) {
        int midpoint = nums.length / 2;

        if (nums[midpoint] == target) {
            return midpoint;
        }

        else if (target > nums[midpoint]) {
            for (int i = midpoint + 1; i < nums.length; i++) {
                if(nums[i] == target) {
                    return i;
                }
            }
        }

        else if (target < nums[midpoint]) {
            for (int i = midpoint - 1; i >= 0; i--) {
                if(nums[i] == target) {
                    return i;
                }
            }
        }

        return -1;
    }
}
