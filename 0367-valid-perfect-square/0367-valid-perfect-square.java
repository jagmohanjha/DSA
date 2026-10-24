class Solution {
    public boolean isPerfectSquare(int num) {
        if(num == 1)return true;
        int st =1;
        int end = num-1;
        while(st<=end){
            int mid = st+ (end-st)/2;
            if((long) mid * mid == num){
                return true;
            }else if((long)mid *  mid > num){
                end = mid-1;
            }else{
                st = mid+1;
            }
        }
        return false;
    }
}