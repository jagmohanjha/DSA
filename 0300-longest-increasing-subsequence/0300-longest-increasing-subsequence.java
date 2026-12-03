class Solution {
    public int solve(int i,int n,int[] nums,int[][] dp){
        if(i >= nums.length)return 0;
        if(dp[i][n+1] !=-1)return dp[i][n+1];
        int take =0;
        if(n == -1 || nums[i] > nums[n]){
            take = 1 + solve(i+1,i,nums,dp);
        }
        int not_take = solve(i+1,n,nums,dp);
        return dp[i][n+1] = Math.max(take,not_take);
    }
    public int lengthOfLIS(int[] nums) {
        int[][] dp = new int[nums.length+1][nums.length+1];
        for(int[] num:dp){
            Arrays.fill(num,-1);
        }
        return solve(0,-1,nums,dp);
    }
}