import java.util.HashMap;

class Solution {
    public int minSubsets(int[] arr) {
        HashMap<Integer, Integer> freqMap = new HashMap<>();
        int maxFreq = 0;

        for (int num : arr) {
            int currentFreq = freqMap.getOrDefault(num, 0) + 1;
            freqMap.put(num, currentFreq);
            maxFreq = Math.max(maxFreq, currentFreq);
        }

        return maxFreq;
    }
}
