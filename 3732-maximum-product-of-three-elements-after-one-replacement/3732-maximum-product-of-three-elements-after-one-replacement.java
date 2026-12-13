class Solution {
    public long maxProduct(int[] nums) {
        long max1=Integer.MIN_VALUE;
        long max2=Integer.MIN_VALUE;
        for(int i =0;i<nums.length;i++){
           int ans = Math.abs(nums[i]);
           if(ans >= max1){
            max2 =max1;
            max1 = ans;
           }
           else if(ans > max2){
            max2 = ans;
           }
        }
        return max1*max2*100000;
    }
}