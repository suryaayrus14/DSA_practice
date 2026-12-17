class Solution {
    public int pivotIndex(int[] nums) {
        int n = nums.length - 1;
        int[] prefix = new int[nums.length];
        int sum = 0;
        for (int i = 0; i < nums.length; i++) {
            sum += nums[i];
            prefix[i] = sum;
        }
        int leftsum = 0;
        int rightsum = prefix[n] - prefix[0];
        if (leftsum == rightsum) {
            return 0;
        }

        for (int pivot = 1; pivot < nums.length; pivot++) {
            leftsum = prefix[pivot - 1];
            rightsum = prefix[n] - prefix[pivot];
            if (leftsum == rightsum) {
                return pivot;
            }
        }
        return -1;
    }
}