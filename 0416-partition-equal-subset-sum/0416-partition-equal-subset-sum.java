class Solution {
    public boolean solve(int[] nums,int target,int i,Boolean[][] memo){
        if(target == 0 )return true;
        if(i == nums.length)return false;
        if(memo[i][target] !=null)return memo[i][target];
        boolean take = false;
        if(nums[i]<=target){
            take = solve(nums,target - nums[i],i+1,memo);
        }
        boolean not_take = solve(nums,target,i+1,memo);
        return memo[i][target] =  take || not_take;
    }
    public boolean canPartition(int[] nums) {
        int target =0;
        Arrays.sort(nums);
        for(int i =0;i<nums.length;i++){
            target +=nums[i];
        }
        if(target%2!=0){
            return false;
        }
        Boolean[][] memo = new Boolean[nums.length][target/2+1];
        return solve(nums,target/2,0,memo);
    }
}