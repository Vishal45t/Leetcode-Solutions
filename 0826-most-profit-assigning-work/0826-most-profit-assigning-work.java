class Solution {
    public int maxProfitAssignment(int[] difficulty, int[] profit, int[] worker) {
        int n = difficulty.length;
        int[][] res = new int[n][2];

        for (int i = 0; i < n; i++) {
            res[i][0] = difficulty[i];
            res[i][1] = profit[i];
        }

        Arrays.sort(res, (a, b) -> {
            if (a[1] == b[1]) {
                return Integer.compare(a[0], b[0]);
            }

            return Integer.compare(b[1], a[1]);
        });

        Arrays.sort(worker);

        for (int i = 0; i < worker.length / 2; i++) {
            int temp = worker[i];
            worker[i] = worker[worker.length - 1 - i];
            worker[worker.length - 1 - i] = temp;
        }

        int j = 0;
        int k = 0;
        int profits = 0;
        while (j < worker.length && k < n) {
            if (res[k][0] <= worker[j]) {
                profits += res[k][1];
                j++;
            } else {
                k++;
            }
        }
        return profits;
    }
}