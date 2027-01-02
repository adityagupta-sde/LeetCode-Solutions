class Solution {
    public int secondHighest(String s) {
        int max = -1;
        int sec = -1;
        for(char ch : s.toCharArray()) {
            if(Character.isDigit(ch)) {
                int x = Character.getNumericValue(ch);
                if(x > max) {
                    sec = max;
                    max = x;
                }else if (x != max && x > sec) {
                    sec = x;
                }
            }
        }
        return sec;
    }
}