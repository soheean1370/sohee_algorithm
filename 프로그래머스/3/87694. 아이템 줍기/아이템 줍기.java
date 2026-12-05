import java.util.*;

class Solution {
    public int solution(int[][] rectangle, int characterX, int characterY, int itemX, int itemY) {
        int[][] map = new int[102][102];

        // 1) 직사각형 내부와 테두리를 모두 1로 채운다
        for (int[] r : rectangle) {
            for (int x = r[0] * 2; x <= r[2] * 2; x++)
                for (int y = r[1] * 2; y <= r[3] * 2; y++)
                    map[x][y] = 1;
        }
        // 2) 각 직사각형의 테두리를 뺀 내부만 0으로 지운다
        for (int[] r : rectangle) {
            for (int x = r[0] * 2 + 1; x < r[2] * 2; x++)
                for (int y = r[1] * 2 + 1; y < r[3] * 2; y++)
                    map[x][y] = 0;
        }

        // 3) BFS로 테두리를 따라 이동
        int[] dx = {1, -1, 0, 0};
        int[] dy = {0, 0, 1, -1};
        int[][] dist = new int[102][102];
        Queue<int[]> q = new LinkedList<>();
        q.add(new int[]{characterX * 2, characterY * 2});
        dist[characterX * 2][characterY * 2] = 1;

        while (!q.isEmpty()) {
            int[] cur = q.poll();
            if (cur[0] == itemX * 2 && cur[1] == itemY * 2) {
                return (dist[cur[0]][cur[1]] - 1) / 2;
            }
            for (int d = 0; d < 4; d++) {
                int nx = cur[0] + dx[d], ny = cur[1] + dy[d];
                if (map[nx][ny] == 1 && dist[nx][ny] == 0) {
                    dist[nx][ny] = dist[cur[0]][cur[1]] + 1;
                    q.add(new int[]{nx, ny});
                }
            }
        }
        return 0;
    }
}