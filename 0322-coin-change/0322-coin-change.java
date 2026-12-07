class Solution {
    public int solve(int[] arr,int amount,int i,int[][] memo){
        if(amount  == 0){
            return 0;
        }
        if(i == arr.length)return  Integer.MAX_VALUE ;
        if(memo[i][amount] !=-1)return memo[i][amount];
        int take = Integer.MAX_VALUE;
        if(amount >= arr[i]){
           int ans  =solve(arr,amount-arr[i],i,memo);
           if(ans !=Integer.MAX_VALUE){
            take = 1+ans;
           }
        }
        int not_take = solve(arr,amount,i+1,memo);
        return memo[i][amount] =  Math.min(take , not_take);
    }
    public int coinChange(int[] coins, int amount) {
        int[][] memo = new int[coins.length+1][amount+1]; 
        for(int i =0;i<coins.length;i++){
            Arrays.fill(memo[i],-1);            
        }
        int ans = solve(coins,amount,0,memo);
        if(ans == Integer.MAX_VALUE)return -1;
        return ans;
    }
}