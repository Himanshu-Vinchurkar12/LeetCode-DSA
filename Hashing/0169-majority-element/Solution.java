class Solution {
    public int majorityElement(int[] nums) {
        int size = nums.length;
        Arrays.sort(nums);
        int majority_element = nums[size/2];
        return majority_element;
    }
}
