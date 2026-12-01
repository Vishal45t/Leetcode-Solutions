class Solution {
    public int maximumGap(int[] nums) {
        int maxdiff = 0;
        if(nums.length == 1){
            return 0;
        }

        Arrays.sort(nums);

        for(int i = 1; i < nums.length; i++){
            int diff = nums[i] - nums[i-1];

            if(diff > maxdiff){
                maxdiff = diff;
            }
        }
        return maxdiff;
    }
}