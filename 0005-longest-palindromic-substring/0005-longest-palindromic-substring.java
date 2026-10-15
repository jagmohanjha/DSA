class Solution {
    public String longestPalindrome(String s) {
        int start =0;
        int max =0;
        int k,j;
        for(int i =0;i<s.length();i++){
             k =i;
             j =i;
            while(k >=0 && j <s.length()){
                if(s.charAt(k) == s.charAt(j)){
                    k--;
                    j++;
                }else{
                    break;
                }
            }
            int p = j-k-1;
            if(p > max){
                start = k+1;
                max = p;
            }
            k = i;
            j = i+1;
             while(k >=0 && j <s.length()){
                if(s.charAt(k) == s.charAt(j)){
                    k--;
                    j++;
                }else{
                    break;
                }
            }
            p = j-k-1;
            if(p > max){
                start = k+1;
                max = p;
            }
        }
        return s.substring(start,start + max);
    }
}