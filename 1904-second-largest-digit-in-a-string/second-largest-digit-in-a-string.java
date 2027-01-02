class Solution {
    public int secondHighest(String s) {
        int firstMax = -1;
        int secondMax = -1;
        int n = s.length();
        for(int i = 0; i < n; i++){
            char ch = s.charAt(i);
            if(Character.isDigit(ch)){
                int digit = ch - '0';
                if(digit > firstMax){
                    secondMax = firstMax;
                    firstMax = digit;
                }
                else if(digit > secondMax && digit < firstMax){
                    secondMax = digit;
                }
            }
        }
        return secondMax;
    }
}