class Solution {

    public static void solveSudoku(char[][] board) {
        solver(board);

        for(int i = 0; i < 9; i++) {
            for(int j = 0; j < 9; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static boolean solver(char[][] board) {

        for(int i = 0; i < 9; i++) {
            for(int j = 0; j < 9; j++) {

                if(board[i][j] == '.') {

                    for(char ch = '1'; ch <= '9'; ch++) {

                        if(isValid(board, i, j, ch)) {

                            board[i][j] = ch;

                            if(solver(board))
                                return true;

                            board[i][j] = '.'; 
                        }
                    }

                    return false;
                }
            }
        }

        return true; 
    }

    public static boolean isValid(char[][] board, int row, int col, char ch) {

        for(int j = 0; j < 9; j++) {
            if(board[row][j] == ch)
                return false;
        }
        for(int i = 0; i < 9; i++) {
            if(board[i][col] == ch)
                return false;
        }
        int startRow = row - row % 3;
        int startCol = col - col % 3;

        for(int i = startRow; i < startRow + 3; i++) {
            for(int j = startCol; j < startCol + 3; j++) {
                if(board[i][j] == ch)
                    return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {

        char[][] arr = {
            {'5','3','.','.','7','.','.','.','.'},
            {'6','.','.','1','9','5','.','.','.'},
            {'.','9','8','.','.','.','.','6','.'},
            {'8','.','.','.','6','.','.','.','3'},
            {'4','.','.','8','.','3','.','.','1'},
            {'7','.','.','.','2','.','.','.','6'},
            {'.','6','.','.','.','.','2','8','.'},
            {'.','.','.','4','1','9','.','.','5'},
            {'.','.','.','.','8','.','.','7','9'}
        };

        solveSudoku(arr);
    }
}