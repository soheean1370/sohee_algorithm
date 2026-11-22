class Solution {
    public int[] solution(int n) {
        int[][] tri = new int[n][n];
        int[] dr = {1, 0, -1};
        int[] dc = {0, 1, -1};
        int r = -1, c = 0, num = 1;
        for (int step = 0; step < n; step++) {
            int d = step % 3;
            for (int k = 0; k < n - step; k++) {
                r += dr[d];
                c += dc[d];
                tri[r][c] = num++;
            }
        }
        int[] answer = new int[n * (n + 1) / 2];
        int idx = 0;
        for (int i = 0; i < n; i++)
            for (int j = 0; j <= i; j++)
                answer[idx++] = tri[i][j];
        return answer;
    }
}