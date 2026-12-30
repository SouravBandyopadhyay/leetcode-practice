class Solution {
    public int numSubseq(int[] nums, int target) {
        Arrays.sort(nums);

        int n = nums.length;
        int MOD = 1_000_000_007;

        //precompute powers of 2
        int[] pow = new int[n];
        pow[0] = 1;

        for(int i=1;i<n;i++){
            pow[i]=(int)((2L*pow[i-1])%MOD);
        }

        int left = 0, right = n-1;
        int res = 0;
        while(left<=right){
            if(nums[left]+nums[right]<=target){
                res = (res+pow[right-left]) % MOD;
                left++;
            }else{
                right--;
            }
        }


        return (int) res;
    }
}