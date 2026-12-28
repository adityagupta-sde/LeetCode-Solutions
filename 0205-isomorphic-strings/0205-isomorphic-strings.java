class Solution {
    public boolean isIsomorphic(String s, String t) {
        if(s.length() != t.length()) {
            return false;
        }
        HashMap<Character, Integer> mapS = new HashMap<>();
        HashMap<Character, Integer> mapT = new HashMap<>();

        for(int i=0; i<s.length(); i++) {
            Integer prevS = mapS.put(s.charAt(i), i);
            Integer prevJ = mapT.put(t.charAt(i), i);

            if(!Objects.equals(prevS, prevJ)) {
                return false;
            }
        }    
        return true;
    }
}