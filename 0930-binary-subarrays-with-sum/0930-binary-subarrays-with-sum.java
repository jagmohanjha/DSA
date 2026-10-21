class Solution {
    public int solve(int[] nums,int goal){
        if(goal < 0)return 0;
        int sum =0;
        int count =0;
        int j =0;
        for(int i =0;i<nums.length;i++){
           sum +=nums[i];
           while(sum > goal){
            sum-= nums[j];
            j++;
           }
            count += i-j+1;
        }
        return count;
    }
    public int numSubarraysWithSum(int[] nums, int goal) {
       return solve(nums,goal) - solve(nums,goal-1);
    }
}