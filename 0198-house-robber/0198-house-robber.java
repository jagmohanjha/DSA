class Solution {
    public int rob(int[] nums) {
        int prev = nums[0];
        int prev1  = 0;
        for(int i =1;i<nums.length;i++){
            int pick = nums[i];
            if(i > 1){
             pick += prev1;
            }
           int  not_pick = prev;
             int ans = Math.max(pick,not_pick);
            prev1 = prev;
            prev = ans;
        }
        return prev;
    }
}