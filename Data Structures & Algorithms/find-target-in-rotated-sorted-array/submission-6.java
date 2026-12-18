class Solution {
    public int search(int[] nums, int target) {
        int l=0;
        int r=nums.length-1;
        if(nums[l]== target){
            return l;
        }
        else if(nums[r]==target){
            return r;
        }

        while(l<r){
            int m=l+(r-l)/2;
            if(nums[l]== target){
                return l;
            }
            else if(nums[r]==target){
                return r;
            }
            else if(target==nums[m]){
                return m;
            }
            if (nums[l] <= nums[m]) {
                if (target > nums[m] || target < nums[l]) {
                    l = m + 1;
                } else {
                    r = m - 1;
                }
            } else {
                if (target < nums[m] || target > nums [r]) {
                    r = m - 1;
                } else {
                    l = m + 1;
                }
            }
        }
        return -1;

    }
}
