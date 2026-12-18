class Solution {
    private static final String[] MAP = {
        "","", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"
    };
    public List<String> letterCombinations(String digits) {
        List<String> result = new ArrayList<>();
        if(digits == null || digits.isEmpty()){
            return result;
        } 
        char[] cur = new char[digits.length()];
        backtrack(digits, 0 , cur, result);
        return result;
    }
    private void backtrack(String digits, int index, char[] cur, List<String> result){
        if(index == digits.length()){
            result.add(new String(cur));
            return;
        }
        String letters = MAP[digits.charAt(index) - '0'];
        for(int i = 0; i < letters.length(); i++){
            cur[index] = letters.charAt(i);
            backtrack(digits, index + 1, cur, result);
        }
    }
}