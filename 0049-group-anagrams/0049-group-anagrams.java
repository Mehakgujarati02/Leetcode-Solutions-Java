class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> ans= new HashMap<>();

        for(String s: strs){
            int[] count= new int[26];

            //count frequency of each character in string
            for(char c: s.toCharArray()){
                count[c- 'a']++;
            }

            StringBuilder sb= new StringBuilder();
            for(int num : count){
                sb.append(num).append("#");
            }

            String key= sb.toString();
            if(!ans.containsKey(key)){
                ans.put(key, new ArrayList<>());
            }

            ans.get(key).add(s);
            /* OR:-     
            ans.computeIfAbsent(key, k -> new ArrayList<>()).add(s); */
            //if key doesnt exist, creates new arraylist, returns the list and 
            // adds s to it
        }
        return new ArrayList<>(ans.values());
    }
}