class Solution {
    public int shipWithinDays(int[] weights, int days) {
        if(weights == null || weights.length == 0){
            return 0;
        }
        int low = 0;
        int high = 0;
        int min_wt = 0;
        for(int wt : weights){
            low = Math.max(low,wt);
            high += wt;
        }
        while(low <= high){
            int total_days = 1;
            int mid = low + (high - low)/2;
            int curr_wt = 0;
            for(int wt : weights){
                if(curr_wt + wt <= mid){
                    curr_wt += wt;
                }
                else{
                    curr_wt = wt;
                    total_days++;
                }
            }
            if(total_days <= days){
               min_wt = mid;
               high = mid - 1;
            } 
            else{
                low = mid + 1;
            }
        }
        return min_wt;
    }
}