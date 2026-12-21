import java.util.ArrayList;

class Solution {
    public ArrayList<Integer> decodeArray(int[] presum) {
        int n = presum.length;
        ArrayList<Integer> arr = new ArrayList<>(n);
        arr.add(presum[0]);
        for (int i = 1; i < n; i++) {
            arr.add(presum[i] - presum[i - 1]);
        }
        return arr;
    }
}
