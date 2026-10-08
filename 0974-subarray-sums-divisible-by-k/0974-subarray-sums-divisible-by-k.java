class Solution {
    public int subarraysDivByK(int[] nums, int k) {
        int count =0;
        HashMap<Integer,Integer> map = new HashMap<>();
        map.put(0,1);
        int sum =0;
        for(int i=0;i<nums.length;i++){
            sum +=nums[i];
            int y =(sum%k+k)%k;
            if(map.containsKey(y)){
                count +=map.get(y);
            }
            map.put(y,map.getOrDefault(y,0)+1);
        }
        return count;
    }
}