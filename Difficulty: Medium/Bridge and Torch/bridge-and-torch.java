import java.util.Arrays;

class Solution {
    public long minTime(int[] times) {
        int n = times.length;
        Arrays.sort(times);

        long totalTime = 0;
        int i = n - 1;

        // Process the two slowest remaining people at a time while at least 4 remain
        while (i >= 3) {
            long strategy1 = (long) times[0] + 2L * times[1] + times[i];
            long strategy2 = 2L * times[0] + times[i - 1] + times[i];
            totalTime += Math.min(strategy1, strategy2);
            i -= 2;
        }

        // Handle the remaining 1, 2, or 3 people
        if (i == 2) {
            totalTime += (long) times[0] + times[1] + times[2];
        } else if (i == 1) {
            totalTime += times[1];
        } else if (i == 0) {
            totalTime += times[0];
        }

        return totalTime;
    }
}
