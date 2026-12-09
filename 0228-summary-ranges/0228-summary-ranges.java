class Solution {
    public List<String> summaryRanges(int[] nums) {
        List<String> ans = new ArrayList<>();
        for(int i = 0; i < nums.length; i++){
            int count = 1;
            int curr = nums[i]+1;
            int j = i+1;

            while(j < nums.length && nums[j] == curr){
                curr += 1;
                j++;
                count++;
            }

            if(count == 1){
                ans.add(String.valueOf(nums[i]));
            }else{
                ans.add(nums[i] + "->" + nums[j - 1]);
            }
            i = j-1;
        }
        return ans;
    }
}