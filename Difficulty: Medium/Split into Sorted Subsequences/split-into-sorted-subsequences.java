import java.util.*;

class Solution {
    public int minDecreasingSub(ArrayList<Integer> arr) {
        int n = arr.size();
        int[] tails = new int[n];
        int size = 0;

        for (int x : arr) {
            // Binary search for the first element in tails strictly greater than x
            int left = 0, right = size;
            while (left < right) {
                int mid = left + (right - left) / 2;
                if (tails[mid] <= x) {
                    left = mid + 1;
                } else {
                    right = mid;
                }
            }

            // Update the found tail or start a new subsequence
            tails[left] = x;
            if (left == size) {
                size++;
            }
        }

        return size;
    }
}
