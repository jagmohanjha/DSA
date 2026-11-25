class Solution {
    public int rob(int[] nums) {
        int n=nums.length;
        if (nums.length==1) return nums[0];
        int []first=new int[n-1];
        int []second=new int[n-1];
        for(int i=0;i<first.length;i++){
            first[i]=nums[i];
            second[i]=nums[i+1];
        }
        int[] memo=new int[first.length+1];
        for(int i=0;i<memo.length;i++){
            memo[i]=-1;
        }
        int[] memo2=new int[second.length+1];
        for(int i=0;i<memo2.length;i++){
            memo2[i]=-1;
        }
        int k= maxMoney(first,first.length-1,memo);
        int p= maxMoney(second,second.length-1,memo2);
        return Math.max(k,p);
    }
    public int maxMoney(int[] nums,int n,int[] memo){
        if(n<0) return 0;
        if(n==0) return memo[n]=nums[n];
        if(memo[n]!=-1) return memo[n];
        int pick = nums[n] + maxMoney(nums, n - 2, memo);
        int skip = maxMoney(nums, n - 1, memo);

        return memo[n] = Math.max(pick, skip);
    }
}