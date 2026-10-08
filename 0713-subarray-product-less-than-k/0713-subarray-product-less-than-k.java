class Solution {
    public int numSubarrayProductLessThanK(int[] arr, int k) {
        int count= 0;
        int sum =1;
        int i =0;
        for(int j =0;j<arr.length;j++){
            sum *=arr[j];
            while(sum > k){
                sum /=arr[i];
                i++;
            }if(sum < k){
                count +=j-i+1;
            }
        }
        return count;
    }
}