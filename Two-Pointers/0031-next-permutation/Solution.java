class Solution {
    public void nextPermutation(int[] nums) {
        int index = -1;
        int n = nums.length;

        for (int i = n - 2; i >= 0; i--) {
            if (nums[i] < nums[i + 1]) {
                index = i;
                break;
            }
        }

        if (index == -1) {
            // Arrays.sort(nums);
            //reverse the array
            for (int i = 0; i < n / 2; i++) {
                int temp = nums[i];
                nums[i] = nums[n - 1 - i];
                nums[n - 1 - i] = temp;
            }

            return;
        }

        for (int i = n - 1; i > index; i--) {
            if (nums[i] > nums[index]) {
                int temp = nums[index];
                nums[index] = nums[i];
                nums[i] = temp;
                break;
            }
        }

        int count = n - 1 - index; // total elements to reverse
        for (int i = 0; i < count / 2; i++) {
            int left = index + 1 + i;
            int right = n - 1 - i;

            int temp = nums[left];
            nums[left] = nums[right];
            nums[right] = temp;
        }

    }
}
