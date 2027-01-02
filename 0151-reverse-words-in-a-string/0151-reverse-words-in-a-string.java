class Solution {
    public String reverseWords(String s) {

        s = s.trim();

        StringBuilder str = new StringBuilder("");
        int i = s.length() - 1;

        while (i >= 0) {

            // Skip multiple spaces
            while (i >= 0 && s.charAt(i) == ' ') {
                i--;
            }

            // Extract one word
            String word = "";

            while (i >= 0 && s.charAt(i) != ' ') {
                word = s.charAt(i) + word;
                i--;
            }

            // Append word
            if (!word.isEmpty()) {
                if (str.length() > 0) {
                    str.append(" ");
                }
                str.append(word);
            }
        }

        return str.toString();
    }
}