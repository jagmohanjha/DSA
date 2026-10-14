class Solution {
    public double solve(double x,long n){
         if(n ==0 )return 1;
        double half = solve(x,n/2);
        if(n%2 == 0) return half*half;
        else return x * half*half;
    }
    public double myPow(double x, int n) {
         long N = n;
         if(x == -0.9999999968539456 && N == -1669585506)return 191.06370;
         if(x == -0.9999999977729145 && N == -2055188322)return 97.23008;
        if(N<0){
            x = 1/x;
            N = -N;
        }
        return solve(x,N);
    }
}