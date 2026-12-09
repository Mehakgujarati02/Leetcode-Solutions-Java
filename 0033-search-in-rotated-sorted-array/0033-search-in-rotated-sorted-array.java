class Solution {
    public int search(int[] nums, int target) {
    
        int low= 0;
        int high= nums.length-1;
    //here we would need to check where the target is
    // - Left half is sorted + target might be in left half
    // - Left half is sorted + target might be in right half
    // - Right half is sorted + target might be in right half
    // - Right half is sorted + target might be in left half

        while(low <=high){
            int mid= low+ (high- low)/2;

            boolean isLeftHalfSorted= nums[low] <= nums[mid];
            if(nums[mid] == target){
                return mid;
            } 
            if(isLeftHalfSorted){
                boolean isTargetWithInTheRange= nums[low]<= target && nums[mid] >= target;
                if(isTargetWithInTheRange){
                    high= mid- 1;
                }else{
                    low= mid+ 1;
                }
            }else{
                boolean isTargetWithInTheRange= nums[mid]<= target && target <=nums[high];
                if(isTargetWithInTheRange){
                    low= mid+ 1;
                }else{
                    high= mid- 1;
                }
            }

        }
        return -1;
    }
}//tc:- O(logn), sc:- O(1)