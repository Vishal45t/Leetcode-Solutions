class Solution {
    public String longestDiverseString(int a, int b, int c) {
        PriorityQueue<int[]> pq = new PriorityQueue<>((x, y) -> y[1] - x[1]);

        if (a > 0)
            pq.add(new int[] { 'a', a });
        if (b > 0)
            pq.add(new int[] { 'b', b });
        if (c > 0)
            pq.add(new int[] { 'c', c });

        StringBuilder sb = new StringBuilder();

        while (!pq.isEmpty()) {
            int[] ar = pq.poll();

            char char1 = (char) ar[0];
            int freq = ar[1];

            int n = sb.length();

            if (n >= 2 && sb.charAt(n - 1) == char1 && sb.charAt(n - 2) == char1) {
                if (pq.isEmpty()) {
                    break;
                }
                int[] newAr = pq.poll();
                char char2 = (char) newAr[0];
                int freq2 = newAr[1];

                sb.append(char2);
                freq2--;

                if (freq2 > 0) {
                    pq.add(new int[] { char2, freq2 });
                }

                if (freq > 0) {
                    pq.add(new int[] { char1, freq });
                }
            } else {
                sb.append(char1);
                freq--;

                if (freq > 0) {
                    pq.add(new int[] { char1, freq });
                }
            }
        }
        return sb.toString();
    }
}