class Solution {
    public boolean canConstruct(String ransomNote, String magazine) {
        int[] charCount = new int[26];
        for(int i=0; i<magazine.length(); i++) {
            charCount[magazine.charAt(i) - 'a']++;
        }
        for(int i=0; i<ransomNote.length(); i++) {
            char c = ransomNote.charAt(i);
            if(charCount[c - 'a'] == 0) {
                return false;
            }
            charCount[c - 'a']--;
        }
        return true;
    }
}