import java.util.*;

class Solution {
    public int totalFruit(int[] fruits) {
        HashMap<Integer, Integer> map = new HashMap<>();

        int left = 0;
        int max = 0;

        for (int i = 0; i < fruits.length; i++) {
            if (!map.containsKey(fruits[i]))
                map.put(fruits[i], 1);
            else {
                int a = map.get(fruits[i]);
                a++;
                map.put(fruits[i], a);
            }

            while (map.size() > 2) {
                int a = map.get(fruits[left]);
                a--;
                map.put(fruits[left], a);

                if (a == 0)
                    map.remove(fruits[left]);

                left++;
            }

            max = Math.max(max, i - left + 1);
        }

        return max;
    }
}