class Solution {
    public void solve(int i,int j,List<String>li,String ans,int n){
        if(ans.length()>=2*n){
            li.add(ans);
            return;
        }
        if(i<n){
            solve(i+1,j,li,ans+"(",n);
        }
        if(j<i){
            solve(i,j+1,li,ans+")",n);
        }

    }
    public List<String> generateParenthesis(int n) {
        List<String> li = new ArrayList<>();
         solve(0,0,li,"",n);
         return li;
    }
}