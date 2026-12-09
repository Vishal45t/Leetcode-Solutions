class Solution {
    public void setZeroes(int[][] matrix) {
        List<List<Integer>> ls = new ArrayList<>();

        for(int i = 0; i < matrix.length; i++){
            for(int j = 0; j < matrix[0].length; j++){
                if(matrix[i][j] == 0){
                    ls.add(new ArrayList<>(List.of(i, j)));
                }
            }
        }

        for(int i = 0; i < ls.size(); i++){
            int row = ls.get(i).get(0);
            int col = ls.get(i).get(1);

            for(int j = 0; j < matrix.length; j++){
                matrix[j][col] = 0;
            }

            for(int k = 0; k < matrix[0].length; k++){
                matrix[row][k] = 0;
            }
        }
    }
}