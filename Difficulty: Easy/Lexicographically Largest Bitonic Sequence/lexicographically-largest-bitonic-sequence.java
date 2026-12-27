class Solution {
    public int[] bitonicArray(int n, int l, int r) {
        // Maximum possible length of a bitonic sequence in [l, r] is 2*(r - l) + 1
        if (n > 2L * (r - l) + 1) {
            return new int[]{-1};
        }

        int[] res = new int[n];
        int idx = 0;

        // Number of elements in the decreasing half (including peak r)
        // Must leave at least 1 element before the peak
        int decCount = Math.min(n - 1, r - l + 1);
        int incCount = n - decCount;

        // Build the strictly increasing prefix ending at r - 1
        for (int val = r - incCount; val <= r - 1; val++) {
            res[idx++] = val;
        }

        // Build the strictly decreasing suffix starting at peak r
        for (int i = 0; i < decCount; i++) {
            res[idx++] = r - i;
        }

        return res;
    }
}
