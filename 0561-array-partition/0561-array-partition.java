class Solution {
    public int arrayPairSum(int[] nums) {
        Arrays.sort(nums);
        int n = nums.length;
        int i = 0;
        int ans = 0;

        while(i < n){
            ans += nums[i];
            i += 2;
        }

        return ans;
    }
}