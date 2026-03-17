public class WeightedMaze {

    public static int minExitWeight(int[][] grid) {

        int m = grid.length;
        int n = grid[0].length;

        int[][] dp = new int[m][n];

        dp[0][0] = Math.max(1, grid[0][0]);

        // first row
        for(int j = 1; j < n; j++) {
            dp[0][j] = Math.max(dp[0][j-1], grid[0][j]);
        }

        // first column
        for(int i = 1; i < m; i++) {
            dp[i][0] = Math.max(dp[i-1][0], grid[i][0]);
        }

        for(int i = 1; i < m; i++) {
            for(int j = 1; j < n; j++) {

                int fromTop = Math.max(dp[i-1][j], grid[i][j]);
                int fromLeft = Math.max(dp[i][j-1], grid[i][j]);

                dp[i][j] = Math.min(fromTop, fromLeft);
            }
        }

        return dp[m-1][n-1];
    }

    public static void main(String[] args) {

        int[][] maze = {
            {5, 7, 8},
            {6, 22, 9},
            {4, 3, 2}
        };

        System.out.println("Minimum exit weight = " + minExitWeight(maze));
    }
}