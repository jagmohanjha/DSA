class Solution {
    public int minMergedInteger(int[] nums) {
        int min = Integer.MAX_VALUE;
        for(int i =0;i<nums.length-1;i +=2){
            String a ="";
             a += nums[i];
             a +=nums[i+1];
             int b = Integer.parseInt(a);
             min = Math.min(min,b);
        }
        return min;
    }
}