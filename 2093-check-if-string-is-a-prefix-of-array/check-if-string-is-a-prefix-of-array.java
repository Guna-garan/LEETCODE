class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int j = 0;
        int len = words.length;
        for(int i = 0; i < len; i++){
            for(int k = 0; k < words[i].length(); k++){
                if(j >= s.length() || s.charAt(j) != words[i].charAt(k)){
                    return false;
                }
                j++;
            }
            if(j == s.length()){
                return true;
            }
        }
        return false;
    }
}   