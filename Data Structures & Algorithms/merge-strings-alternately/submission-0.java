class Solution {
    public String mergeAlternately(String word1, String word2) {

        int n1 = word1.length();
        int n2 = word2.length();

        StringBuilder sb = new StringBuilder();

        int l =0;
        int r = 0;

        while(l<n1 && r<n2){
            sb.append(word1.charAt(l));
            sb.append(word2.charAt(r));
            l++;
            r++;
        }

        while(l < n1){
            sb.append(word1.charAt(l));
            l++;
        }

        while(r < n2){
            sb.append(word2.charAt(r));
            r++;
        }
    return sb.toString();
    }
}