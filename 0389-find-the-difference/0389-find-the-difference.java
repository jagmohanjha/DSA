class Solution {
    public char findTheDifference(String s, String t) {
        HashMap<Character,Integer> set =new HashMap<>(); 
        
        for(int i =0;i<s.length();i++){
            set.put(s.charAt(i), set.getOrDefault(s.charAt(i), 0) + 1);
        }
        for(int i =0;i<t.length();i++){
           set.put(t.charAt(i), set.getOrDefault(t.charAt(i), 0) + 1);
        }
        for(char num:set.keySet()){
            if(set.get(num)%2 !=0){
                return num;
            }
        }
     return 'c';
    }
}