import java.util.*;

class Solution {
    int n;
    int[][] map;

    public int solution(int[][] board) {
        n = board.length;
        map = new int[n + 2][n + 2];
        for (int[] row : map) Arrays.fill(row, 1);
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                map[i + 1][j + 1] = board[i][j];

        boolean[][][] visited = new boolean[n + 2][n + 2][2];
        Queue<int[]> q = new LinkedList<>();
        q.add(new int[]{1, 1, 0, 0}); // r, c, dir, time
        visited[1][1][0] = true;

        while (!q.isEmpty()) {
            int[] cur = q.poll();
            int r = cur[0], c = cur[1], d = cur[2], t = cur[3];
            if ((d == 0 && r == n && c + 1 == n) || (d == 1 && r + 1 == n && c == n)) return t;

            for (int[] next : nextStates(r, c, d)) {
                if (!visited[next[0]][next[1]][next[2]]) {
                    visited[next[0]][next[1]][next[2]] = true;
                    q.add(new int[]{next[0], next[1], next[2], t + 1});
                }
            }
        }
        return -1;
    }

    private List<int[]> nextStates(int r, int c, int d) {
        List<int[]> res = new ArrayList<>();
        int[] dr = {-1, 1, 0, 0};
        int[] dc = {0, 0, -1, 1};

        // 평행 이동
        for (int k = 0; k < 4; k++) {
            int nr = r + dr[k], nc = c + dc[k];
            int r2 = d == 0 ? nr : nr + 1;
            int c2 = d == 0 ? nc + 1 : nc;
            if (map[nr][nc] == 0 && map[r2][c2] == 0) res.add(new int[]{nr, nc, d});
        }

        // 회전
        if (d == 0) { // 가로 -> 세로
            for (int k = -1; k <= 1; k += 2) {
                if (map[r + k][c] == 0 && map[r + k][c + 1] == 0) {
                    int top = Math.min(r, r + k);
                    res.add(new int[]{top, c, 1});
                    res.add(new int[]{top, c + 1, 1});
                }
            }
        } else { // 세로 -> 가로
            for (int k = -1; k <= 1; k += 2) {
                if (map[r][c + k] == 0 && map[r + 1][c + k] == 0) {
                    int left = Math.min(c, c + k);
                    res.add(new int[]{r, left, 0});
                    res.add(new int[]{r + 1, left, 0});
                }
            }
        }
        return res;
    }
}