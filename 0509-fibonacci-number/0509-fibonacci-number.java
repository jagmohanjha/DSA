class Solution {
    public int solve(int n ,int[] memo){
        if(n<2)return memo[n]=n;
        if(memo[n]!=0)return memo[n];
        int x = solve(n-1,memo);
        int y = solve(n-2,memo);
        return memo[n]=x+y;
    }
    public int fib(int n) {
       int[] memo = new int[n+1];
       return solve(n,memo);
    }
}