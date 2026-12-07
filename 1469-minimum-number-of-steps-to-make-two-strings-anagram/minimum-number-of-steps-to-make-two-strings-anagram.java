class Solution {

    
    public int minSteps(String s, String t) {

        if(s.length()!=t.length()){
            return -1;
        }
        HashMap<Character, Integer> map = new HashMap<>();
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            map.put(ch , map.getOrDefault(ch, 0)+1);
        }

        for(int i=0;i<t.length();i++){
            char ch = t.charAt(i);
            map.put(ch, map.getOrDefault(ch,0)-1);
        }

        int count=0;
        for(int val:map.values()){
            if(val>0){
                count+=val;
            }
        }
        return count ;
    
}
}