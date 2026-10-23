class Solution {
    public int[] relativeSortArray(int[] arr1, int[] arr2) {
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i= 0;i<arr2.length;i++){
            map.put(arr2[i],i);
        }
        Integer[] arr = Arrays.stream(arr1).boxed().toArray(Integer[]::new);
        Arrays.sort(arr,(a,b) -> {
            if(map.containsKey(a) && map.containsKey(b)){
            if(map.get(a) < map.get(b)){
                return -1;
            }else if(map.get(a) > map.get(b)){
                return 1;
            }else{ 
                return 0;
            }
            }else if(map.containsKey(a)){
                return -1;
            }else if(map.containsKey(b)){
                return 1;
            }else{
               return  a-b;
            }
        });
        arr1 = Arrays.stream(arr).mapToInt(Integer::intValue).toArray();
        return arr1;
    }
}