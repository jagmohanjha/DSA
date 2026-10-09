class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        HashMap<Character,Integer> map = new HashMap<>();
        HashMap<Character,Integer> map1 = new HashMap<>();
        List<Integer> list = new ArrayList<>();
        for(int i =0;i<p.length();i++){
            map.put(p.charAt(i),map.getOrDefault(p.charAt(i),0)+1);
        }
        int n = p.length();
        if(n > s.length())return list;
        for(int i =0;i<n;i++){
            map1.put(s.charAt(i),map1.getOrDefault(s.charAt(i),0)+1);
        }
        if(map.equals(map1)){
            list.add(0);
        }
        int j =0;
        for(int i = n;i<s.length();i++){
           if(map1.get(s.charAt(j)) == 1){
                map1.remove(s.charAt(j));
            }else{
                map1.put(s.charAt(j), map1.get(s.charAt(j)) - 1);
            }
            map1.put(s.charAt(i),map1.getOrDefault(s.charAt(i),0)+1);
            j++;
            if(map.equals(map1)){
                list.add(j);
            }
        }
        return list;
    }
}