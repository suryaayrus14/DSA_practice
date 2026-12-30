class Solution {
    public int subarraySum(int[] nums, int k) {
        HashMap<Integer,Integer> hm = new HashMap<>();
        int sum = 0;
        int count =  0;
        hm.put(0,1);
        for(int n:nums){
            sum+= n;
            int required = sum - k;
            count += hm.getOrDefault(required,0);
            hm.put(sum,hm.getOrDefault(sum,0)+1);
        }
        return count;
    }
}