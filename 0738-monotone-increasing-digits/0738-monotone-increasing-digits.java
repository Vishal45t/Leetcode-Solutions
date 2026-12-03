class Solution {
    public int monotoneIncreasingDigits(int n) {
        char[] ch = String.valueOf(n).toCharArray();
        int start = ch.length;

        for (int i = ch.length - 1; i > 0; i--) {
            if (ch[i] < ch[i - 1]) {
                ch[i - 1]--;
                start = i;
            }
        }

        for (int i = start; i < ch.length; i++) {
            ch[i] = '9';
        }

        return Integer.parseInt(new String(ch));
    }
}