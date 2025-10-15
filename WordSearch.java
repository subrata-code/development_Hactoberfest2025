public class WordSearch {

    public static boolean exist(char[][] board, String word) {
        int rows = board.length;
        int cols = board[0].length;

        // Check each cell as starting point
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (dfs(board, word, 0, i, j))
                    return true;
            }
        }
        return false;
    }

    // Depth-First Search (DFS) helper
    private static boolean dfs(char[][] board, String word, int index, int row, int col) {
        // Word found completely
        if (index == word.length()) return true;

        // Boundary and mismatch conditions
        if (row < 0 || col < 0 || row >= board.length || col >= board[0].length || 
            board[row][col] != word.charAt(index))
            return false;

        // Mark the cell as visited
        char temp = board[row][col];
        board[row][col] = '#'; // placeholder for visited

        // Explore in all 4 directions
        boolean found = dfs(board, word, index + 1, row + 1, col) ||
                        dfs(board, word, index + 1, row - 1, col) ||
                        dfs(board, word, index + 1, row, col + 1) ||
                        dfs(board, word, index + 1, row, col - 1);

        // Backtrack (restore cell)
        board[row][col] = temp;

        return found;
    }

    // Driver Code
    public static void main(String[] args) {
        char[][] board = {
            {'A', 'B', 'C', 'E'},
            {'S', 'F', 'C', 'S'},
            {'A', 'D', 'E', 'E'}
        };
        String word = "ABCCED";

        boolean exists = exist(board, word);
        System.out.println("Word \"" + word + "\" exists in grid: " + exists);
    }
}
