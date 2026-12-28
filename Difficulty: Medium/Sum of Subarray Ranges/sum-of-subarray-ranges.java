import java.util.ArrayDeque;
import java.util.Deque;

class Solution {
    public int subarrayRanges(int[] arr) {
        int n = arr.length;
        long totalSum = 0;
        Deque<Integer> stack = new ArrayDeque<>();

        // 1. Add contribution of each element as the MAXIMUM of subarrays
        for (int i = 0; i <= n; i++) {
            while (!stack.isEmpty() && (i == n || arr[stack.peek()] <= arr[i])) {
                int mid = stack.pop();
                int left = stack.isEmpty() ? -1 : stack.peek();
                int right = i;

                long count = (long) (mid - left) * (right - mid);
                totalSum += (long) arr[mid] * count;
            }
            stack.push(i);
        }

        stack.clear();

        // 2. Subtract contribution of each element as the MINIMUM of subarrays
        for (int i = 0; i <= n; i++) {
            while (!stack.isEmpty() && (i == n || arr[stack.peek()] >= arr[i])) {
                int mid = stack.pop();
                int left = stack.isEmpty() ? -1 : stack.peek();
                int right = i;

                long count = (long) (mid - left) * (right - mid);
                totalSum -= (long) arr[mid] * count;
            }
            stack.push(i);
        }

        return (int) totalSum;
    }
}
