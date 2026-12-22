class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];
        int distinct = 0;

        for(char ch: s.toCharArray()){
            if(freq[ch - 'a'] == 0){
                distinct++;
            }
            freq[ch - 'a']++;
        }

        if(distinct <= k) return 0;
        int remove = distinct - k;
        int delete = 0;
        while(remove > 0){
            int min = Integer.MAX_VALUE;
            int minIndex = -1;
            for(int i = 0; i < 26; i++){
                if(freq[i] > 0 && freq[i] < min){
                    min = freq[i];
                    minIndex = i;
                }
            }
            delete += min;
            freq[minIndex] = 0;
            remove--;
        }
        return delete;
    }
}