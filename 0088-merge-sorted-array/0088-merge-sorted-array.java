class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int m_id = m-1;
        int n_id = n-1;
        int right = m + n- 1;

        while (n_id >= 0) {
            if (m_id >= 0 && nums1[m_id] > nums2[n_id]) {
                nums1[right] = nums1[m_id];
                m_id--;
            } else {
                nums1[right] = nums2[n_id];
                n_id--;
            }
            right--;
        }        
    }
}//tc:- O(n) , sc:- O(1) /optimized approach