class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String , List<String> > map = new HashMap<>();

        for(String str : strs){
            int[] chArray = new int[26];

            for(char ch : str.toCharArray()){
                chArray[ch - 'a']++;
            }

            String key = Arrays.toString(chArray);
            map.computeIfAbsent(key , k -> new ArrayList<>()).add(str);
        }

        return new ArrayList<>(map.values());
    }
}