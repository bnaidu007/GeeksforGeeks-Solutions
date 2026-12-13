import java.util.ArrayList;

class Solution {
    public int longestCycle(ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size();
        int[] visitedTime = new int[n];
        int maxCycle = -1;
        int time = 1;

        for (int i = 0; i < n; i++) {
            if (visitedTime[i] != 0) {
                continue;
            }

            int startTime = time;
            int curr = i;

            // Follow the unique outgoing edge path
            while (curr != -1 && visitedTime[curr] == 0) {
                visitedTime[curr] = time++;
                if (adj.get(curr).isEmpty()) {
                    curr = -1;
                } else {
                    curr = adj.get(curr).get(0);
                }
            }

            // If we hit a node visited in THIS traversal, a cycle was found
            if (curr != -1 && visitedTime[curr] >= startTime) {
                maxCycle = Math.max(maxCycle, time - visitedTime[curr]);
            }
        }

        return maxCycle;
    }
}