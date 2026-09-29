class Solution {
    public int[][] intervalIntersection(int[][] n, int[][] p) {
        List<List<Integer>> list = new ArrayList<>();
        
        for(int i =0;i<n.length;i++){
            for(int j =0;j<p.length;j++){
                if(n[i][0] >= p[j][0] && n[i][0] <= p[j][1]){
                    int a = Math.max(n[i][0],p[j][0]);
                    int b = Math.min(n[i][1],p[j][1]);
                    list.add(Arrays.asList(a,b));
                }else if((n[i][1] <= p[j][1] && n[i][1] >= p[j][0]) ){
                     int a = Math.max(n[i][0],p[j][0]);
                     int b = Math.min(n[i][1],p[j][1]);
                     list.add(Arrays.asList(a,b));
                }else if(p[j][0]>=n[i][0] && p[j][0] <= n[i][1]){
                    int a = Math.max(n[i][0],p[j][0]);
                    int b = Math.min(n[i][1],p[j][1]);
                    list.add(Arrays.asList(a,b));
                }
            }
        }
        int[][] arr = new int[list.size()][2];
        for(int i =0;i<list.size();i++){
            arr[i][0] = list.get(i).get(0);
            arr[i][1] = list.get(i).get(1);
        }
        return arr;
    }
}