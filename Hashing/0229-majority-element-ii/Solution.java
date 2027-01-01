class Solution {
    public List<Integer> majorityElement(int[] nums) {
        int threshold = nums.length / 3;
        List<Integer> list = new ArrayList<>();
        int count1 = 0;
        int count2 = 0;

        int candidate1 = 0;
        int candidate2 = 0;

        for (int i = 0; i < nums.length; i++) {
            if (candidate1 == nums[i]) {
                count1++;
            } else if (candidate2 == nums[i]) {
                count2++;
            } else if (count1 == 0) {
                candidate1 = nums[i];
                count1 = 1;
            } else if (count2 == 0) {
                candidate2 = nums[i];
                count2 = 1;
            } else {
                count1--;
                count2--;
            }
        }

        int fq1 = 0;
        int fq2 = 0;
        for (int num : nums) {
            if (num == candidate1) {
                fq1++;
            } else if (num == candidate2) {
                fq2++;
            }
        }
        if (fq1 > threshold) {
            list.add(candidate1);
        } 
        if (fq2 > threshold) {
            list.add(candidate2);
        }

        return list;
    }
}
