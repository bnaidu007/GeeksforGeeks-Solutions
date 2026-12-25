class Solution {
    public int findNthTerm(int n, int[] arr) {
        final long MOD = 1000000007L;
        int k = arr.length;

        // Circular buffer to store the sliding window of size k
        long[] dq = new long[k];
        for (int i = 0; i < k; i++) {
            dq[i] = arr[i] % MOD;
        }

        int front = 0; // Points to the oldest element in the window
        int old = 0;   // Count of remaining precomputed suffix products
        long pre = 1L; // Running product of newly added terms

        for (int i = k; i <= n; i++) {
            // Rebuild suffix products in-place when old entries are exhausted
            if (old == 0) {
                for (int j = k - 2; j >= 0; j--) {
                    int curr = (front + j) % k;
                    int next = (front + j + 1) % k;
                    dq[curr] = (dq[curr] * dq[next]) % MOD;
                }
                old = k;
                pre = 1L;
            }

            // Current term = (product of remaining old terms) * (product of new terms)
            long term = (dq[front] * pre) % MOD;

            // Overwrite the oldest entry with the new term and advance front
            dq[front] = term;
            front = (front + 1) % k;
            old--;

            // Update the prefix product for subsequent steps
            pre = (pre * term) % MOD;
        }

        // Return the most recently inserted term at index n
        return (int) dq[(front + k - 1) % k];
    }
}
