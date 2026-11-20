class Solution {
    public int hammingWeight(int n) {
        String ans = "";
        int count = 0;
        while (n != 0) {
            int num = n % 2;
            n = n / 2;
            ans += num;
        }
        for (int i = 0; i < ans.length(); i++) {
            if (ans.charAt(i) == '1') {
                count++;
            }
        }
        return count;
    }
}