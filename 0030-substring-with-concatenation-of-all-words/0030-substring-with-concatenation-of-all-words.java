class Solution {
    public List<Integer> findSubstring(String s, String[] words) {
        List<Integer> result = new ArrayList<>();

        if (s == null || words == null || words.length == 0)
            return result;

        int n = s.length();
        int k = words.length;
        int wordLen = words[0].length();
        int totalLen = wordLen * k;

        if (n < totalLen) return result;

        Map<String, Integer> targetFreq = new HashMap<>();

        for (String w : words)
            targetFreq.put(w, targetFreq.getOrDefault(w, 0) + 1);

        for (int offset = 0; offset < wordLen; offset++) {
            int left = offset;
            int count = 0;

            Map<String, Integer> windowFreq = new HashMap<>();

            for (int right = offset; right + wordLen <= n; right += wordLen) {

                String word = s.substring(right, right + wordLen);

                if (!targetFreq.containsKey(word)) {
                    windowFreq.clear();
                    count = 0;
                    left = right + wordLen;
                    continue;
                }

                windowFreq.put(word, windowFreq.getOrDefault(word, 0) + 1);
                count++;

                while (windowFreq.get(word) > targetFreq.get(word)) {

                    String leftWord = s.substring(left, left + wordLen);

                    windowFreq.put(leftWord, windowFreq.get(leftWord) - 1);

                    count--;
                    left += wordLen;
                }

                if (count == k) {
                    result.add(left);
                }
            }
        }

        return result;
    }
}