class Solution {
    int i = 0;

    public String decodeString(String s) {
        StringBuilder sb = new StringBuilder();

        while (i < s.length() && s.charAt(i) != ']') {
            char ch = s.charAt(i);

            if (Character.isLetter(ch)) {
                sb.append(ch);
                i++;
            } else {
                int k = 0;
                while (Character.isDigit(s.charAt(i))) {
                    k = k * 10 + (s.charAt(i) - '0');
                    i++;
                }
                i++;                         
                String inner = decodeString(s);   
                i++;                         
                for (int j = 0; j < k; j++) {
                    sb.append(inner);
                }
            }
        }
        return sb.toString();
    }
}