class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        if(piles == null || piles.length == 0){
            return 0;
        }
        int low = 1;
        int high = Integer.MIN_VALUE;
        int min_hours = 0;
        for(int pile : piles){
            high = Math.max(pile,high);
        }
        while(low <= high){
            long total_hours = 0;
            int k = low + (high - low)/2;
            for(int pile : piles){
                long hours = (pile + k - 1)/k;
                total_hours += hours;
            }
            if(total_hours <= h){
                min_hours = k;
                high = k - 1;
            }
            else{
                low = k + 1 ;
            }

        }
        return min_hours;
    }
}