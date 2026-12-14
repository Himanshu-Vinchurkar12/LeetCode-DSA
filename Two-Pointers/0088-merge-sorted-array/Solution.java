class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int start1 = m - 1;
		int start2 = n - 1;
		int length = m + n - 1;

		while (start2 >= 0) {
            if(start1 < 0 || nums1[start1] < nums2[start2]){
                nums1[length] = nums2[start2];
                start2--;
            }else{
                nums1[length] = nums1[start1];
                start1--;
            }
		length--;
		}

		
    }
}
