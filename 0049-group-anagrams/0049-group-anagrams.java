import java.util.*;

class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {

        List<List<String>> s = new ArrayList<>();

        if(strs == null || strs.length == 0)
            return s;

        String[] sorted = new String[strs.length];

        // Sort every string
        for(int i = 0; i < strs.length; i++) {
            char arr[] = strs[i].toCharArray();

            Arrays.sort(arr);

            sorted[i] = new String(arr);
        }

        boolean visited[] = new boolean[strs.length];

        // Group anagrams
        for(int i = 0; i < strs.length; i++) {

            if(visited[i])
                continue;

            List<String> group = new ArrayList<>();

            group.add(strs[i]);
            visited[i] = true;

            for(int j = i + 1; j < strs.length; j++) {

                if(!visited[j] && sorted[i].equals(sorted[j])) {

                    group.add(strs[j]);

                    visited[j] = true;
                }
            }

            s.add(group);
        }

        return s;
    }
}