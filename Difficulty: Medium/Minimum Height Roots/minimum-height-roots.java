import java.util.*;

class Solution {
    public ArrayList<Integer> minHeightRoot(ArrayList<ArrayList<Integer>> adj) {
        int V = adj.size();
        ArrayList<Integer> result = new ArrayList<>();

        // Edge case: single node tree
        if (V == 1) {
            result.add(0);
            return result;
        }

        int[] degree = new int[V];
        Queue<Integer> leaves = new LinkedList<>();

        // Calculate initial degrees and enqueue leaf nodes
        for (int i = 0; i < V; i++) {
            degree[i] = adj.get(i).size();
            if (degree[i] == 1) {
                leaves.offer(i);
            }
        }

        int remainingNodes = V;

        // Trim leaves layer by layer until 1 or 2 center nodes remain
        while (remainingNodes > 2) {
            int leafCount = leaves.size();
            remainingNodes -= leafCount;

            for (int i = 0; i < leafCount; i++) {
                int leaf = leaves.poll();
                for (int neighbor : adj.get(leaf)) {
                    degree[neighbor]--;
                    if (degree[neighbor] == 1) {
                        leaves.offer(neighbor);
                    }
                }
            }
        }

        // Collect the remaining center node(s)
        while (!leaves.isEmpty()) {
            result.add(leaves.poll());
        }

        return result;
    }
}