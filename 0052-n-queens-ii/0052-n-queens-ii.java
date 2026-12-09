class Solution {
    public int totalNQueens(int n) {


        int[] cols = new int[n];
        int[] diagonals1 = new int[2 * n];
        int[] diagonals2 = new int[2 * n];

        return solve(0, n, cols, diagonals1, diagonals2);
    }

    private int solve(int row, int n, int[] cols, int[] diagonals1, int[] diagonals2) {
        if (row == n) {
            return 1;
        }

        int count = 0;

        for (int col = 0; col < n; col++) {
            int d1 = row - col + n;
            int d2 = row + col;

            if (cols[col] == 0 && diagonals1[d1] == 0 && diagonals2[d2] == 0) {
                cols[col] = 1;
                diagonals1[d1] = 1;
                diagonals2[d2] = 1;

                count += solve(row + 1, n, cols, diagonals1, diagonals2);

                cols[col] = 0;
                diagonals1[d1] = 0;
                diagonals2[d2] = 0;
            }
        }

        return count;
    

        
    }
}