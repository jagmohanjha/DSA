class Solution {
    public boolean checkInclusion(String s1, String s2) {
        HashMap<Character,Integer> map = new HashMap<>();
        HashMap<Character,Integer> map1 = new HashMap<>();
        for(int i =0;i<s1.length();i++){
             map.put(s1.charAt(i),map.getOrDefault(s1.charAt(i),0)+1);
        }
        int n = s1.length();
        if(n > s2.length())return false;
        for(int i =0;i<n;i++){
            map1.put(s2.charAt(i),map1.getOrDefault(s2.charAt(i),0)+1);
        }
        if(map.equals(map1))return true;
        int j =0;
        for(int i = n;i<s2.length();i++){
           if(map1.get(s2.charAt(j)) == 1){
                map1.remove(s2.charAt(j));
            }else{
                map1.put(s2.charAt(j), map1.get(s2.charAt(j)) - 1);
            }
            map1.put(s2.charAt(i),map1.getOrDefault(s2.charAt(i),0)+1);
            j++;
            if(map.equals(map1)){
                return true;
            }
        }
        return false;
    }
}