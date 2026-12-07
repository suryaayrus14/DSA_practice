class Solution {
    public int smallestDivisor(int[] nums, int threshold) {
        if(nums ==  null || nums.length == 0){
            return 0;
        }
        int low = 1;
        int high = 0;
        int ans = 0;
        for(int n : nums){
            high = Math.max(high,n);
        }
        while(low <= high){
            int total_sum = 0;
            int mid = low + (high - low)/2;

            for(int n : nums){
                long sum = (n + mid - 1)/mid;
                total_sum += sum;
            }
            if(total_sum <= threshold){
                ans = mid;
                high = mid -1;
            }
            else{
                low = mid + 1;
            }
        }
        return ans;

    }
}