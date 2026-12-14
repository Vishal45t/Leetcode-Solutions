class Solution {
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        boolean[] visited = new boolean[rooms.size()];
        Stack<Integer> st = new Stack<>();
        visited[0] = true;

        for(int i = 0; i < rooms.get(0).size(); i++){
            st.push(rooms.get(0).get(i));
            visited[rooms.get(0).get(i)] = true;
        }

        while(!st.empty()){
            int idx = st.pop();

            for(int i = 0; i < rooms.get(idx).size(); i++){
                if(visited[rooms.get(idx).get(i)] == true){
                    continue;
                }else{
                    st.push(rooms.get(idx).get(i));
                    visited[rooms.get(idx).get(i)] = true;
                }
            }
        }

        for(int i = 0; i < visited.length; i++){
            if(visited[i] == false){
                return false;
            }
        }
        return true;
    }
}