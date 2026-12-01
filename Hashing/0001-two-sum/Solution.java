class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer,Integer> map = new HashMap<>();
        int sub;
        for(int i=0; i<nums.length; i++){
          sub = target - nums[i];
          if(map.containsKey(sub)){
            return new int[] { map.get(sub), i };          }
          else{
            map.put(nums[i],i);
          }
        }
        return new int[] {};
    }
}
