class Solution {
    public boolean solve(int[] nums,int st,int end,int target){
        while(st<=end){
            int mid = (st+end)/2;
            if(nums[mid] == target){
                return true;
            }else if(nums[mid] < target){
                st = mid+1;
            }else{
                end =mid-1;
            }
        }
        return false;
    }
    public boolean solve1(int[] nums,int st,int end,int target){
         while(st<=end){
            int mid = (st+end)/2;
            if(nums[mid] == target){
                return true;
            }else if(nums[mid] < target){
                st = mid+1;
            }else{
                end =mid-1;
            }
        }
        return false;
    }
    public boolean search(int[] nums, int target) {
        int st =0;
        int end =nums.length-1;
        int pivot = 0;
       for(int i =0;i<nums.length-1;i++){
        if(nums[i] > nums[i+1]){
            pivot  = i+1;
            break;
        }
       }
        boolean b =  solve(nums,pivot,end,target);
        boolean c  =  solve1(nums,0,pivot-1,target);
        return c || b;
    }
}