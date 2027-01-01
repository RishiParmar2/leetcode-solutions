
class Solution {
    public boolean isValidSudoku(char[][] board) {

        for (int i = 0; i < 9; i++) {
            HashSet<Character> set = new HashSet<>();

            for (int j = 0; j < 9; j++) {
                char ch = board[i][j];

                if (ch == '.') continue;

                if (set.contains(ch)) {
                    return false;
                }

                set.add(ch);
            }
        }

        for (int i = 0; i < 9; i++) {
            HashSet<Character> set = new HashSet<>();

            for (int j = 0; j < 9; j++) {
                char ch = board[j][i];

                if (ch == '.') continue;

                if (set.contains(ch)) {
                    return false;
                }

                set.add(ch);
            }
        }

        for (int row = 0; row < 9; row += 3) {
            for (int col = 0; col < 9; col += 3) {

                HashSet<Character> set = new HashSet<>();

                for (int i = 0; i < 3; i++) {
                    for (int j = 0; j < 3; j++) {

                        char ch = board[row + i][col + j];

                        if (ch == '.') continue;

                        if (set.contains(ch)) {
                            return false;
                        }

                        set.add(ch);
                    }
                }
            }
        }

        return true;
    }
}
