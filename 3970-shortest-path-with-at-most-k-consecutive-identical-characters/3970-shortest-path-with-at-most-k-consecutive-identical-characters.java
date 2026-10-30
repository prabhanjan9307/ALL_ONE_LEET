
import java.util.*;

class Solution {
    public int shortestPath(int n, int[][] edges, String labels, int k) {

        List<int[]>[] graph = new ArrayList[n];

        for (int i = 0; i < n; i++) {
            graph[i] = new ArrayList<>();
        }

        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            int w = edge[2];

            graph[u].add(new int[]{v, w});
        }

        long[][] dist = new long[n][k + 1];

        for (int i = 0; i < n; i++) {
            Arrays.fill(dist[i], Long.MAX_VALUE);
        }

        PriorityQueue<long[]> pq = new PriorityQueue<>(
            (a, b) -> Long.compare(a[0], b[0])
        );

        if (k < 1) return -1;

        dist[0][1] = 0;
        pq.offer(new long[]{0, 0, 1});

        while (!pq.isEmpty()) {

            long[] curr = pq.poll();

            long cost = curr[0];
            int u = (int) curr[1];
            int streak = (int) curr[2];

            if (cost != dist[u][streak]) {
                continue;
            }

            if (u == n - 1) {
                return (int) cost;
            }

            for (int[] next : graph[u]) {

                int v = next[0];
                int w = next[1];

                int newStreak;

                if (labels.charAt(u) == labels.charAt(v)) {
                    newStreak = streak + 1;
                } else {
                    newStreak = 1;
                }

                if (newStreak > k) {
                    continue;
                }

                long newCost = cost + w;

                if (newCost < dist[v][newStreak]) {

                    dist[v][newStreak] = newCost;

                    pq.offer(new long[]{
                        newCost, v, newStreak
                    });
                }
            }
        }

        return -1;
    }
}
