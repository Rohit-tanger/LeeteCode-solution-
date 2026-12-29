class Solution {
    public boolean exist(char[][] board, String word) {
       
        int m = board.length;
        int n = board[0].length;

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {

                if (board[i][j] == word.charAt(0)) {
                    if (solve(board, word, i, j, 0)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
    public static boolean solve( char[][] board , String word ,int r,int c, int idx){

        if(idx ==word.length()){ // base case
            return true ;
        }
        // boundary check
        if(r <0 ||  c<0 || r >= board.length ||  c >=board[0].length) return false;

     // mismatch hone pr false turant
        if(board[r][c]!= word.charAt(idx)) return false;
       // Mark current cell as visited
        char temp = board[r][c];
        board[r][c] = '#';

        // Explore all four directions
        boolean found =
            solve(board, word, r - 1, c, idx + 1) ||
            solve(board, word, r + 1, c, idx + 1) ||
            solve(board, word, r, c - 1, idx + 1) ||
            solve(board, word, r, c + 1, idx + 1);

        // Backtrack: restore original character
        board[r][c] = temp;

        return found;
    }
}