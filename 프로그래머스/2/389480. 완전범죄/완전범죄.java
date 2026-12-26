import java.util.*;

class Solution {
    public int solution(int[][] info, int n, int m) {
        int INF = 1000;

        // dp[j] = B 흔적이 j일 때 A 흔적의 최솟값
        int[] dp = new int[m];
        Arrays.fill(dp, INF);
        dp[0] = 0;

        for (int[] item : info) {
            int[] next = new int[m];
            Arrays.fill(next, INF);

            for (int j = 0; j < m; j++) {
                // A가 훔치는 경우
                next[j] = dp[j] + item[0];

                // B가 훔치는 경우
                if (j >= item[1]) {
                    next[j] = Math.min(next[j], dp[j - item[1]]);
                }
            }

            dp = next;
        }

        int answer = INF;
        for (int a : dp) {
            answer = Math.min(answer, a);
        }

        // A 흔적이 n 이상이면 잡힘
        return answer < n ? answer : -1;
    }
}