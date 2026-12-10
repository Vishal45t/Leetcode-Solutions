class Solution {
    public String getHint(String secret, String guess) {
        int bulls = 0;
        int cows = 0;
        String ans = "";
        StringBuilder guess2 = new StringBuilder();
        Map<Character, Integer> mp = new HashMap<>();

        for (int i = 0; i < secret.length(); i++) {
            if (secret.charAt(i) == guess.charAt(i)) {
                bulls++;
            } else {
                guess2.append(guess.charAt(i));
                char ch = secret.charAt(i);
                mp.put(ch, mp.getOrDefault(ch, 0) + 1);
            }
        }

        for (int i = 0; i < guess2.length(); i++) {
            char ch = guess2.charAt(i);
            if (mp.containsKey(ch) && mp.get(ch)> 0) {
                mp.put(ch, mp.get(ch) - 1);
                cows++;
            }
        }
        ans = String.valueOf(bulls)+'A'+String.valueOf(cows)+'B';
        return ans;
    }
}