class Solution {
    public boolean isUgly(int n) {
        for (int i = 2; i < n; i++) {
            if (i == 2 || i == 3 || i == 5) {
                continue;
            } else if (n % i == 0) {
                return false;
            }
        }
        return true;
    }
}