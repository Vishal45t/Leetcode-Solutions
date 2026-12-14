class Solution {
    public int findCenter(int[][] edges) {
        Map<Integer, List<Integer>> mp = new HashMap<>();

        for(int[] ar : edges){
            int src = ar[0];
            int dest = ar[1];

            if(mp.containsKey(src)){
                mp.get(src).add(dest);
            }else{
                mp.put(src, new ArrayList<>());
                mp.get(src).add(dest);
            }

            if(mp.containsKey(dest)){
                mp.get(dest).add(src);
            }else{
                mp.put(dest, new ArrayList<>());
                mp.get(dest).add(src);
            }
        }

        int nodes = mp.size();

        Set<Integer> st = mp.keySet();

        for(int k : st){
            if(mp.get(k).size() == nodes-1){
                return k;
            }
        }
        return -1;
    }
}