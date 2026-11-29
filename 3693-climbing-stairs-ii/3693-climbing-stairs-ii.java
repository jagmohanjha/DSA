class Solution {
    public int solve(int n,int[] cost, int[] dp){
        if(n==0)return 0;
        int a  = Integer.MAX_VALUE;
        int b  = Integer.MAX_VALUE;
        int c  = Integer.MAX_VALUE;
        if(dp[n] != -1)return dp[n];
        if(n-1 >= 0){
         a  = solve(n-1,cost,dp) + (cost[n-1] + 1);
        }
        if(n-2 >= 0){
         b  = solve(n-2,cost,dp) + (cost[n-1] + 4);
        }
        if(n-3 >= 0){
         c  = solve(n-3,cost,dp) + (cost[n-1] + 9);
        }
        int d = Math.min(a,b);
        return dp[n] = Math.min(c,d);
    }
    public int climbStairs(int n, int[] costs) {
        int[] dp = new int[n+1];
        Arrays.fill(dp,-1);
        return solve(n,costs,dp);
    }
}