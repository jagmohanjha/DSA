class Solution {
    public void  solve(int[] num,List<Integer> list, int i,List<List<Integer>> li){
       int n  = num.length;
       if(i==n){
        li.add(new ArrayList<>(list));
        return;
       }
       solve(num,list,i+1,li);
       list.add(num[i]);
       solve(num,list,i+1,li);
       list.remove(list.size()-1);
    }
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        List<Integer> list = new ArrayList<>();
        List<List<Integer>> li = new ArrayList<>();
        solve(nums,list,0,li);
         for(List<Integer> temp : li){
          Collections.sort(temp);
        }
        for(int i=0;i<li.size();i++){
            for(int j =i+1;j<li.size();j++){
                if(li.get(i).equals(li.get(j))){
                    li.remove(j);
                    j--;
                }
            }
        }

        return li;
    }
}