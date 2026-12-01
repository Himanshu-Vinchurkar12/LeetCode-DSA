class Solution {
    public int maxArea(int[] height) {
        int i=0;
        int j= height.length-1;
        int maxArea=0;

        while(i<j){
            int l = Math.min(height[i],height[j]);
            int b = j-i;
            int temp_area = l*b;
            maxArea = Math.max(maxArea,temp_area);
            if(height[i] > height[j]){
                j--;
            }
            else{
                i++;
            }

        }
        return maxArea;
    }
}
