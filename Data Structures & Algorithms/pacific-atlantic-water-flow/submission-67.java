class Solution {

    private List<List<Integer>> list;

    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        list = new ArrayList<>();

        int raw = heights.length;
        int column = heights[0].length;

        boolean[][] pacific = new boolean[raw][column];
        boolean[][] atlantic = new boolean[raw][column];

        // pacific Ocean
        for (int i = 0; i < column; i++) {
            dfs(heights, heights[0][i], pacific, 0, i);
        }
        for (int i = 0; i < raw; i++) {
            dfs(heights, heights[i][0], pacific, i, 0);
        }

        // atlantic Ocean
        for (int i = 0; i < column; i++) {
            dfs(heights, heights[raw - 1][i], atlantic, raw - 1, i);
        }
        for (int i = 0; i < raw; i++) {
            dfs(heights, heights[i][column - 1], atlantic, i, column - 1);
        }

        for (int i = 0; i < raw; i++) {
            for (int j = 0; j < column; j++) {
                if (pacific[i][j] && atlantic[i][j]) {
                    list.add(List.of(i , j));
                }
            }   
        }
        return list;
    }

    public void dfs(int[][] heights, int prev, boolean[][] table, int raw, int column) {
        if (raw < 0 || column < 0 || raw >= heights.length || column >= heights[0].length
                || heights[raw][column] < prev || table[raw][column]) return;

        table[raw][column] = true;

        dfs(heights, heights[raw][column], table, raw + 1, column);
        dfs(heights, heights[raw][column], table, raw - 1, column);
        dfs(heights, heights[raw][column], table, raw, column + 1);
        dfs(heights, heights[raw][column], table, raw, column - 1);
    }
}