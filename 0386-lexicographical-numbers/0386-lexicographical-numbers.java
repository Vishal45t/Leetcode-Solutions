class Solution {
    public static void solve(int startNum, int n, List<Integer> res) {

        if(startNum > n){
            return;
        }

        res.add(startNum);

        for(int i = 0; i <= 9; i++){
            int curr = startNum * 10 + i;

            solve(curr, n, res);
        }
    }

    public List<Integer> lexicalOrder(int n) {

        List<Integer> res = new ArrayList<>();

        for(int i = 1; i <= 9; i++){
            solve(i, n, res);
        }

        return res;
    }
}