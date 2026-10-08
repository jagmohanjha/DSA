class Solution {
    public int maxVowels(String s, int k) {
        StringBuilder sc = new StringBuilder();
        int count =0;
        for(int i =0;i<k;i++){
            char ch = s.charAt(i);
            if(ch == 'a' || ch == 'e' || ch =='i' || ch=='o' || ch=='u'){
                count++;
            }
            sc.append(ch);
        }
        int mx = count;
        for(int i =k;i<s.length();i++){
            char ch = s.charAt(i);
            if(ch == 'a' || ch == 'e' || ch =='i' || ch=='o' || ch=='u'){
                count++;
            }
            char ch1 = sc.charAt(0);
             sc.deleteCharAt(0);
             if(ch1 == 'a' || ch1 == 'e' || ch1 =='i' || ch1 == 'o' || ch1 =='u'){
                count--;
            }
            sc.append(ch);
            mx = Math.max(mx,count);
        }
        return mx;
    }
}