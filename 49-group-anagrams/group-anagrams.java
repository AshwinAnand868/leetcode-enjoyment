class Solution {
    public String generateString(String str) {
        int[] count = new int[26];
        int n = str.length();

        for(int i = 0; i < n; ++i) {
            count[str.charAt(i) - 'a']++;
        }

        StringBuilder sb = new StringBuilder();

        for(int i = 0; i < 26; ++i) {
            int freq = count[i];

            if(freq > 0) {
                sb.append(String.valueOf(i + 'a').repeat(freq));       
            }
        }

        return sb.toString();
    }

    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> anagrams = new ArrayList<>();

        Map<String, List<String>> anagramsMap = new HashMap<>();
        int n = strs.length;

        for(int i = 0; i < n; ++i) {
            String curr = strs[i];

            String sortedKey = generateString(curr);

            if(anagramsMap.containsKey(sortedKey)) {
                anagramsMap.get(sortedKey).add(curr);
            } else {
                anagramsMap.put(sortedKey, new ArrayList<>());
                anagramsMap.get(sortedKey).add(curr);
            }
        }

        return new ArrayList<>(anagramsMap.values());
    }
}