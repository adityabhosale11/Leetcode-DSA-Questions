import java.util.HashMap;

class Solution {
    public int totalFruit(int[] fruits) {
        int left = 0;
        int maxLength = 0;

        HashMap<Integer, Integer> map = new HashMap<>();

        for (int right = 0; right < fruits.length; right++) {

            // Add current fruit and update its frequency
            map.put(fruits[right], 
                    map.getOrDefault(fruits[right], 0) + 1);

            // Shrink window if more than two fruit types
            while (map.size() > 2) {

                // Decrease frequency of leftmost fruit
                map.put(fruits[left], map.get(fruits[left]) - 1);

                // Remove fruit type if frequency becomes zero
                if (map.get(fruits[left]) == 0) {
                    map.remove(fruits[left]);
                }

                left++;
            }

            // Update maximum window length
            maxLength = Math.max(maxLength, right - left + 1);
        }

        return maxLength;
    }
}