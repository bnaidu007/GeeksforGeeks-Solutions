import java.util.*;

class Solution {
    public ArrayList<Integer> rotation(int n) {
        int[] bit = new int[n + 1];

        // Initialize Fenwick Tree: every slot is initially empty (value 1)
        for (int i = 1; i <= n; i++) {
            bit[i] += 1;
            int parent = i + (i & -i);
            if (parent <= n) {
                bit[parent] += bit[i];
            }
        }

        int[] ans = new int[n];
        int rem = n;
        int currentEmptyBefore = 0; // Empty slots strictly before current pointer

        // Highest power of 2 <= n for Binary Lifting
        int maxBit = Integer.highestOneBit(n);

        for (int k = 1; k <= n; k++) {
            // Find the 1-based rank among remaining empty slots
            int targetRank = (int) (((long) currentEmptyBefore + k) % rem) + 1;

            // Binary Lifting to find the index with prefix sum == targetRank in O(log n)
            int idx = 0;
            int sum = 0;
            for (int step = maxBit; step > 0; step >>= 1) {
                if (idx + step <= n && sum + bit[idx + step] < targetRank) {
                    idx += step;
                    sum += bit[idx];
                }
            }
            int chosenIndex = idx + 1; // 1-based index

            // Place card k
            ans[chosenIndex - 1] = k;

            // Mark chosenIndex as occupied (-1) in Fenwick Tree
            for (int i = chosenIndex; i <= n; i += i & -i) {
                bit[i] -= 1;
            }

            // Next search starts right after chosenIndex
            currentEmptyBefore = targetRank - 1;
            rem--;
        }

        ArrayList<Integer> res = new ArrayList<>(n);
        for (int val : ans) {
            res.add(val);
        }
        return res;
    }
}
