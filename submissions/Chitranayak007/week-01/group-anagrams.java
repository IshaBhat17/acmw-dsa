// Problem: Group Anagrams
// Link: https://leetcode.com/problems/group-anagrams/description/
// Approach: map each string to its sorted-character key in a HashMap and group matching strings together
// Time: O(n * k log k)   Space: O(n * k)
class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();

        for (String s : strs) {
            char[] chars = s.toCharArray();
            Arrays.sort(chars);
            String key = new String(chars);

            map.computeIfAbsent(key, k -> new ArrayList<>()).add(s);
        }

        return new ArrayList<>(map.values());
    }
}
