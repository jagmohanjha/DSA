class Solution {
    public int totalFruit(int[] arr) {
       HashMap<Integer,Integer> map  = new HashMap<>();
       int j =0;
       int mx =0;
       for(int i= 0;i<arr.length;i++){
        map.put(arr[i],map.getOrDefault(arr[i],0)+1);
        while(map.size() > 2){
            map.put(arr[j],map.getOrDefault(arr[j],0)-1);
            if(map.get(arr[j]) ==0)map.remove(arr[j]);
            j++;
        }
        mx = Math.max(mx,i-j+1);
       } 
       return mx;
    }
}