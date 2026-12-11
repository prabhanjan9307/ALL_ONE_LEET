class Solution {
    public int totalNQueens(int n) {
        int[][] q = new int[n][n];
        return queen(q, 0, n);
    }

    public boolean isSafe(int[][] board, int row, int col, int n) {
        for (int j = 0; j < col; j++)
            if (board[row][j] == 1) return false;

        for (int i = row, j = col; i >= 0 && j >= 0; i--, j--)
            if (board[i][j] == 1) return false;

        for (int i = row, j = col; i < n && j >= 0; i++, j--)
            if (board[i][j] == 1) return false;

        return true;
    }

    public int queen(int[][] q, int col, int n) {
        if (col == n) return 1;          
        int count = 0;
        for (int i = 0; i < n; i++) {    
            if (isSafe(q, i, col, n)) {
                q[i][col] = 1;           
                count += queen(q, col + 1, n);
                q[i][col] = 0;           
            }
        }
        return count;
    }
}