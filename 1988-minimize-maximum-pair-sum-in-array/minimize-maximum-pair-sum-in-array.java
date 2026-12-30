class Solution {
    public int minPairSum(int[] nums) {
        Arrays.sort(nums);
        int left = 0, right = nums.length-1;
        int res = 0;
        while(left<right){
            res = Math.max(res,nums[left]+nums[right]);
            left++;
            right--;
        }
        return res;
    }
}