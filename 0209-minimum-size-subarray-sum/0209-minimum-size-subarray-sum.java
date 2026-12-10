class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int i =0;
        int sum =0;
        int min = Integer.MAX_VALUE;
        int count = 0;
        for(int j =0;j<nums.length;j++){
            sum +=nums[j];
            while(sum >= target){
                sum -=nums[i];
                count = j-i+1;
                min = Math.min(min,count);
                i++;
            }
            if(min == Integer.MAX_VALUE){
                count =0;
            }else{
                count = min;
            }
        }
        return count;
    }
}