class Solution {
    public int maxArea(int[] height) {
        //using the concept of two pointers, keeping at the boundaries and expanding the left pointer whereas shrinking the right pointer
        int n= height.length;

        int left= 0;
        int right= n-1;
        int maxArea= 0, area= 0;

        while(left < right){
            int width= right- left;
            
            area= width *Math.min(height[left], height[right]);//calculating the local area of the water trapped

            if(height[left] < height[right]){
                left++;
            }else{
                right--;
            }      
            maxArea= Math.max(maxArea, area);//calculating the overall 
        }

        return maxArea;
    }
}//tc:- O(n) and sc:- O(1)