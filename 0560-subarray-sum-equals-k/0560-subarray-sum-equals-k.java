class Solution {
    public int subarraySum(int[] nums, int k) {
        HashMap<Integer,Integer> hm = new HashMap<>();
        hm.put(0,1);
        int[] prefix = new int[nums.length];
        int sum = 0;
        for(int i = 0;i<nums.length;i++){
            sum += nums[i];
            prefix[i] = sum;
        }
        int count =0;
        for(int n : prefix){
            int required_prefix = n - k;
            if(hm.containsKey(required_prefix)){
                count += hm.get(required_prefix);
            }
            hm.put(n,hm.getOrDefault(n,0)+1);
        }
        return count;
    }
}