import java.util.*;

class Solution {
    public ArrayList<Integer> largestPermutation(int[] arr) {
        Deque<Integer> dq = new ArrayDeque<>();

        // Insert the first element into the deque
        dq.addLast(arr[0]);

        // Process remaining elements from left to right
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] >= dq.peekFirst()) {
                dq.addFirst(arr[i]);
            } else {
                dq.addLast(arr[i]);
            }
        }

        return new ArrayList<>(dq);
    }
}
