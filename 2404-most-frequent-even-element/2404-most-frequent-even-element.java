class Solution {
    public int mostFrequentEven(int[] nums) {
        HashMap<Integer, Integer> map= new HashMap<>();
        int n= nums.length;

        for(int i=0; i<n; i++){
            if(map.containsKey(nums[i])){
                map.put(nums[i], map.get(nums[i])+ 1);
            } else{
                map.put(nums[i], 1);
            }
        }
        int maxFreq = 0;
        int ans = -1;


        for(Map.Entry<Integer, Integer> e: map.entrySet()){
            int key= e.getKey();
            int value= e.getValue();

            if(key % 2 == 0){
                 if (value > maxFreq) {
                    maxFreq = value;
                    ans = key;
                }
                else if (value == maxFreq && key < ans) {
                    ans = key;
                }
            }
        }
        return ans;
    }
}//tc:- O(n), sc:- O(n)