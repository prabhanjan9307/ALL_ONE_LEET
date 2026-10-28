class Solution {
    public int minCost(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        java.util.List<java.util.Set<Integer>>[] dp = new java.util.ArrayList[m];

        for (int i = 0; i < m; i++) {
            dp[i] = new java.util.ArrayList<>();
            for (int j = 0; j < n; j++) {
                dp[i].add(new java.util.HashSet<>());
            }
        }

        dp[0].get(0).add(grid[0][0]);

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (i == 0 && j == 0) {
                    continue;
                }

                if (i > 0) {
                    for (int x : dp[i - 1].get(j)) {
                        dp[i].get(j).add(x ^ grid[i][j]);
                    }
                }

                if (j > 0) {
                    for (int x : dp[i].get(j - 1)) {
                        dp[i].get(j).add(x ^ grid[i][j]);
                    }
                }
            }
        }

        int ans = Integer.MAX_VALUE;

        for (int x : dp[m - 1].get(n - 1)) {
            ans = Math.min(ans, x);
        }

        return ans;
    }
}