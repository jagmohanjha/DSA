class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
        int sum =0;
        int curr =0;
        int start =0;

        for(int i=0;i<gas.length;i++){
            int diff = gas[i] -cost[i];
            sum +=diff;
            curr +=diff;
            if(curr < 0){
                start =i+1;
                curr =0;
            }
        }
        if(sum < 0)return-1;
        return start;
    }
}