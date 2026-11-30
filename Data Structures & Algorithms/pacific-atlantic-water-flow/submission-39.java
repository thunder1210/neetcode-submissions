class Solution {
    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        int rows = heights.length;
        int cols = heights[0].length;

        boolean[][] pacific = new boolean[rows][cols];
        boolean[][] atlantic = new boolean[rows][cols];

        for (int j = 0; j < cols; j++) {
            dfs(heights, pacific, 0, j, heights[0][j]);
        }

        for (int i = 0; i < rows; i++) {
            dfs(heights, pacific, i, 0, heights[i][0]);
        }
        for (int j = 0; j < cols; j++) {
            dfs(heights, atlantic, rows - 1, j, heights[rows - 1][j]);
        }

        for (int i = 0; i < rows; i++) {
            dfs(heights, atlantic, i, cols - 1, heights[i][cols - 1]);
        }
        List<List<Integer>> result = new ArrayList<>();

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (pacific[i][j] && atlantic[i][j]) {
                    result.add(Arrays.asList(i, j));
                }
            }
        }

        return result;
    }

    private void dfs(int[][] heights, boolean[][] searchType, int raw, int column, int prevHeight) {
        if (raw < 0 || column < 0 || raw >= heights.length || column >= heights[0].length
            || searchType[raw][column] || heights[raw][column] < prevHeight) {
            return;
        }

        searchType[raw][column] = true;

        int currentHeight = heights[raw][column];

        dfs(heights, searchType, raw + 1, column, currentHeight);
        dfs(heights, searchType, raw - 1, column, currentHeight);
        dfs(heights, searchType, raw, column + 1, currentHeight);
        dfs(heights, searchType, raw, column - 1, currentHeight);
    }
}
