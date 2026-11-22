class Solution {
    public boolean solution(int[][] key, int[][] lock) {
        int m = key.length, n = lock.length;

        for (int rot = 0; rot < 4; rot++) {
            key = rotate(key);

            for (int x = 0; x <= n * 2; x++) {
                for (int y = 0; y <= n * 2; y++) {
                    // 1. 큰 판 만들고 가운데에 자물쇠 놓기
                    int[][] board = new int[n * 3][n * 3];
                    for (int i = 0; i < n; i++)
                        for (int j = 0; j < n; j++)
                            board[i + n][j + n] = lock[i][j];

                    // 2. (x, y)에 열쇠 더하기
                    for (int i = 0; i < m; i++)
                        for (int j = 0; j < m; j++)
                            board[x + i][y + j] += key[i][j];

                    // 3. 가운데가 전부 1인지 확인
                    if (check(board, n)) return true;
                }
            }
        }
        return false;
    }

    // 가운데 n×n이 전부 1이면 열림
    boolean check(int[][] board, int n) {
        for (int i = n; i < n * 2; i++)
            for (int j = n; j < n * 2; j++)
                if (board[i][j] != 1) return false;
        return true;
    }

    // 시계 방향 90도 회전
    int[][] rotate(int[][] a) {
        int m = a.length;
        int[][] r = new int[m][m];
        for (int i = 0; i < m; i++)
            for (int j = 0; j < m; j++)
                r[j][m - 1 - i] = a[i][j];
        return r;
    }
}