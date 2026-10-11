class Solution {
    public int sumOfSquares(int[] nums) {
        int sum =0;
        int j =0;
        for(int i =1;i<=nums.length;i++){
            if(nums.length % i ==0){
                sum +=nums[j]*nums[j];
            }
            j++;
        }
        return sum;
    }
}