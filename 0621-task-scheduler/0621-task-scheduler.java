class Solution {
    public int leastInterval(char[] tasks, int n) {
        HashMap<Character,Integer> map = new HashMap<>();
        for(char num : tasks){
            map.put(num,map.getOrDefault(num,0)+1);
        }
        int max =0;
        for(int num : map.values()){
            max = Math.max(max,num);
        }
        int count =0;
        for(int num : map.values()){
            if(max == num){
                count++;
            }
        }
        int ans = (max-1)*(n+1) + count;
        return Math.max(tasks.length,ans);
    }
}