class Solution {
    public int minPathSum(int[][] grid) {
      int m = grid.length;
      int n = grid[0].length;
      int[][] arr = new int[m][n];
      arr[0][0] = grid[0][0];
      for(int i=0;i<m;i++){
        for(int j =0;j<n;j++){
            int left = Integer.MAX_VALUE;
            int top = Integer.MAX_VALUE;
            if(j > 0){
                left = grid[i][j] + arr[i][j-1];
            }
            if(i>0){
                top = grid[i][j] + arr[i-1][j];
            }
            if(i > 0 || j > 0){
                arr[i][j] = Math.min(left,top);
            }
        }
      }
      return arr[m-1][n-1];
    }
}