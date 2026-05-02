import java.util.Scanner;

public class WordSearchBacktracking {

    public static boolean pathFound(char[][] board,int i,int j,String word,int index){
         // ✅ If all characters matched
        if (index == word.length()) {
            return true;
        }

        // ❌ Boundary + mismatch check
        if (i < 0 || j < 0 || i >= board.length || j >= board[0].length
                || board[i][j] != word.charAt(index)) {
            return false;
        }

        // 🔒 Mark visited
        char temp = board[i][j];
        board[i][j] = '#';

        // 🔁 Explore 4 directions (down, up, right, left)
        boolean found = pathFound(board, i + 1, j, word, index + 1) || // down
                        pathFound(board, i - 1, j, word, index + 1) || // up
                        pathFound(board, i, j + 1, word, index + 1) || // right
                        pathFound(board, i, j - 1, word, index + 1);   // left

        // 🔙 Backtrack (restore)
        board[i][j] = temp;

        return found;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char[][] board = {
                { 'A', 'B', 'C', 'E' },
                { 'S', 'F', 'C', 'S' },
                { 'A', 'D', 'E', 'E' }
        };
        System.out.println("Enter ur Word: ");
        String word = sc.next();
        char startingLetter = word.trim().charAt(0);
        int row = board.length;
        int cal = board[0].length;
        boolean isFound = false;
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < cal; j++) {
                char newLetter = board[i][j];
                if (newLetter == startingLetter) {
                    isFound = pathFound(board, i, j, word, 0);
                }
            }

        }
        System.out.println(isFound);
    }
}
