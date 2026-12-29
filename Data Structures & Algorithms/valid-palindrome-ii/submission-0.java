class Solution {
    private boolean isPal(String s, int l, int r) {

        while(l < r) {

            if(s.charAt(l) != s.charAt(r)) {
                return false;
            }

            l++;
            r--;
        }

        return true;
    }
    public boolean validPalindrome(String s) {
        s = s.toLowerCase();

        int n = s.length();

        int l=0;
        int r = n-1;

        int c = 0;

        while(l<=r){

            if(s.charAt(l) != s.charAt(r) && c < 1){
               return isPal(s, l + 1, r) || isPal(s, l, r - 1);
            }

            if(s.charAt(l) != s.charAt(r) && c >= 1)return false;
            l++;
            r--;
        }
    return true;
    }
}