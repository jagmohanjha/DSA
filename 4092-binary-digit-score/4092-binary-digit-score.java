class Solution {
    public int calculateScore(int a, int b) {
        String st = Integer.toBinaryString(a);
        String st1 = Integer.toBinaryString(b);
        int s1 =0;
        int s2 =0;
        for(int i =0;i<st.length();i++){
            if(st.charAt(i) =='1')s1++;
        }
        for(int i =0;i<st1.length();i++){
            if(st1.charAt(i) =='1')s2++;
        }
        if(s1 >= s2)return s1*s2;
        return s2/s1;
    }
}