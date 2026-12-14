class Solution {
    public int countPyramids(int[][] grid) {
        int[][] reversedGrid = grid.clone();
        Collections.reverse(Arrays.asList(reversedGrid));

        // Count both upright and upside-down pyramids
        return countUpright(grid) + countUpright(reversedGrid);
    }

    private int countUpright(int[][] matrix) {
        int cols = matrix[0].length;
        int totalPyramids = 0;

        int[] prevRow = new int[cols];
        int[] currRow = new int[cols];

        for (int[] row : matrix) {
            currRow[0] = row[0];
            currRow[cols - 1] = row[cols - 1];

            for (int col = 1; col < cols - 1; col++) {
                // Find the limiting pyramid height from the 3 cells directly above
                int minSupportingHeight = Math.min(prevRow[col],
                        Math.min(prevRow[col - 1], prevRow[col + 1]));

                if (row[col] == 1) {
                    currRow[col] = minSupportingHeight + 1;
                    totalPyramids += minSupportingHeight;
                } else {
                    currRow[col] = 0;
                }
            }

            // Swap references
            int[] temp = prevRow;
            prevRow = currRow;
            currRow = temp;
        }

        return totalPyramids;
    }
}