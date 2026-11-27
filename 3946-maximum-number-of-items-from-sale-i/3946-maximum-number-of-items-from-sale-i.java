class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length;

        int minPrice = Integer.MAX_VALUE;
        for (int[] it : items) {
            minPrice = Math.min(minPrice, it[1]);
        }

        // dp[i][b] = max copies using the first i items (first copies only), cost <= b
        long[][] dp = new long[n + 1][budget + 1];

        for (int i = 1; i <= n; i++) {
            int factor = items[i - 1][0];
            int price = items[i - 1][1];

            int free = 0;
            for (int j = 0; j < n; j++) {
                if (j != i - 1 && items[j][0] % factor == 0) {
                    free++;
                }
            }
            long value = 1 + free;

            for (int b = 0; b <= budget; b++) {
                dp[i][b] = dp[i - 1][b];                       
                if (b >= price) {                              
                    dp[i][b] = Math.max(dp[i][b], dp[i - 1][b - price] + value);
                }
            }
        }

        long ans = 0;
        for (int b = 0; b <= budget; b++) {
            ans = Math.max(ans, dp[n][b] + (budget - b) / minPrice);
        }

        return (int) ans;
    }
}