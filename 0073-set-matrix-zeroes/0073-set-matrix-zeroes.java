class Solution {
    public void setZeroes(int[][] matrix) {
        int rows = matrix.length;
        int cols = matrix[0].length;
        ArrayList<Integer> r = new ArrayList<>();
        ArrayList<Integer> c = new ArrayList<>();

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (matrix[i][j] == 0) {
                    r.add(i);
                    c.add(j);
                }
            }
        }

        for (int i = 0; i < r.size(); i++) {

            int row = r.get(i);

            for (int j = 0; j < cols; j++) {
                matrix[row][j] = 0;
            }
        }

        // Step 3: Set corresponding columns to zero
        for (int i = 0; i < c.size(); i++) {

            int col = c.get(i);

            for (int j = 0; j < rows; j++) {
                matrix[j][col] = 0;
            }
        }
    }
}