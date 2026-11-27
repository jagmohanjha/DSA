class Solution {
    public int fib(int n,int[] memo){
        if(2>=n) return memo[n]=n;
        if(memo[n]!=0) return memo[n];
        int x = fib(n-1,memo);
        int y = fib(n-2,memo);
        return memo[n]=x+y;
    }
    public int climbStairs(int n) {
        int[] memo = new int[n+1];
        return fib(n,memo);
    }
}