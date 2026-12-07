class Solution {
    public int[][] merge(int[][] arr) {
       List<List<Integer>> list = new ArrayList<>();
       Arrays.sort(arr,(a,b)->(a[0]-b[0]));
       int start = arr[0][0];
       int end = arr[0][1];
       for(int i =1;i<arr.length;i++){
           if (arr[i][0]<=end) {
                end=Math.max(end,arr[i][1]);
            } else {
                list.add(Arrays.asList(start, end));
                start=arr[i][0];
                end=arr[i][1];
            }
       }
       list.add(Arrays.asList(start, end));
       int[][] arr1 = new int[list.size()][2];
       for (int i = 0; i < list.size(); i++) {
            arr1[i][0] = list.get(i).get(0);
            arr1[i][1] = list.get(i).get(1);
        }
       return arr1 ;
    }
}