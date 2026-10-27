class Solution {
    public String[] createGrid(int m, int n) {
        char[][] arr = new char[m][n];
        for(int i =0;i<m;i++){
            for(int j =0;j<n;j++){
                arr[i][j] = '#';
            }
        }
        for(int j =0;j<n;j++){
            arr[0][j] = '.';
        }
        for(int i =1;i<m;i++){
            arr[i][n-1] = '.';
        }
        String[] arr1 = new String[m];
        for(int i =0;i<m;i++){
            String s  = "";
            for(int j =0;j<n;j++){
                s +=arr[i][j];
            }
            arr1[i] = s;
        }
        return arr1;
    }
}