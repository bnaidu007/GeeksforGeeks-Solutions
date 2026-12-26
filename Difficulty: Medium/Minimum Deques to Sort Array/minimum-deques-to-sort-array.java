import java.util.*;

class Solution {
    public int minDeques(int[] arr) {
        int n = arr.length;
        int[][] pairs = new int[n][2];

        for (int i = 0; i < n; i++) {
            pairs[i][0] = arr[i];
            pairs[i][1] = i;
        }

        // Sort by element value ascending (all elements are distinct)
        Arrays.sort(pairs, (a, b) -> Integer.compare(a[0], b[0]));

        int deques = 1;
        int dir = -1; // -1 for decreasing indices, 1 for increasing indices

        for (int i = 1; i < n; i++) {
            int prevIdx = pairs[i - 1][1];
            int currIdx = pairs[i][1];

            if (dir == -1) {
                if (currIdx > prevIdx) {
                    dir = 1; // Reached the minimum index; switch to increasing
                }
            } else {
                if (currIdx < prevIdx) {
                    deques++; // Cannot extend V-shape; start a new deque
                    dir = -1;
                }
            }
        }

        return deques;
    }
}
