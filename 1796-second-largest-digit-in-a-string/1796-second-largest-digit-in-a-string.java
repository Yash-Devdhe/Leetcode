class Solution {
    public int secondHighest(String s) {
        int large = -1, sec = -1;
        for (int i = 0; i < s.length(); i++) {
            if (Character.isDigit(s.charAt(i))) {
                int digit = s.charAt(i) - '0';
                if (digit > large) {
                    sec = large;
                    large = digit;
                } 
                else if (digit < large && digit > sec) {
                    sec = digit;
                }
            }
        }
        return sec;
    }
}