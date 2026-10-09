class Solution {
    public int longestOnes(int[] nums, int k) {
        int j =0;
        int count =0;
        int mx = 0;
        int p =0;
        for(int i =0;i<nums.length;i++){
            if(nums[i] == 0){
                count++;
                p++;
            }else if(nums[i] == 1){
                count++;
            }
            while(p > k){
                mx = Math.max(mx,count-1);
                if(nums[j] == 1){
                    count--;
                }else{
                    count--;
                    p--;
                }
                j++;
            }
        }
        mx = Math.max(mx,count);
        return mx;
    }
}