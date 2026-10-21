class Solution {
    public int[] rowAndMaximumOnes(int[][] mat) {
        int ans1 =0; 
        int max =0;
        for(int i =0;i<mat.length;i++){
            int ans =0;
            for(int j =0;j<mat[0].length;j++){
                if(mat[i][j] == 1){
                    ans++;
                }
            }
            if(max < ans){
                max = ans;
                if(ans1 != i){
                    ans1 = i;
                }
            }
        }
        return new int[]{ans1,max};
    }
}