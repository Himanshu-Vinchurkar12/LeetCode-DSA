class Solution {
    public int majorityElement(int[] nums) {
        // int size = nums.length;
        // Arrays.sort(nums);
        // int majority_element = nums[size/2];
        // return majority_element;

         int n = nums.length;
        int max_ele = nums[0];
        int count = 1;
        for(int i=1; i<n; i++){
            if(count == 0){
                max_ele = nums[i];
            }
            if(max_ele == nums[i]){
                count ++;
            }
            else{
                count --;
            }
        }
        return max_ele;
    }
}
