import java.util.*;

class Solution {
    public List<String> findRepeatedDnaSequences(String s) {

        List<String> ans = new ArrayList<>();
        HashMap<String, Integer> mp = new HashMap<>();

        int i = 0;
        int j = 0;
        String curr = "";

        while (j < s.length()) {

            curr += s.charAt(j);

            if (curr.length() == 10) {

                if (mp.getOrDefault(curr, 0) == 1) {
                    ans.add(curr);
                }

                mp.put(curr, mp.getOrDefault(curr, 0) + 1);

                curr = curr.substring(1);
            }

            j++;
        }

        return ans;
    }
}