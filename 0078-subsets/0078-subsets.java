class Solution {
    public void solve(int i,List<Integer> li , int[] arr,List<List<Integer>> list){
        int n = arr.length;
        if(i==n){
            list.add(new ArrayList<>(li));
            return;
        }
        solve(i+1,li,arr,list);
        li.add(arr[i]);
        solve(i+1,li,arr,list);
         li.remove(li.size()-1);

    }
    public List<List<Integer>> subsets(int[] nums) {
        List<Integer> li = new ArrayList<>();
        List<List<Integer>> list = new ArrayList<>();
        solve(0,li,nums,list);
        return list;
    }
}