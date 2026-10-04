class Solution {
    public boolean solve(int i ,int state,String s,Boolean[][] memo){
        if(i==s.length()){
            if(state == 0){return memo[i][state] = true;}
            else return  false;
        }
        if(state < 0)return false;
        if(memo[i][state] != null)return memo[i][state];
        if(s.charAt(i) == '('){
            return memo[i][state] = solve(i+1,state+1,s,memo);
        }else if(s.charAt(i) == ')'){
           return memo[i][state] =  solve(i+1,state-1,s,memo);
        }else{
            return memo[i][state] = solve(i+1,state,s,memo) ||solve(i+1,state+1,s,memo) || solve(i+1,state-1,s,memo);
        }
    }
    public boolean checkValidString(String s) {
        Boolean[][] memo = new Boolean[s.length()+1][s.length()+1];
        for(int i =0;i<s.length()+1;i++){
        Arrays.fill(memo[i],null);
        }
        return solve(0,0,s,memo);
    }
}