class Solution {
    public List<Integer> majorityElement(int[] nums) {
        Arrays.sort(nums);
        int n= nums.length;
        ArrayList<Integer> list = new ArrayList<>();

        int cnt= 1;
        for(int i= 1; i<= n; i++){
            if(i< n && nums[i] == nums[i- 1]){
                cnt++;
            }else{
                if(cnt > n/3){
                    list.add(nums[i -1]);
                }
                cnt= 1;
            }
        }

        return list;
    }
}//tc :-O(nlogn) and total sc:- O(n) 