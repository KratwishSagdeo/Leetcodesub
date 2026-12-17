class Solution {
    private static final int OFFSET = 1000;
    private static final int RANGE = 2001; // covers -1000 to +1000 inclusive

    public int findTheDistanceValue(int[] arr1, int[] arr2, int d) {
        int[] freq = new int[RANGE];
        for (int num : arr2) {
            freq[num + OFFSET]++;
        }

        // Prefix sum: pref[i] = count of elements in arr2 with mapped value < i
        int[] pref = new int[RANGE + 1];
        for (int i = 0; i < RANGE; i++) {
            pref[i + 1] = pref[i] + freq[i];
        }

        int farCount = 0;
        for (int x : arr1) {
            int lowVal = Math.max(-OFFSET, x - d);
            int highVal = Math.min(OFFSET, x + d);

            if (lowVal > highVal) {
                farCount++;
                continue;
            }

            int leftIdx = lowVal + OFFSET;
            int rightIdx = highVal + OFFSET;

            int matchesInRange = pref[rightIdx + 1] - pref[leftIdx];
            if (matchesInRange == 0) {
                farCount++;
            }
        }

        return farCount;
    }
}