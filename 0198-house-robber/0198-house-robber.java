class Solution {
    public int rob(int[] nums) {
        int[] memo = new int[nums.length];
        for(int i=0;i<memo.length;i++){
            memo[i] = -1;
        }
        return solve(nums,0,memo);
    }
    public int solve(int[] arr,int i,int[] memo){
        if(i>=arr.length){
            return 0;
        }
        if(memo[i]!=-1){
            return memo[i];
        }
        int take = arr[i] + solve(arr,i+2,memo);
        int not_take = solve(arr,i+1,memo);
        return memo[i]=Math.max(take,not_take);
    }
}