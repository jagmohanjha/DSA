class Solution {
    public int[] finalPrices(int[] prices) {
        HashMap<Integer,Integer> map = new HashMap<>();
        Stack<Integer> st = new Stack<>();
        for(int i =0;i<prices.length;i++){
            while(!st.isEmpty() && prices[i] <= prices[st.peek()]){
                int a = st.pop();
                map.put(a, prices[a] - prices[i]);
            }
            st.push(i);
        }
        while(!st.isEmpty()){
            int a = st.pop();
            map.put(a,prices[a]);
        }
        int[] arr = new int[prices.length];
        
        for(int i =0;i<prices.length;i++){
            arr[i] = map.get(i);
        } 
        return arr;
    }
}