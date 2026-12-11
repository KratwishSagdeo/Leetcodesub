class Solution {
    public int findPoisonedDuration(int[] timeSeries, int duration) {
        int totalsec = 0;
        if (duration == 0 || timeSeries == null || timeSeries.length == 0){
            return 0;
        }
        for(int i = 0;i<timeSeries.length-1;i++){
            int gap = timeSeries[i+1]-timeSeries[i];
            totalsec += Math.min(duration,gap);
        }
        totalsec += duration;

        return totalsec;
    }
}