class Solution {
    public int solve(int[] cost,int[] arr,int i){
        if(i >= cost.length)return 0;
        if(arr[i] !=-1)return arr[i];
        int take = cost[i]+solve(cost,arr,i+1);
        int take1 = cost[i] +solve(cost,arr,i+2);
        return arr[i] = Math.min(take,take1);
    }
    public int minCostClimbingStairs(int[] cost) {
        int n = cost.length;
        int[] arr = new int[n+1];
        for(int i=0;i<arr.length;i++){
            arr[i] = -1;
        }
        return Math.min(solve(cost,arr,0),solve(cost,arr,1));
    }
}