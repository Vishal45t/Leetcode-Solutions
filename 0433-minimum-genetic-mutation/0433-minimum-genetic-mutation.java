import java.util.*;

class Solution {
    public int minMutation(String startGene, String endGene, String[] bank) {

        Set<String> set = new HashSet<>(Arrays.asList(bank));

        if (!set.contains(endGene)) {
            return -1;
        }

        Queue<String> q = new LinkedList<>();
        Set<String> visited = new HashSet<>();

        q.offer(startGene);
        visited.add(startGene);

        char[] genes = { 'A', 'C', 'G', 'T' };

        int steps = 0;

        while (!q.isEmpty()) {

            int size = q.size();

            for (int i = 0; i < size; i++) {

                String current = q.poll();

                if (current.equals(endGene)) {
                    return steps;
                }

                char[] arr = current.toCharArray();

                for (int j = 0; j < arr.length; j++) {

                    char original = arr[j];

                    for (char ch : genes) {

                        if (ch == original) {
                            continue;
                        }

                        arr[j] = ch;

                        String next = new String(arr);

                        if (set.contains(next) && !visited.contains(next)) {

                            q.offer(next);
                            visited.add(next);
                        }
                    }

                    arr[j] = original;
                }
            }

            steps++;
        }

        return -1;
    }
}