class Solution {
    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        List<List<Integer>> list = new ArrayList<>();
        int raw = heights.length;
        int col = heights[0].length;

        boolean[][] pacific = new boolean[raw][col];
        boolean[][] atlantic = new boolean[raw][col];

        for (int i = 0; i < raw; i++) {
            dfs(heights, pacific, i, 0, heights[i][0]);
            dfs(heights, atlantic, i, col - 1, heights[i][col - 1]);
        }
        for (int i = 0; i < col; i++) {
            dfs(heights, pacific, 0, i, heights[0][i]);
            dfs(heights, atlantic, raw - 1, i, heights[raw - 1][i]);
        }
        for (int i = 0; i < raw; i++) {
            for (int j = 0; j < col; j++) {
                if (pacific[i][j] && atlantic[i][j]) list.add(List.of(i, j));
            }
        }
        return list;
    }


    public void dfs(int[][] heights, boolean[][] table, int raw, int col, int prev) {
        if (raw < 0 || col < 0 || raw >= heights.length || 
            col >= heights[0].length || table[raw][col] || heights[raw][col] < prev) return;
        
        table[raw][col] = true;

        dfs(heights, table, raw + 1, col, heights[raw][col]);
        dfs(heights, table, raw - 1, col, heights[raw][col]);
        dfs(heights, table, raw, col + 1, heights[raw][col]);
        dfs(heights, table, raw, col - 1, heights[raw][col]);

    }
}
