class Solution {
    public int[] fairCandySwap(int[] aliceSizes, int[] bobSizes) {
        int sumA = 0;
        int sumB = 0;
        int[] ans = new int[2];
        for(int x : aliceSizes){
            sumA += x;
        }
        for(int x : bobSizes){
            sumB += x;
        }

        for(int i = 0; i < aliceSizes.length; i++){
            for(int j = 0; j < bobSizes.length; j++){
                int sum1 = sumA-aliceSizes[i]+bobSizes[j];
                int sum2 = sumB-bobSizes[j]+aliceSizes[i];

                if(sum1 == sum2){
                    ans[0] = aliceSizes[i];
                    ans[1] = bobSizes[j];
                    return ans;
                }
            }
        }
        return ans;
    }
}