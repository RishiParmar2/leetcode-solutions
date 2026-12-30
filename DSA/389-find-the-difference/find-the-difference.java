class Solution {
    public char findTheDifference(String s, String t) {
        int extra=0;
        int i;
        for(i = 0; i < s.length(); i++) {
            extra = extra ^ s.charAt(i) ^ t.charAt(i); 
        }
        return (char) (extra ^ t.charAt(i));
    }
}