class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int sum = 0;
        for(int i =0;i<k;i++){
            sum +=nums[i];
        }
        double mx = (double)sum/k;
        int j =0;
        for(int i = k;i<nums.length;i++){
            sum +=nums[i];
            sum -=nums[j];
            j++;
            mx = Math.max(mx,(double)sum/k);
        }
        return  mx;
    }
}