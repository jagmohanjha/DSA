class Solution {
    public int climbStairs(int n, int[] costs) {
        if(n==0)return 0;
        int[] dp = new int[n+1];
        dp[0] = 0;
        for(int i = 1;i<=n;i++){
            int a  = Integer.MAX_VALUE;
            int b  = Integer.MAX_VALUE;
            int c  = Integer.MAX_VALUE;
            if(i-1 >= 0){
                a =  dp[i-1] +costs[i-1] + 1;
            }
            if(i-2 >= 0){
                b = dp[i-2] + (costs[i-1] + 4);
            }
            if(i-3 >= 0){
                c = dp[i-3] + (costs[i-1] + 9);
            }
            int d = Math.min(a,b);
            dp[i] = Math.min(c,d);
        }
        return dp[n];
    }
}