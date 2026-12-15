class Solution {
    public String removeStars(String s) {
        Stack<Character> st = new Stack<>();
        String ans = "";

        for(char ch : s.toCharArray()){
            if(ch != '*'){
                st.push(ch);
            }else if(ch == '*' && !st.empty()){
                st.pop();
            }
        }
        for(char ch : st){
            ans += ch;
        }
        return ans;
    }
}