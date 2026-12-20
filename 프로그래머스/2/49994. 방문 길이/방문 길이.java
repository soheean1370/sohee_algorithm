import java.util.*;

class Solution {
    public int solution(String dirs) {
        Set<String> visited = new HashSet<>();
        int x = 0, y = 0;
        for (char c : dirs.toCharArray()) {
            int nx = x, ny = y;
            if (c == 'U') ny++;
            else if (c == 'D') ny--;
            else if (c == 'R') nx++;
            else nx--;
            if (nx < -5 || nx > 5 || ny < -5 || ny > 5) continue;
            visited.add(x + "," + y + "," + nx + "," + ny);
            visited.add(nx + "," + ny + "," + x + "," + y);
            x = nx; y = ny;
        }
        return visited.size() / 2;
    }
}