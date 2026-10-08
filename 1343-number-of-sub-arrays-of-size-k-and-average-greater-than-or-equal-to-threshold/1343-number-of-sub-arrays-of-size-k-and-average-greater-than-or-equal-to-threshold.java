class Solution {
    public int numOfSubarrays(int[] arr, int k, int threshold) {
        int sum =0;
        for(int i =0;i<k;i++){
            sum +=arr[i]; 
        }
        int count =0;
        if((double)sum/k >= threshold){
            count++;
        }
        int j =0;
        for(int i =k;i<arr.length;i++){
            sum +=arr[i];
            sum -=arr[j];
            if((double)sum/k >= threshold){
                count++;
            }
            j++;
        }
        return count;
    }
}