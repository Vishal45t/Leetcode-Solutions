class Solution {
    public int numOfSubarrays(int[] arr) {
        int evenCount = 1;
        int oddCount = 0;
        long res = 0;
        long sum = 0;
        int mod = 1000000007;

        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];

            if (sum % 2 == 0) {
                res = (res + oddCount) % mod;
                evenCount++;
            } else {
                res = (res + evenCount) % mod;
                oddCount++;
            }

            evenCount %= mod;
            oddCount %= mod;
        }

        return (int) res;
    }
}