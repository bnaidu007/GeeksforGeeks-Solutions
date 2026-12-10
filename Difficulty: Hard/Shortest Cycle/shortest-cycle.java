import java.util.*;

class Solution {
    public int shortCycle(ArrayList<ArrayList<Integer>> adj) {
        int V = adj.size();
        int ans = Integer.MAX_VALUE;

        for (int start = 0; start < V; start++) {
            int[] dist = new int[V];
            int[] parent = new int[V];
            Arrays.fill(dist, -1);
            Arrays.fill(parent, -1);

            Queue<Integer> queue = new ArrayDeque<>();
            dist[start] = 0;
            queue.offer(start);

            while (!queue.isEmpty()) {
                int u = queue.poll();

                // Any cycle found via u will have length at least 2 * dist[u] + 1
                if (2 * dist[u] + 1 >= ans) {
                    break;
                }

                for (int v : adj.get(u)) {
                    if (dist[v] == -1) {
                        dist[v] = dist[u] + 1;
                        parent[v] = u;
                        queue.offer(v);
                    } else if (v != parent[u]) {
                        ans = Math.min(ans, dist[u] + dist[v] + 1);
                    }
                }
            }
        }

        return (ans == Integer.MAX_VALUE) ? -1 : ans;
    }
}