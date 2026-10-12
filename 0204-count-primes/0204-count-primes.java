class Solution {
    public int countPrimes(int n) {
        boolean[] arr = new boolean[n+1];
        List<Integer> list = new ArrayList<>();
       for(int i =2;i<n;i++){
        if(!arr[i]){
            list.add(i);
        }
        for(int p : list){
            if(p > n/i){
                break;
            }
            arr[i*p] = true;
            if(i%p == 0){
                break;
            }
        }
       }
       return list.size();
    }
}