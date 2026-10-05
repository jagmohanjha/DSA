class Solution {
    public int[] dailyTemperatures(int[] arr) {
        Stack<Integer> st = new Stack<>();
        int[] arr1 = new int[arr.length];
        for(int i =arr.length-1;i>=0;i--){
            while (!st.isEmpty() && arr[st.peek()] <= arr[i]) {
                st.pop();
            }if(!st.isEmpty() && arr[st.peek()] > arr[i]) {
                arr1[i]  = st.peek() - i; 
            }
            st.push(i);
        }
        return arr1;
    }
}