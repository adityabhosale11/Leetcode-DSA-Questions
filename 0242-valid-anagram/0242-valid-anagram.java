class Solution {
    public boolean isAnagram(String s, String t) {

        if(s.length()!=t.length()){
            return false;
        }
        
        int[] freq1 = new int[26];

        for(int i = 0; i < s.length(); i++) {
          char a = s.charAt(i);
          freq1[a - 'a']++;
        }

        int[] freq2 = new int[26];

        for(int i = 0; i < t.length(); i++) {
          char b = t.charAt(i);
          freq2[b - 'a']++;
        }

        for(int i=0;i<26;i++){
           if(freq1[i]!=freq2[i]){
            return false;
           }
        }
        return true;
    }
}