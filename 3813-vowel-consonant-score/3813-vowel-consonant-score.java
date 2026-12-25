class Solution {
    public int vowelConsonantScore(String s) {
        String v = "aeiou";
        String c = "bcdfghjklmnpqrstvwxyz";
        int vo = 0;
        int co = 0;
        for(int i=0; i<s.length(); i++) {
            char ch = s.charAt(i);
            if(v.indexOf(ch) != -1) {
                vo++;
            } else if (ch >= 'a' && ch <= 'z'){
                co++;
            }
        }
        if(co > 0) {
            return vo/co;
        }
        return 0;
    }
}